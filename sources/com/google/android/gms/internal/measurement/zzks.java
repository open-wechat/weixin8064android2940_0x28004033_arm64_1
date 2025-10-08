package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
public final class zzks extends zzaby<zzks> {
    private static volatile zzks[] zzaum;
    public Long zzaun = null;
    public String name = null;
    public String zzajf = null;
    public Long zzate = null;
    private Float zzarb = null;
    public Double zzarc = null;

    public zzks() {
        this.zzbww = null;
        this.zzbxh = -1;
    }

    public static zzks[] zzlo() {
        if (zzaum == null) {
            synchronized (zzacc.zzbxg) {
                if (zzaum == null) {
                    zzaum = new zzks[0];
                }
            }
        }
        return zzaum;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzks)) {
            return false;
        }
        zzks zzksVar = (zzks) obj;
        Long l16 = this.zzaun;
        if (l16 == null) {
            if (zzksVar.zzaun != null) {
                return false;
            }
        } else if (!l16.equals(zzksVar.zzaun)) {
            return false;
        }
        String str = this.name;
        if (str == null) {
            if (zzksVar.name != null) {
                return false;
            }
        } else if (!str.equals(zzksVar.name)) {
            return false;
        }
        String str2 = this.zzajf;
        if (str2 == null) {
            if (zzksVar.zzajf != null) {
                return false;
            }
        } else if (!str2.equals(zzksVar.zzajf)) {
            return false;
        }
        Long l17 = this.zzate;
        if (l17 == null) {
            if (zzksVar.zzate != null) {
                return false;
            }
        } else if (!l17.equals(zzksVar.zzate)) {
            return false;
        }
        Float f16 = this.zzarb;
        if (f16 == null) {
            if (zzksVar.zzarb != null) {
                return false;
            }
        } else if (!f16.equals(zzksVar.zzarb)) {
            return false;
        }
        Double d16 = this.zzarc;
        if (d16 == null) {
            if (zzksVar.zzarc != null) {
                return false;
            }
        } else if (!d16.equals(zzksVar.zzarc)) {
            return false;
        }
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            return this.zzbww.equals(zzksVar.zzbww);
        }
        zzaca zzacaVar2 = zzksVar.zzbww;
        return zzacaVar2 == null || zzacaVar2.isEmpty();
    }

    public final int hashCode() {
        Long l16 = this.zzaun;
        int iHashCode = 0;
        int iHashCode2 = ((-1033079858) + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str = this.name;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.zzajf;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l17 = this.zzate;
        int iHashCode5 = (iHashCode4 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Float f16 = this.zzarb;
        int iHashCode6 = (iHashCode5 + (f16 == null ? 0 : f16.hashCode())) * 31;
        Double d16 = this.zzarc;
        int iHashCode7 = (iHashCode6 + (d16 == null ? 0 : d16.hashCode())) * 31;
        zzaca zzacaVar = this.zzbww;
        if (zzacaVar != null && !zzacaVar.isEmpty()) {
            iHashCode = this.zzbww.hashCode();
        }
        return iHashCode7 + iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final int zza() {
        int iZza = super.zza();
        Long l16 = this.zzaun;
        if (l16 != null) {
            iZza += zzabw.zzc(1, l16.longValue());
        }
        String str = this.name;
        if (str != null) {
            iZza += zzabw.zzc(2, str);
        }
        String str2 = this.zzajf;
        if (str2 != null) {
            iZza += zzabw.zzc(3, str2);
        }
        Long l17 = this.zzate;
        if (l17 != null) {
            iZza += zzabw.zzc(4, l17.longValue());
        }
        Float f16 = this.zzarb;
        if (f16 != null) {
            f16.floatValue();
            iZza += zzabw.zzaq(5) + 4;
        }
        Double d16 = this.zzarc;
        if (d16 == null) {
            return iZza;
        }
        d16.doubleValue();
        return iZza + zzabw.zzaq(6) + 8;
    }

    @Override // com.google.android.gms.internal.measurement.zzace
    public final /* synthetic */ zzace zzb(zzabv zzabvVar) throws zzacd {
        while (true) {
            int iZzuw = zzabvVar.zzuw();
            if (iZzuw == 0) {
                return this;
            }
            if (iZzuw == 8) {
                this.zzaun = Long.valueOf(zzabvVar.zzuz());
            } else if (iZzuw == 18) {
                this.name = zzabvVar.readString();
            } else if (iZzuw == 26) {
                this.zzajf = zzabvVar.readString();
            } else if (iZzuw == 32) {
                this.zzate = Long.valueOf(zzabvVar.zzuz());
            } else if (iZzuw == 45) {
                this.zzarb = Float.valueOf(Float.intBitsToFloat(zzabvVar.zzva()));
            } else if (iZzuw == 49) {
                this.zzarc = Double.valueOf(Double.longBitsToDouble(zzabvVar.zzvb()));
            } else if (!super.zza(zzabvVar, iZzuw)) {
                return this;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaby, com.google.android.gms.internal.measurement.zzace
    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Long l16 = this.zzaun;
        if (l16 != null) {
            zzabwVar.zzb(1, l16.longValue());
        }
        String str = this.name;
        if (str != null) {
            zzabwVar.zzb(2, str);
        }
        String str2 = this.zzajf;
        if (str2 != null) {
            zzabwVar.zzb(3, str2);
        }
        Long l17 = this.zzate;
        if (l17 != null) {
            zzabwVar.zzb(4, l17.longValue());
        }
        Float f16 = this.zzarb;
        if (f16 != null) {
            zzabwVar.zza(5, f16.floatValue());
        }
        Double d16 = this.zzarc;
        if (d16 != null) {
            zzabwVar.zza(6, d16.doubleValue());
        }
        super.zza(zzabwVar);
    }
}
