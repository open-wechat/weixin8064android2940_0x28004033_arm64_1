package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.internal.ICertData;
import com.google.android.gms.common.internal.IGoogleCertificatesApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes11.dex */
final class GoogleCertificates {
    private static volatile IGoogleCertificatesApi zzax;
    private static final Object zzay = new Object();
    private static Context zzaz;
    private static Set<ICertData> zzba;
    private static Set<ICertData> zzbb;

    public static abstract class CertData extends ICertData.Stub {
        private int zzbc;

        public CertData(byte[] bArr) {
            Preconditions.checkArgument(bArr.length == 25);
            this.zzbc = Arrays.hashCode(bArr);
        }

        public static byte[] zzd(String str) {
            try {
                return str.getBytes(KindaConfigCacheStg.SAVE_CHARSET);
            } catch (UnsupportedEncodingException e16) {
                throw new AssertionError(e16);
            }
        }

        public boolean equals(Object obj) {
            IObjectWrapper bytesWrapped;
            if (obj != null && (obj instanceof ICertData)) {
                try {
                    ICertData iCertData = (ICertData) obj;
                    if (iCertData.getHashCode() == hashCode() && (bytesWrapped = iCertData.getBytesWrapped()) != null) {
                        return Arrays.equals(getBytes(), (byte[]) ObjectWrapper.unwrap(bytesWrapped));
                    }
                    return false;
                } catch (RemoteException unused) {
                }
            }
            return false;
        }

        public abstract byte[] getBytes();

        @Override // com.google.android.gms.common.internal.ICertData
        public IObjectWrapper getBytesWrapped() {
            return ObjectWrapper.wrap(getBytes());
        }

        @Override // com.google.android.gms.common.internal.ICertData
        public int getHashCode() {
            return hashCode();
        }

        public int hashCode() {
            return this.zzbc;
        }
    }

    public static synchronized void init(Context context) {
        if (zzaz != null || context == null) {
            return;
        }
        zzaz = context.getApplicationContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.gms.common.zzg zza(java.lang.String r3, com.google.android.gms.common.GoogleCertificates.CertData r4, boolean r5) {
        /*
            zzc()     // Catch: com.google.android.gms.dynamite.DynamiteModule.LoadingException -> L3e
            android.content.Context r0 = com.google.android.gms.common.GoogleCertificates.zzaz
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r0)
            com.google.android.gms.common.GoogleCertificatesQuery r0 = new com.google.android.gms.common.GoogleCertificatesQuery
            r0.<init>(r3, r4, r5)
            com.google.android.gms.common.internal.IGoogleCertificatesApi r1 = com.google.android.gms.common.GoogleCertificates.zzax     // Catch: android.os.RemoteException -> L36
            android.content.Context r2 = com.google.android.gms.common.GoogleCertificates.zzaz     // Catch: android.os.RemoteException -> L36
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: android.os.RemoteException -> L36
            com.google.android.gms.dynamic.IObjectWrapper r2 = com.google.android.gms.dynamic.ObjectWrapper.wrap(r2)     // Catch: android.os.RemoteException -> L36
            boolean r0 = r1.isGoogleOrPlatformSigned(r0, r2)     // Catch: android.os.RemoteException -> L36
            if (r0 == 0) goto L24
            com.google.android.gms.common.zzg r3 = com.google.android.gms.common.zzg.zzg()
            return r3
        L24:
            if (r5 != 0) goto L30
            r0 = 1
            com.google.android.gms.common.zzg r1 = zza(r3, r4, r0)
            boolean r1 = r1.zzbl
            if (r1 == 0) goto L30
            goto L31
        L30:
            r0 = 0
        L31:
            com.google.android.gms.common.zzg r3 = com.google.android.gms.common.zzg.zza(r3, r4, r5, r0)
            return r3
        L36:
            r3 = move-exception
            java.lang.String r4 = "module call"
        L39:
            com.google.android.gms.common.zzg r3 = com.google.android.gms.common.zzg.zza(r4, r3)
            return r3
        L3e:
            r3 = move-exception
            java.lang.String r4 = "module init"
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.GoogleCertificates.zza(java.lang.String, com.google.android.gms.common.GoogleCertificates$CertData, boolean):com.google.android.gms.common.zzg");
    }

    private static void zzc() {
        if (zzax != null) {
            return;
        }
        Preconditions.checkNotNull(zzaz);
        synchronized (zzay) {
            if (zzax == null) {
                zzax = IGoogleCertificatesApi.Stub.asInterface(DynamiteModule.load(zzaz, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.googlecertificates").instantiate("com.google.android.gms.common.GoogleCertificatesImpl"));
            }
        }
    }

    public static synchronized Set<ICertData> zzd() {
        Set<ICertData> set = zzba;
        if (set != null) {
            return set;
        }
        try {
            zzc();
            try {
                IObjectWrapper googleCertificates = zzax.getGoogleCertificates();
                if (googleCertificates == null) {
                    return Collections.emptySet();
                }
                Set<ICertData> setZza = zza((IBinder[]) ObjectWrapper.unwrap(googleCertificates));
                zzba = setZza;
                return setZza;
            } catch (RemoteException unused) {
                return Collections.emptySet();
            }
        } catch (DynamiteModule.LoadingException unused2) {
            return Collections.emptySet();
        }
    }

    public static synchronized Set<ICertData> zze() {
        Set<ICertData> set = zzbb;
        if (set != null) {
            return set;
        }
        try {
            zzc();
            try {
                IObjectWrapper googleReleaseCertificates = zzax.getGoogleReleaseCertificates();
                if (googleReleaseCertificates == null) {
                    return Collections.emptySet();
                }
                Set<ICertData> setZza = zza((IBinder[]) ObjectWrapper.unwrap(googleReleaseCertificates));
                zzbb = setZza;
                return setZza;
            } catch (RemoteException unused) {
                return Collections.emptySet();
            }
        } catch (DynamiteModule.LoadingException unused2) {
            return Collections.emptySet();
        }
    }

    private static Set<ICertData> zza(IBinder[] iBinderArr) {
        HashSet hashSet = new HashSet(iBinderArr.length);
        for (IBinder iBinder : iBinderArr) {
            ICertData iCertDataAsInterface = ICertData.Stub.asInterface(iBinder);
            if (iCertDataAsInterface != null) {
                hashSet.add(iCertDataAsInterface);
            }
        }
        return hashSet;
    }
}
