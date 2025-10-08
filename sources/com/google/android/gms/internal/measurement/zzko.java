package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzko extends zzaby<zzko> {
    private static volatile zzko[] zzatd;
    public String name = null;
    public String zzajf = null;
    public Long zzate = null;
    private Float zzarb = null;
    public Double zzarc = null;

    public zzko() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzko[] zzlm() {
        if (zzatd == null) {
            synchronized (zzacc.zzbxg) {
                if (zzatd == null) {
                    zzatd = new zzko[0];
                }
            }
        }
        return zzatd;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzko)) {
            return false;
        }
        zzko zzkoVar = (zzko) obj;
        String str = this.name;
        if (str == null) {
            if (zzkoVar.name != null) {
                return false;
            }
        } else if (!str.equals(zzkoVar.name)) {
            return false;
        }
        String str2 = this.zzajf;
        if (str2 == null) {
            if (zzkoVar.zzajf != null) {
                return false;
            }
        } else if (!str2.equals(zzkoVar.zzajf)) {
            return false;
        }
        Long l16 = this.zzate;
        if (l16 == null) {
            if (zzkoVar.zzate != null) {
                return false;
            }
        } else if (!l16.equals(zzkoVar.zzate)) {
            return false;
        }
        Float f16 = this.zzarb;
        if (f16 == null) {
            if (zzkoVar.zzarb != null) {
                return false;
            }
        } else if (!f16.equals(zzkoVar.zzarb)) {
            return false;
        }
        Double d16 = this.zzarc;
        if (d16 == null) {
            if (zzkoVar.zzarc != null) {
                return false;
            }
        } else if (!d16.equals(zzkoVar.zzarc)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzkoVar.zzbww);
        }
        zzaca zzacaVar2 = zzkoVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        String str = this.name;
        int iHashCode = 0;
        int iHashCode2 = ((-1033079982) + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zzajf;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.zzate;
        int iHashCode4 = (iHashCode3 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Float f16 = this.zzarb;
        int iHashCode5 = (iHashCode4 + (f16 == null ? 0 : f16.hashCode())) * 31;
        Double d16 = this.zzarc;
        int iHashCode6 = (iHashCode5 + (d16 == null ? 0 : d16.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode6 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        String str = this.name;
        if (str != null) {
            iZza += zzabw.zzc(1, str);
        }
        String str2 = this.zzajf;
        if (str2 != null) {
            iZza += zzabw.zzc(2, str2);
        }
        Long l16 = this.zzate;
        if (l16 != null) {
            iZza += zzabw.zzc(3, l16.longValue());
        }
        Float f16 = this.zzarb;
        if (f16 != null) {
            f16.floatValue();
            iZza += zzabw.zzaq(4) + 4;
        }
        Double d16 = this.zzarc;
        if (d16 == null) {
            return iZza;
        }
        d16.doubleValue();
        return iZza + zzabw.zzaq(5) + 8;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 10) {
                this.name = zzabvVar.readString();
            } else if (iZzuw == 18) {
                this.zzajf = zzabvVar.readString();
            } else if (iZzuw == 24) {
                this.zzate = Long.valueOf(zzabvVar.zzuz());
            } else if (iZzuw == 37) {
                this.zzarb = Float.valueOf(Float.intBitsToFloat(zzabvVar.zzva()));
            } else if (iZzuw == 41) {
                this.zzarc = Double.valueOf(Double.longBitsToDouble(zzabvVar.zzvb()));
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        String str = this.name;
        if (str != null) {
            zzabwVar.zzb(1, str);
        }
        String str2 = this.zzajf;
        if (str2 != null) {
            zzabwVar.zzb(2, str2);
        }
        Long l16 = this.zzate;
        if (l16 != null) {
            zzabwVar.zzb(3, l16.longValue());
        }
        Float f16 = this.zzarb;
        if (f16 != null) {
            zzabwVar.zza(4, f16.floatValue());
        }
        Double d16 = this.zzarc;
        if (d16 != null) {
            zzabwVar.zza(5, d16.doubleValue());
        }
        super.zza(zzabwVar);
    }
}
