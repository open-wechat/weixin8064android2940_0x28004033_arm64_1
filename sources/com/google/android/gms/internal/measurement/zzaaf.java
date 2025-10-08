package com.google.android.gms.internal.measurement;

/* loaded from: classes11.dex */
final class zzaaf implements zzaak {
    private zzaak[] zzbtf;

    public zzaaf(zzaak... zzaakVarArr) {
        this.zzbtf = zzaakVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.zzaak
    public final boolean zzd(Class<?> cls) {
        for (zzaak zzaakVar : this.zzbtf) {
            if (zzaakVar.zzd(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzaak
    public final zzaaj zze(Class<?> cls) {
        for (zzaak zzaakVar : this.zzbtf) {
            if (zzaakVar.zzd(cls)) {
                return zzaakVar.zze(cls);
            }
        }
        String name = cls.getName();
        throw new UnsupportedOperationException(name.length() != 0 ? "No factory is available for message type: ".concat(name) : new String("No factory is available for message type: "));
    }
}
