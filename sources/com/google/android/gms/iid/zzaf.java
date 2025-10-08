package com.google.android.gms.iid;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.security.KeyPair;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import t0.b;

/* loaded from: classes11.dex */
public final class zzaf {
    private PendingIntent zzad;
    private Messenger zzah;
    private Map<String, Object> zzcu = new b();
    private Messenger zzcv;
    private MessengerCompat zzcw;
    private Context zzk;
    private static final zzaj<Boolean> zzco = zzai.zzw().zzd("gcm_iid_use_messenger_ipc", true);
    private static String zzcp = null;
    private static boolean zzcq = false;
    private static int zzcr = 0;
    private static int zzcs = 0;
    private static int zzck = 0;
    private static BroadcastReceiver zzct = null;

    public zzaf(Context context) {
        this.zzk = context;
    }

    private final synchronized void zzg(Intent intent) {
        if (this.zzad == null) {
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            this.zzad = PendingIntent.getBroadcast(this.zzk, 0, intent2, 0);
        }
        intent.putExtra("app", this.zzad);
    }

    public static String zzi(Bundle bundle) {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string == null) {
            string = bundle.getString("unregistered");
        }
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("error");
        if (string2 != null) {
            throw new IOException(string2);
        }
        new StringBuilder(String.valueOf(bundle).length() + 29);
        new Throwable();
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    private final Bundle zzj(Bundle bundle) throws RemoteException, IOException {
        Bundle bundleZzk = zzk(bundle);
        if (bundleZzk == null || !bundleZzk.containsKey("google.messenger")) {
            return bundleZzk;
        }
        Bundle bundleZzk2 = zzk(bundle);
        if (bundleZzk2 == null || !bundleZzk2.containsKey("google.messenger")) {
            return bundleZzk2;
        }
        return null;
    }

    private final Bundle zzk(Bundle bundle) throws RemoteException, IOException {
        Bundle bundle2;
        ConditionVariable conditionVariable = new ConditionVariable();
        String strZzv = zzv();
        synchronized (zzaf.class) {
            this.zzcu.put(strZzv, conditionVariable);
        }
        if (this.zzah == null) {
            zzl(this.zzk);
            this.zzah = new Messenger(new zzag(this, Looper.getMainLooper()));
        }
        if (zzcp == null) {
            throw new IOException(InstanceID.ERROR_MISSING_INSTANCEID_SERVICE);
        }
        Intent intent = new Intent(zzcq ? "com.google.iid.TOKEN_REQUEST" : "com.google.android.c2dm.intent.REGISTER");
        intent.setPackage(zzcp);
        intent.putExtras(bundle);
        zzg(intent);
        StringBuilder sb6 = new StringBuilder(String.valueOf(strZzv).length() + 5);
        sb6.append("|ID|");
        sb6.append(strZzv);
        sb6.append("|");
        intent.putExtra("kid", sb6.toString());
        StringBuilder sb7 = new StringBuilder(String.valueOf(strZzv).length() + 5);
        sb7.append("|ID|");
        sb7.append(strZzv);
        sb7.append("|");
        intent.putExtra("X-kid", sb7.toString());
        boolean zEquals = "com.google.android.gsf".equals(zzcp);
        String stringExtra = intent.getStringExtra("useGsf");
        if (stringExtra != null) {
            zEquals = "1".equals(stringExtra);
        }
        if (Log.isLoggable("InstanceID", 3)) {
            new StringBuilder(String.valueOf(intent.getExtras()).length() + 8);
        }
        if (this.zzcv != null) {
            intent.putExtra("google.messenger", this.zzah);
            Message messageObtain = Message.obtain();
            messageObtain.obj = intent;
            try {
                this.zzcv.send(messageObtain);
            } catch (RemoteException unused) {
                Log.isLoggable("InstanceID", 3);
            }
        } else {
            if (zEquals) {
                synchronized (this) {
                    if (zzct == null) {
                        zzct = new zzah(this);
                        Log.isLoggable("InstanceID", 3);
                        IntentFilter intentFilter = new IntentFilter("com.google.android.c2dm.intent.REGISTRATION");
                        intentFilter.addCategory(this.zzk.getPackageName());
                        this.zzk.registerReceiver(zzct, intentFilter, "com.google.android.c2dm.permission.SEND", null);
                    }
                }
            } else {
                intent.putExtra("google.messenger", this.zzah);
                intent.putExtra("messenger2", "1");
                if (this.zzcw != null) {
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.obj = intent;
                    try {
                        this.zzcw.send(messageObtain2);
                    } catch (RemoteException unused2) {
                        Log.isLoggable("InstanceID", 3);
                    }
                } else if (!zzcq) {
                    this.zzk.startService(intent);
                }
            }
            this.zzk.sendBroadcast(intent);
        }
        conditionVariable.block(30000L);
        synchronized (zzaf.class) {
            Object objRemove = this.zzcu.remove(strZzv);
            if (!(objRemove instanceof Bundle)) {
                if (objRemove instanceof String) {
                    throw new IOException((String) objRemove);
                }
                new StringBuilder(String.valueOf(objRemove).length() + 12);
                throw new IOException(InstanceID.ERROR_TIMEOUT);
            }
            bundle2 = (Bundle) objRemove;
        }
        return bundle2;
    }

    public static String zzl(Context context) {
        boolean z16;
        String str = zzcp;
        if (str != null) {
            return str;
        }
        zzcr = Process.myUid();
        PackageManager packageManager = context.getPackageManager();
        boolean z17 = true;
        if (!PlatformVersion.isAtLeastO()) {
            Iterator<ResolveInfo> it = packageManager.queryIntentServices(new Intent("com.google.android.c2dm.intent.REGISTER"), 0).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                if (zzd(packageManager, it.next().serviceInfo.packageName, "com.google.android.c2dm.intent.REGISTER")) {
                    zzcq = false;
                    z16 = true;
                    break;
                }
            }
            if (z16) {
                return zzcp;
            }
        }
        Iterator<ResolveInfo> it5 = packageManager.queryBroadcastReceivers(new Intent("com.google.iid.TOKEN_REQUEST"), 0).iterator();
        while (true) {
            if (!it5.hasNext()) {
                z17 = false;
                break;
            }
            if (zzd(packageManager, it5.next().activityInfo.packageName, "com.google.iid.TOKEN_REQUEST")) {
                zzcq = true;
                break;
            }
        }
        if (z17) {
            return zzcp;
        }
        if (zzd(packageManager, "com.google.android.gms")) {
            zzcq = PlatformVersion.isAtLeastO();
        } else {
            if (PlatformVersion.isAtLeastLollipop() || !zzd(packageManager, "com.google.android.gsf")) {
                return null;
            }
            zzcq = false;
        }
        return zzcp;
    }

    private static int zzm(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(zzl(context), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    private static synchronized String zzv() {
        int i16;
        i16 = zzck;
        zzck = i16 + 1;
        return Integer.toString(i16);
    }

    public final Bundle zzd(Bundle bundle, KeyPair keyPair) {
        int iZzm = zzm(this.zzk);
        bundle.putString("gmsv", Integer.toString(iZzm));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", Integer.toString(InstanceID.zzg(this.zzk)));
        bundle.putString("app_ver_name", InstanceID.zzh(this.zzk));
        bundle.putString("cliv", "iid-12451000");
        bundle.putString("appid", InstanceID.zzd(keyPair));
        if (iZzm < 12000000 || !zzco.get().booleanValue()) {
            return zzj(bundle);
        }
        try {
            return (Bundle) Tasks.await(new zzr(this.zzk).zzd(1, bundle));
        } catch (InterruptedException | ExecutionException e16) {
            if (Log.isLoggable("InstanceID", 3)) {
                new StringBuilder(String.valueOf(e16).length() + 22);
            }
            if ((e16.getCause() instanceof zzaa) && ((zzaa) e16.getCause()).getErrorCode() == 4) {
                return zzj(bundle);
            }
            return null;
        }
    }

    public final void zze(Message message) {
        if (message == null) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof Intent) {
            Intent intent = (Intent) obj;
            intent.setExtrasClassLoader(MessengerCompat.class.getClassLoader());
            if (intent.hasExtra("google.messenger")) {
                Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                if (parcelableExtra instanceof MessengerCompat) {
                    this.zzcw = (MessengerCompat) parcelableExtra;
                }
                if (parcelableExtra instanceof Messenger) {
                    this.zzcv = (Messenger) parcelableExtra;
                }
            }
            zzh((Intent) message.obj);
        }
    }

    public final void zzh(Intent intent) {
        String strSubstring;
        if (intent == null) {
            Log.isLoggable("InstanceID", 3);
            return;
        }
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.REGISTRATION".equals(action) && !"com.google.android.gms.iid.InstanceID".equals(action)) {
            if (Log.isLoggable("InstanceID", 3)) {
                String strValueOf = String.valueOf(intent.getAction());
                if (strValueOf.length() != 0) {
                    "Unexpected response ".concat(strValueOf);
                    return;
                }
                return;
            }
            return;
        }
        String stringExtra = intent.getStringExtra("registration_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("unregistered");
        }
        if (stringExtra != null) {
            Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(stringExtra);
            if (!matcher.matches()) {
                if (!Log.isLoggable("InstanceID", 3) || stringExtra.length() == 0) {
                    return;
                }
                "Unexpected response string: ".concat(stringExtra);
                return;
            }
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            Bundle extras = intent.getExtras();
            extras.putString("registration_id", strGroup2);
            zzd(strGroup, (Object) extras);
            return;
        }
        String stringExtra2 = intent.getStringExtra("error");
        if (stringExtra2 == null) {
            new StringBuilder(String.valueOf(intent.getExtras()).length() + 49);
            return;
        }
        if (Log.isLoggable("InstanceID", 3) && stringExtra2.length() != 0) {
            "Received InstanceID error ".concat(stringExtra2);
        }
        String str = null;
        if (stringExtra2.startsWith("|")) {
            String[] strArrSplit = stringExtra2.split("\\|");
            if (!"ID".equals(strArrSplit[1]) && stringExtra2.length() != 0) {
                "Unexpected structured response ".concat(stringExtra2);
            }
            if (strArrSplit.length > 2) {
                String str2 = strArrSplit[2];
                strSubstring = strArrSplit[3];
                if (strSubstring.startsWith(":")) {
                    strSubstring = strSubstring.substring(1);
                }
                str = str2;
            } else {
                strSubstring = "UNKNOWN";
            }
            stringExtra2 = strSubstring;
            intent.putExtra("error", stringExtra2);
        }
        if (str != null) {
            zzd(str, (Object) stringExtra2);
            return;
        }
        synchronized (zzaf.class) {
            for (String str3 : this.zzcu.keySet()) {
                Object obj = this.zzcu.get(str3);
                this.zzcu.put(str3, stringExtra2);
                zzd(obj, stringExtra2);
            }
        }
    }

    private static void zzd(Object obj, Object obj2) throws RemoteException {
        if (obj instanceof ConditionVariable) {
            ((ConditionVariable) obj).open();
        }
        if (obj instanceof Messenger) {
            Messenger messenger = (Messenger) obj;
            Message messageObtain = Message.obtain();
            messageObtain.obj = obj2;
            try {
                messenger.send(messageObtain);
            } catch (RemoteException e16) {
                new StringBuilder(String.valueOf(e16).length() + 24);
            }
        }
    }

    public static boolean zzk(Context context) {
        if (zzcp != null) {
            zzl(context);
        }
        return zzcq;
    }

    private final void zzd(String str, Object obj) {
        synchronized (zzaf.class) {
            Object obj2 = this.zzcu.get(str);
            this.zzcu.put(str, obj);
            zzd(obj2, obj);
        }
    }

    private static boolean zzd(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
            zzcp = applicationInfo.packageName;
            zzcs = applicationInfo.uid;
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    private static boolean zzd(PackageManager packageManager, String str, String str2) {
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", str) == 0) {
            return zzd(packageManager, str);
        }
        new StringBuilder(String.valueOf(str).length() + 56 + String.valueOf(str2).length());
        return false;
    }
}
