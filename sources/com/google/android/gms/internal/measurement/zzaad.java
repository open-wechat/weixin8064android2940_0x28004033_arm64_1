package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzzq;
import com.google.protobuf.n0;

/* loaded from: classes11.dex */
final class zzaad implements zzaaw {
    private static final zzaak zzbte = new zzaae();
    private final zzaak zzbtd;

    public zzaad() {
        this(new zzaaf(zzzp.zztl(), zzts()));
    }

    private static boolean zza(zzaaj zzaajVar) {
        return zzaajVar.zztw() == zzzq.zzb.zzbsk;
    }

    private static zzaak zzts() {
        try {
            int i16 = n0.f26947a;
            return (zzaak) n0.class.getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return zzbte;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzaaw
    public final <T> zzaav<T> zzg(Class<T> cls) {
        zzaax.zzh(cls);
        zzaaj zzaajVarZze = this.zzbtd.zze(cls);
        if (zzaajVarZze.zztx()) {
            return zzzq.class.isAssignableFrom(cls) ? zzaap.zza(zzaax.zzug(), zzzl.zztg(), zzaajVarZze.zzty()) : zzaap.zza(zzaax.zzue(), zzzl.zzth(), zzaajVarZze.zzty());
        }
        if (!zzzq.class.isAssignableFrom(cls)) {
            boolean zZza = zza(zzaajVarZze);
            zzaaq zzaaqVarZzua = zzaas.zzua();
            zzzz zzzzVarZztq = zzzz.zztq();
            return zZza ? zzaao.zza(cls, zzaajVarZze, zzaaqVarZzua, zzzzVarZztq, zzaax.zzue(), zzzl.zzth(), zzaai.zztt()) : zzaao.zza(cls, zzaajVarZze, zzaaqVarZzua, zzzzVarZztq, zzaax.zzuf(), null, zzaai.zztt());
        }
        boolean zZza2 = zza(zzaajVarZze);
        zzaaq zzaaqVarZzub = zzaas.zzub();
        zzzz zzzzVarZztr = zzzz.zztr();
        zzabj<?, ?> zzabjVarZzug = zzaax.zzug();
        return zZza2 ? zzaao.zza(cls, zzaajVarZze, zzaaqVarZzub, zzzzVarZztr, zzabjVarZzug, zzzl.zztg(), zzaai.zztu()) : zzaao.zza(cls, zzaajVarZze, zzaaqVarZzub, zzzzVarZztr, zzabjVarZzug, null, zzaai.zztu());
    }

    private zzaad(zzaak zzaakVar) {
        this.zzbtd = (zzaak) zzzr.zza(zzaakVar, "messageInfoFactory");
    }
}
