package com.google.android.gms.internal.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.measurement.AppMeasurement;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.security.auth.x500.X500Principal;
import oa.b;

/* loaded from: classes14.dex */
public final class zzka extends zzhh {
    private static final String[] zzard = {"firebase_", "google_", "ga_"};
    private SecureRandom zzare;
    private final AtomicLong zzarf;
    private int zzarg;
    private Integer zzarh;

    public zzka(zzgl zzglVar) {
        super(zzglVar);
        this.zzarh = null;
        this.zzarf = new AtomicLong(0L);
    }

    public static MessageDigest getMessageDigest(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        for (int i16 = 0; i16 < 2; i16++) {
            try {
                messageDigest = MessageDigest.getInstance(str);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    public static Object zzb(zzkn zzknVar, String str) {
        zzko zzkoVarZza = zza(zzknVar, str);
        if (zzkoVarZza == null) {
            return null;
        }
        String str2 = zzkoVarZza.zzajf;
        if (str2 != null) {
            return str2;
        }
        Long l16 = zzkoVarZza.zzate;
        if (l16 != null) {
            return l16;
        }
        Double d16 = zzkoVarZza.zzarc;
        if (d16 != null) {
            return d16;
        }
        return null;
    }

    public static long zzc(byte[] bArr) {
        Preconditions.checkNotNull(bArr);
        int i16 = 0;
        Preconditions.checkState(bArr.length > 0);
        long j16 = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j16 += (bArr[length] & 255) << i16;
            i16 += 8;
        }
        return j16;
    }

    public static boolean zzcc(String str) {
        Preconditions.checkNotEmpty(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    private static int zzch(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        return "_id".equals(str) ? 256 : 36;
    }

    public static boolean zzci(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    public static boolean zzck(String str) {
        return str != null && str.matches("(\\+|-)?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static boolean zzcl(String str) {
        Preconditions.checkNotEmpty(str);
        str.getClass();
        switch (str) {
            case "_in":
            case "_ug":
            case "_ui":
                return true;
            default:
                return false;
        }
    }

    private final boolean zze(Context context, String str) {
        zzfi zzfiVarZzim;
        String str2;
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfo = Wrappers.packageManager(context).getPackageInfo(str, 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e16) {
            e = e16;
            zzfiVarZzim = zzge().zzim();
            str2 = "Package name not found";
            zzfiVarZzim.zzg(str2, e);
            return true;
        } catch (CertificateException e17) {
            e = e17;
            zzfiVarZzim = zzge().zzim();
            str2 = "Error obtaining certificate";
            zzfiVarZzim.zzg(str2, e);
            return true;
        }
    }

    public static Object zzf(Object obj) {
        ObjectInputStream objectInputStream;
        ObjectOutputStream objectOutputStream;
        try {
            if (obj == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(obj);
                    objectOutputStream.flush();
                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                } catch (Throwable th6) {
                    th = th6;
                    objectInputStream = null;
                }
                try {
                    Object object = objectInputStream.readObject();
                    objectOutputStream.close();
                    objectInputStream.close();
                    return object;
                } catch (Throwable th7) {
                    th = th7;
                    if (objectOutputStream != null) {
                        objectOutputStream.close();
                    }
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                objectInputStream = null;
                objectOutputStream = null;
            }
        } catch (IOException | ClassNotFoundException unused) {
            return null;
        }
    }

    private final boolean zzr(String str, String str2) {
        if (str2 == null) {
            zzge().zzim().zzg("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzge().zzim().zzg("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt) && iCodePointAt != 95) {
            zzge().zzim().zze("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                zzge().zzim().zze("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public static boolean zzs(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public final Bundle zza(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                queryParameter = uri.getQueryParameter("utm_campaign");
                queryParameter2 = uri.getQueryParameter("utm_source");
                queryParameter3 = uri.getQueryParameter("utm_medium");
                queryParameter4 = uri.getQueryParameter("gclid");
            } else {
                queryParameter = null;
                queryParameter2 = null;
                queryParameter3 = null;
                queryParameter4 = null;
            }
            if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString(b.CAMPAIGN, queryParameter);
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString(b.SOURCE, queryParameter2);
            }
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString(b.MEDIUM, queryParameter3);
            }
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString("gclid", queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString(b.TERM, queryParameter5);
            }
            String queryParameter6 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter6)) {
                bundle.putString("content", queryParameter6);
            }
            String queryParameter7 = uri.getQueryParameter(b.ACLID);
            if (!TextUtils.isEmpty(queryParameter7)) {
                bundle.putString(b.ACLID, queryParameter7);
            }
            String queryParameter8 = uri.getQueryParameter(b.CP1);
            if (!TextUtils.isEmpty(queryParameter8)) {
                bundle.putString(b.CP1, queryParameter8);
            }
            String queryParameter9 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter9)) {
                bundle.putString("anid", queryParameter9);
            }
            return bundle;
        } catch (UnsupportedOperationException e16) {
            zzge().zzip().zzg("Install referrer url isn't a hierarchical URI", e16);
            return null;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzab() {
        super.zzab();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Clock zzbt() {
        return super.zzbt();
    }

    public final int zzcd(String str) {
        if (!zzr("event", str)) {
            return 2;
        }
        if (zza("event", AppMeasurement.Event.zzacx, str)) {
            return !zza("event", 40, str) ? 2 : 0;
        }
        return 13;
    }

    public final int zzce(String str) {
        if (!zzq("user property", str)) {
            return 6;
        }
        if (zza("user property", AppMeasurement.UserProperty.zzadb, str)) {
            return !zza("user property", 24, str) ? 6 : 0;
        }
        return 15;
    }

    public final int zzcf(String str) {
        if (!zzr("user property", str)) {
            return 6;
        }
        if (zza("user property", AppMeasurement.UserProperty.zzadb, str)) {
            return !zza("user property", 24, str) ? 6 : 0;
        }
        return 15;
    }

    public final boolean zzcg(String str) {
        if (TextUtils.isEmpty(str)) {
            zzge().zzim().log("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            return false;
        }
        Preconditions.checkNotNull(str);
        if (str.matches("^1:\\d+:android:[a-f0-9]+$")) {
            return true;
        }
        zzge().zzim().zzg("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", str);
        return false;
    }

    public final boolean zzcj(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return zzgg().zzhj().equals(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0067 -> B:41:0x0074). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long zzd(android.content.Context r7, java.lang.String r8) throws java.security.NoSuchAlgorithmException {
        /*
            r6 = this;
            r6.zzab()
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r7)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r8)
            android.content.pm.PackageManager r0 = r7.getPackageManager()
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = getMessageDigest(r1)
            r2 = -1
            if (r1 != 0) goto L25
            com.google.android.gms.internal.measurement.zzfg r7 = r6.zzge()
            com.google.android.gms.internal.measurement.zzfi r7 = r7.zzim()
            java.lang.String r8 = "Could not get MD5 instance"
            r7.log(r8)
            goto L75
        L25:
            r4 = 0
            if (r0 == 0) goto L74
            boolean r8 = r6.zze(r7, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            if (r8 != 0) goto L74
            com.google.android.gms.common.wrappers.PackageManagerWrapper r7 = com.google.android.gms.common.wrappers.Wrappers.packageManager(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            android.content.Context r8 = r6.getContext()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            java.lang.String r8 = r8.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            r0 = 64
            android.content.pm.PackageInfo r7 = r7.getPackageInfo(r8, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            android.content.pm.Signature[] r7 = r7.signatures     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            if (r7 == 0) goto L58
            int r8 = r7.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            if (r8 <= 0) goto L58
            r8 = 0
            r7 = r7[r8]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            byte[] r7 = r7.toByteArray()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            byte[] r7 = r1.digest(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            long r2 = zzc(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            goto L75
        L58:
            com.google.android.gms.internal.measurement.zzfg r7 = r6.zzge()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            com.google.android.gms.internal.measurement.zzfi r7 = r7.zzip()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            java.lang.String r8 = "Could not get signatures"
            r7.log(r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L66
            goto L75
        L66:
            r7 = move-exception
            com.google.android.gms.internal.measurement.zzfg r8 = r6.zzge()
            com.google.android.gms.internal.measurement.zzfi r8 = r8.zzim()
            java.lang.String r0 = "Package name not found"
            r8.zzg(r0, r7)
        L74:
            r2 = r4
        L75:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzka.zzd(android.content.Context, java.lang.String):long");
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfr() {
        super.zzfr();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfs() {
        super.zzfs();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzdu zzft() {
        return super.zzft();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzhk zzfu() {
        return super.zzfu();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfb zzfv() {
        return super.zzfv();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzeo zzfw() {
        return super.zzfw();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzii zzfx() {
        return super.zzfx();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzif zzfy() {
        return super.zzfy();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfc zzfz() {
        return super.zzfz();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfe zzga() {
        return super.zzga();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzka zzgb() {
        return super.zzgb();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzjh zzgc() {
        return super.zzgc();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzgg zzgd() {
        return super.zzgd();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzfg zzge() {
        return super.zzge();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfr zzgf() {
        return super.zzgf();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzef zzgg() {
        return super.zzgg();
    }

    public final Object zzh(String str, Object obj) {
        boolean z16;
        if ("_ev".equals(str)) {
            z16 = true;
        } else {
            i = zzci(str) ? 256 : 100;
            z16 = false;
        }
        return zza(i, obj, z16);
    }

    @Override // com.google.android.gms.internal.measurement.zzhh
    public final boolean zzhf() {
        return true;
    }

    public final int zzi(String str, Object obj) {
        return "_ldl".equals(str) ? zza("user property referrer", str, zzch(str), obj, false) : zza("user property", str, zzch(str), obj, false) ? 0 : 7;
    }

    @Override // com.google.android.gms.internal.measurement.zzhh
    public final void zzih() {
        zzab();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                zzge().zzip().log("Utils falling back to Random for random id");
            }
        }
        this.zzarf.set(jNextLong);
    }

    public final Object zzj(String str, Object obj) {
        return zza(zzch(str), obj, "_ldl".equals(str));
    }

    public final long zzlb() {
        long andIncrement;
        long j16;
        if (this.zzarf.get() != 0) {
            synchronized (this.zzarf) {
                this.zzarf.compareAndSet(-1L, 1L);
                andIncrement = this.zzarf.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.zzarf) {
            long jNextLong = new Random(System.nanoTime() ^ zzbt().currentTimeMillis()).nextLong();
            int i16 = this.zzarg + 1;
            this.zzarg = i16;
            j16 = jNextLong + i16;
        }
        return j16;
    }

    public final SecureRandom zzlc() {
        zzab();
        if (this.zzare == null) {
            this.zzare = new SecureRandom();
        }
        return this.zzare;
    }

    public final int zzld() {
        if (this.zzarh == null) {
            this.zzarh = Integer.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(getContext()) / 1000);
        }
        return this.zzarh.intValue();
    }

    public final boolean zzq(String str, String str2) {
        if (str2 == null) {
            zzge().zzim().zzg("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            zzge().zzim().zzg("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            zzge().zzim().zze("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                zzge().zzim().zze("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    public final boolean zzx(String str) {
        zzab();
        if (Wrappers.packageManager(getContext()).checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        zzge().zzis().zzg("Permission not granted", str);
        return false;
    }

    public static boolean zzc(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public static Bundle[] zze(Object obj) {
        Object[] array;
        if (obj instanceof Bundle) {
            return new Bundle[]{(Bundle) obj};
        }
        if (obj instanceof Parcelable[]) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            array = Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
        } else {
            if (!(obj instanceof ArrayList)) {
                return null;
            }
            ArrayList arrayList = (ArrayList) obj;
            array = arrayList.toArray(new Bundle[arrayList.size()]);
        }
        return (Bundle[]) array;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle zza(java.lang.String r18, android.os.Bundle r19, java.util.List<java.lang.String> r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzka.zza(java.lang.String, android.os.Bundle, java.util.List, boolean, boolean):android.os.Bundle");
    }

    public final byte[] zzb(zzkp zzkpVar) {
        try {
            int iZzvm = zzkpVar.zzvm();
            byte[] bArr = new byte[iZzvm];
            zzabw zzabwVarZzb = zzabw.zzb(bArr, 0, iZzvm);
            zzkpVar.zza(zzabwVarZzb);
            zzabwVarZzb.zzve();
            return bArr;
        } catch (IOException e16) {
            zzge().zzim().zzg("Data loss. Failed to serialize batch", e16);
            return null;
        }
    }

    public final Bundle zzd(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objZzh = zzh(str, bundle.get(str));
                if (objZzh == null) {
                    zzge().zzip().zzg("Param value can't be null", zzga().zzbk(str));
                } else {
                    zza(bundle2, str, objZzh);
                }
            }
        }
        return bundle2;
    }

    public static boolean zzd(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    public final <T extends Parcelable> T zza(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader.ParseException unused) {
            zzge().zzim().log("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final byte[] zzb(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i16 = gZIPInputStream.read(bArr2);
                if (i16 <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i16);
            }
        } catch (IOException e16) {
            zzge().zzim().zzg("Failed to ungzip content", e16);
            throw e16;
        }
    }

    public static boolean zzd(zzeu zzeuVar, zzdz zzdzVar) {
        Preconditions.checkNotNull(zzeuVar);
        Preconditions.checkNotNull(zzdzVar);
        return !TextUtils.isEmpty(zzdzVar.zzadm);
    }

    public final zzeu zza(String str, Bundle bundle, String str2, long j16, boolean z16, boolean z17) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (zzcd(str) != 0) {
            zzge().zzim().zzg("Invalid conditional property event name", zzga().zzbl(str));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str2);
        return new zzeu(str, new zzer(zzd(zza(str, bundle2, CollectionUtils.listOf("_o"), false, false))), str2, j16);
    }

    public static zzko zza(zzkn zzknVar, String str) {
        for (zzko zzkoVar : zzknVar.zzata) {
            if (zzkoVar.name.equals(str)) {
                return zzkoVar;
            }
        }
        return null;
    }

    private static Object zza(int i16, Object obj, boolean z16) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return zza(String.valueOf(obj), i16, z16);
        }
        return null;
    }

    public static String zza(String str, int i16, boolean z16) {
        if (str.codePointCount(0, str.length()) <= i16) {
            return str;
        }
        if (z16) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i16))).concat("...");
        }
        return null;
    }

    public static String zza(String str, String[] strArr, String[] strArr2) {
        Preconditions.checkNotNull(strArr);
        Preconditions.checkNotNull(strArr2);
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i16 = 0; i16 < iMin; i16++) {
            if (zzs(str, strArr[i16])) {
                return strArr2[i16];
            }
        }
        return null;
    }

    public final void zza(int i16, String str, String str2, int i17) {
        zza((String) null, i16, str, str2, i17);
    }

    private static void zza(Bundle bundle, Object obj) {
        Preconditions.checkNotNull(bundle);
        if (obj != null) {
            if ((obj instanceof String) || (obj instanceof CharSequence)) {
                bundle.putLong("_el", String.valueOf(obj).length());
            }
        }
    }

    public final void zza(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
        } else if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (str != null) {
            zzge().zziq().zze("Not putting event parameter. Invalid value type. name, type", zzga().zzbk(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final void zza(zzko zzkoVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzkoVar.zzajf = null;
        zzkoVar.zzate = null;
        zzkoVar.zzarc = null;
        if (obj instanceof String) {
            zzkoVar.zzajf = (String) obj;
            return;
        }
        if (obj instanceof Long) {
            zzkoVar.zzate = (Long) obj;
        } else if (obj instanceof Double) {
            zzkoVar.zzarc = (Double) obj;
        } else {
            zzge().zzim().zzg("Ignoring invalid (type) event param value", obj);
        }
    }

    public final void zza(zzks zzksVar, Object obj) {
        Preconditions.checkNotNull(obj);
        zzksVar.zzajf = null;
        zzksVar.zzate = null;
        zzksVar.zzarc = null;
        if (obj instanceof String) {
            zzksVar.zzajf = (String) obj;
            return;
        }
        if (obj instanceof Long) {
            zzksVar.zzate = (Long) obj;
        } else if (obj instanceof Double) {
            zzksVar.zzarc = (Double) obj;
        } else {
            zzge().zzim().zzg("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public final void zza(String str, int i16, String str2, String str3, int i17) {
        Bundle bundle = new Bundle();
        zza(bundle, i16);
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString(str2, str3);
        }
        if (i16 == 6 || i16 == 7 || i16 == 2) {
            bundle.putLong("_el", i17);
        }
        this.zzacw.zzfu().logEvent("auto", "_err", bundle);
    }

    public final boolean zza(long j16, long j17) {
        return j16 == 0 || j17 <= 0 || Math.abs(zzbt().currentTimeMillis() - j16) > j17;
    }

    private static boolean zza(Bundle bundle, int i16) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i16);
        return true;
    }

    public final boolean zza(String str, int i16, String str2) {
        if (str2 == null) {
            zzge().zzim().zzg("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i16) {
            return true;
        }
        zzge().zzim().zzd("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i16), str2);
        return false;
    }

    private final boolean zza(String str, String str2, int i16, Object obj, boolean z16) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                if ((obj instanceof Bundle) && z16) {
                    return true;
                }
                if ((obj instanceof Parcelable[]) && z16) {
                    for (Parcelable parcelable : (Parcelable[]) obj) {
                        if (!(parcelable instanceof Bundle)) {
                            zzge().zzip().zze("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
                            return false;
                        }
                    }
                    return true;
                }
                if (!(obj instanceof ArrayList) || !z16) {
                    return false;
                }
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i17 = 0;
                while (i17 < size) {
                    Object obj2 = arrayList.get(i17);
                    i17++;
                    if (!(obj2 instanceof Bundle)) {
                        zzge().zzip().zze("All ArrayList elements must be of type Bundle. Value type, name", obj2.getClass(), str2);
                        return false;
                    }
                }
                return true;
            }
            String strValueOf = String.valueOf(obj);
            if (strValueOf.codePointCount(0, strValueOf.length()) > i16) {
                zzge().zzip().zzd("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
                return false;
            }
        }
        return true;
    }

    public final boolean zza(String str, String[] strArr, String str2) {
        boolean z16;
        boolean z17;
        if (str2 == null) {
            zzge().zzim().zzg("Name is required and can't be null. Type", str);
            return false;
        }
        Preconditions.checkNotNull(str2);
        int i16 = 0;
        while (true) {
            String[] strArr2 = zzard;
            if (i16 >= strArr2.length) {
                z16 = false;
                break;
            }
            if (str2.startsWith(strArr2[i16])) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (z16) {
            zzge().zzim().zze("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        }
        if (strArr != null) {
            Preconditions.checkNotNull(strArr);
            int i17 = 0;
            while (true) {
                if (i17 >= strArr.length) {
                    z17 = false;
                    break;
                }
                if (zzs(str2, strArr[i17])) {
                    z17 = true;
                    break;
                }
                i17++;
            }
            if (z17) {
                zzge().zzim().zze("Name is reserved. Type, name", str, str2);
                return false;
            }
        }
        return true;
    }

    public static boolean zza(long[] jArr, int i16) {
        if (i16 >= (jArr.length << 6)) {
            return false;
        }
        return ((1 << (i16 % 64)) & jArr[i16 / 64]) != 0;
    }

    public static byte[] zza(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public final byte[] zza(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e16) {
            zzge().zzim().zzg("Failed to gzip content", e16);
            throw e16;
        }
    }

    public static long[] zza(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        long[] jArr = new long[length];
        for (int i16 = 0; i16 < length; i16++) {
            jArr[i16] = 0;
            for (int i17 = 0; i17 < 64; i17++) {
                int i18 = (i16 << 6) + i17;
                if (i18 < bitSet.length()) {
                    if (bitSet.get(i18)) {
                        jArr[i16] = jArr[i16] | (1 << i17);
                    }
                }
            }
        }
        return jArr;
    }

    public static zzko[] zza(zzko[] zzkoVarArr, String str, Object obj) {
        for (zzko zzkoVar : zzkoVarArr) {
            if (str.equals(zzkoVar.name)) {
                zzkoVar.zzate = null;
                zzkoVar.zzajf = null;
                zzkoVar.zzarc = null;
                if (obj instanceof Long) {
                    zzkoVar.zzate = (Long) obj;
                } else if (obj instanceof String) {
                    zzkoVar.zzajf = (String) obj;
                } else if (obj instanceof Double) {
                    zzkoVar.zzarc = (Double) obj;
                }
                return zzkoVarArr;
            }
        }
        zzko[] zzkoVarArr2 = new zzko[zzkoVarArr.length + 1];
        System.arraycopy(zzkoVarArr, 0, zzkoVarArr2, 0, zzkoVarArr.length);
        zzko zzkoVar2 = new zzko();
        zzkoVar2.name = str;
        if (obj instanceof Long) {
            zzkoVar2.zzate = (Long) obj;
        } else if (obj instanceof String) {
            zzkoVar2.zzajf = (String) obj;
        } else if (obj instanceof Double) {
            zzkoVar2.zzarc = (Double) obj;
        }
        zzkoVarArr2[zzkoVarArr.length] = zzkoVar2;
        return zzkoVarArr2;
    }
}
