package com.tencent.wework.api;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.tencent.wework.api.IWWAPI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public final class WWAPIImplLocal extends AbsWwAPIImpl {

    /* renamed from: e, reason: collision with root package name */
    public static final ArrayList f204127e;

    /* renamed from: b, reason: collision with root package name */
    public final Context f204128b;

    /* renamed from: c, reason: collision with root package name */
    public final BroadcastReceiver f204129c;

    /* renamed from: d, reason: collision with root package name */
    public final SharedPreferences f204130d;

    static {
        new ArrayList<String>() { // from class: com.tencent.wework.api.WWAPIImplLocal.1
            {
                add("com.tencent.wework");
                add("com.tencent.wwgovernment");
            }
        };
        new ArrayList<String>() { // from class: com.tencent.wework.api.WWAPIImplLocal.2
            {
                add("com.tencent.wework");
            }
        };
        f204127e = new ArrayList<String>() { // from class: com.tencent.wework.api.WWAPIImplLocal.3
            {
                add("011A40266C8C75D181DDD8E4DDC50075");
                add("F5BF8B3B1B616EFEF88681716C061BA4");
                add("99A7B5BDA8615128675831C01F208344");
                add("B374B823AD2BF3F216AC8F67B86CE189");
            }
        };
    }

    public WWAPIImplLocal(Context context) {
        super(context);
        new HashMap();
        this.f204129c = new BroadcastReceiver() { // from class: com.tencent.wework.api.WWAPIImplLocal.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                try {
                    WWAPIImplLocal wWAPIImplLocal = WWAPIImplLocal.this;
                    ArrayList arrayList = WWAPIImplLocal.f204127e;
                    wWAPIImplLocal.getClass();
                    intent.getScheme();
                    throw null;
                } catch (Throwable unused) {
                }
            }
        };
        this.f204130d = null;
        this.f204128b = context;
        this.f204130d = context.getSharedPreferences("wxwork_wwapi_store", 0);
    }

    public static String g(byte[] bArr) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb6 = new StringBuilder(bArrDigest.length * 2);
            for (byte b16 : bArrDigest) {
                sb6.append(Integer.toHexString((b16 & 240) >>> 4));
                sb6.append(Integer.toHexString(b16 & 15));
            }
            return sb6.toString().toUpperCase();
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014e  */
    @Override // com.tencent.wework.api.IWWAPI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.tencent.wework.api.model.BaseMessage r29, com.tencent.wework.api.IWWAPI.WWAppType r30) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wework.api.WWAPIImplLocal.a(com.tencent.wework.api.model.BaseMessage, com.tencent.wework.api.IWWAPI$WWAppType):boolean");
    }

    @Override // com.tencent.wework.api.IWWAPI
    public boolean b(IWWAPI.WWAppType wWAppType) {
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeDefault) {
            return i("com.tencent.wework") >= 20104;
        }
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeWxwork) {
            return (i("com.tencent.wework") >= 20104) || j("wxwork");
        }
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeLocal) {
            return j("wxworkgovuniform");
        }
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeWxworkWithoutSaas) {
            return j("wxwork");
        }
        return false;
    }

    @Override // com.tencent.wework.api.IWWAPI
    public boolean c(IWWAPI.WWAppType wWAppType) {
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeDefault) {
            return k("com.tencent.wework");
        }
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeWxwork) {
            return k("com.tencent.wework") || k("com.tencent.wwgovernment") || f(new Intent("com.tencent.wework.api.sharemsg", Uri.parse("wxwork://jump")));
        }
        if (wWAppType == IWWAPI.WWAppType.WwAppTypeLocal) {
            return k("com.tencent.wwgovernment") || f(new Intent("com.tencent.wework.api.sharemsg", Uri.parse("wxworkgovuniform://jump")));
        }
        return false;
    }

    @Override // com.tencent.wework.api.IWWAPI
    public String d(IWWAPI.WWAppType wWAppType) {
        return wWAppType == IWWAPI.WWAppType.WwAppTypeLocal ? "\u653f\u52a1\u5fae\u4fe1" : "\u4f01\u4e1a\u5fae\u4fe1";
    }

    @Override // com.tencent.wework.api.IWWAPI
    public boolean e() {
        return i("com.tencent.wework") > 20104;
    }

    public final String h(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = this.f204128b.getPackageManager().queryIntentActivities(intent, 65536);
        return listQueryIntentActivities.size() > 0 ? listQueryIntentActivities.get(0).activityInfo.applicationInfo.packageName : "";
    }

    public final int i(String str) {
        try {
            PackageInfo packageInfo = this.f204128b.getPackageManager().getPackageInfo(str, 128);
            if (packageInfo == null) {
                return 0;
            }
            return packageInfo.versionCode;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final boolean j(String str) {
        List<ResolveInfo> listQueryIntentActivities = this.f204128b.getPackageManager().queryIntentActivities(new Intent("com.tencent.wework.api.sharemsg", Uri.parse(str + "://jump")), 65536);
        return listQueryIntentActivities != null && listQueryIntentActivities.size() > 0 && i(listQueryIntentActivities.get(0).activityInfo.applicationInfo.packageName) >= 1030040000;
    }

    public boolean k(String str) {
        String strG;
        try {
            strG = g(this.f204128b.getPackageManager().getPackageInfo(str, 64).signatures[0].toByteArray());
        } catch (Throwable unused) {
            strG = "";
        }
        return f204127e.contains(strG);
    }
}
