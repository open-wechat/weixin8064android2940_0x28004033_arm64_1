package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import u3.o;

/* loaded from: classes14.dex */
public abstract class zzws<T> {
    private static final Object zzbnc = new Object();
    private static boolean zzbnd;
    private static volatile Boolean zzbne;
    private static volatile Boolean zzbnf;
    private static Context zzqx;
    private final zzxc zzbng;
    final String zzbnh;
    private final String zzbni;
    private final T zzbnj;
    private T zzbnk;
    private volatile zzwp zzbnl;
    private volatile SharedPreferences zzbnm;

    private zzws(zzxc zzxcVar, String str, T t16) {
        this.zzbnk = null;
        this.zzbnl = null;
        this.zzbnm = null;
        if (zzxcVar.zzbns == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zzbng = zzxcVar;
        String strValueOf = String.valueOf(zzxcVar.zzbnt);
        String strValueOf2 = String.valueOf(str);
        this.zzbni = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        String strValueOf3 = String.valueOf(zzxcVar.zzbnu);
        String strValueOf4 = String.valueOf(str);
        this.zzbnh = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        this.zzbnj = t16;
    }

    public static void init(Context context) {
        Context applicationContext;
        synchronized (zzbnc) {
            if (!context.isDeviceProtectedStorage() && (applicationContext = context.getApplicationContext()) != null) {
                context = applicationContext;
            }
            if (zzqx != context) {
                zzbne = null;
            }
            zzqx = context;
        }
        zzbnd = false;
    }

    public static zzws<Double> zza(zzxc zzxcVar, String str, double d16) {
        return new zzwz(zzxcVar, str, Double.valueOf(d16));
    }

    public static boolean zzd(final String str, boolean z16) {
        final boolean z17 = false;
        try {
            if (zzsa()) {
                return ((Boolean) zza(new zzxb(str, z17) { // from class: com.google.android.gms.internal.measurement.zzwv
                    private final String zzbnp;
                    private final boolean zzbnq = false;

                    {
                        this.zzbnp = str;
                    }

                    @Override // com.google.android.gms.internal.measurement.zzxb
                    public final Object zzsc() {
                        return Boolean.valueOf(zzwn.zza(zzws.zzqx.getContentResolver(), this.zzbnp, this.zzbnq));
                    }
                })).booleanValue();
            }
        } catch (SecurityException unused) {
        }
        return false;
    }

    private final T zzry() {
        if (zzd("gms:phenotype:phenotype_flag:debug_bypass_phenotype", false)) {
            String strValueOf = String.valueOf(this.zzbnh);
            if (strValueOf.length() == 0) {
                return null;
            }
            "Bypass reading Phenotype values for flag: ".concat(strValueOf);
            return null;
        }
        if (this.zzbng.zzbns == null) {
            return null;
        }
        if (this.zzbnl == null) {
            this.zzbnl = zzwp.zza(zzqx.getContentResolver(), this.zzbng.zzbns);
        }
        final zzwp zzwpVar = this.zzbnl;
        String str = (String) zza(new zzxb(this, zzwpVar) { // from class: com.google.android.gms.internal.measurement.zzwt
            private final zzws zzbnn;
            private final zzwp zzbno;

            {
                this.zzbnn = this;
                this.zzbno = zzwpVar;
            }

            @Override // com.google.android.gms.internal.measurement.zzxb
            public final Object zzsc() {
                return this.zzbno.zzrt().get(this.zzbnn.zzbnh);
            }
        });
        if (str != null) {
            return zzey(str);
        }
        return null;
    }

    private final T zzrz() {
        if (!zzsa()) {
            return null;
        }
        try {
            String str = (String) zza(new zzxb(this) { // from class: com.google.android.gms.internal.measurement.zzwu
                private final zzws zzbnn;

                {
                    this.zzbnn = this;
                }

                @Override // com.google.android.gms.internal.measurement.zzxb
                public final Object zzsc() {
                    return this.zzbnn.zzsb();
                }
            });
            if (str != null) {
                return zzey(str);
            }
            return null;
        } catch (SecurityException unused) {
            String strValueOf = String.valueOf(this.zzbnh);
            if (strValueOf.length() == 0) {
                return null;
            }
            "Unable to read GServices for flag: ".concat(strValueOf);
            return null;
        }
    }

    private static boolean zzsa() {
        if (zzbne == null) {
            Context context = zzqx;
            if (context == null) {
                return false;
            }
            zzbne = Boolean.valueOf(o.a(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0);
        }
        return zzbne.booleanValue();
    }

    public final T get() {
        if (zzqx == null) {
            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
        }
        T tZzry = zzry();
        if (tZzry != null) {
            return tZzry;
        }
        T tZzrz = zzrz();
        return tZzrz != null ? tZzrz : this.zzbnj;
    }

    public abstract T zzey(String str);

    public final /* synthetic */ String zzsb() {
        return zzwn.zza(zzqx.getContentResolver(), this.zzbni, (String) null);
    }

    public /* synthetic */ zzws(zzxc zzxcVar, String str, Object obj, zzww zzwwVar) {
        this(zzxcVar, str, obj);
    }

    public static zzws<Integer> zza(zzxc zzxcVar, String str, int i16) {
        return new zzwx(zzxcVar, str, Integer.valueOf(i16));
    }

    public static zzws<Long> zza(zzxc zzxcVar, String str, long j16) {
        return new zzww(zzxcVar, str, Long.valueOf(j16));
    }

    public static zzws<String> zza(zzxc zzxcVar, String str, String str2) {
        return new zzxa(zzxcVar, str, str2);
    }

    public static zzws<Boolean> zza(zzxc zzxcVar, String str, boolean z16) {
        return new zzwy(zzxcVar, str, Boolean.valueOf(z16));
    }

    private static <V> V zza(zzxb<V> zzxbVar) {
        try {
            return zzxbVar.zzsc();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zzxbVar.zzsc();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
