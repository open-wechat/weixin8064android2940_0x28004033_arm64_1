package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzfh implements Runnable {
    private final /* synthetic */ int zzaix;
    private final /* synthetic */ String zzaiy;
    private final /* synthetic */ Object zzaiz;
    private final /* synthetic */ Object zzaja;
    private final /* synthetic */ Object zzajb;
    private final /* synthetic */ zzfg zzajc;

    public zzfh(zzfg zzfgVar, int i16, String str, Object obj, Object obj2, Object obj3) {
        this.zzajc = zzfgVar;
        this.zzaix = i16;
        this.zzaiy = str;
        this.zzaiz = obj;
        this.zzaja = obj2;
        this.zzajb = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfg zzfgVar;
        char c16;
        zzfr zzfrVarZzgf = this.zzajc.zzacw.zzgf();
        if (!zzfrVarZzgf.isInitialized()) {
            this.zzajc.zza(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (this.zzajc.zzaim == 0) {
            if (this.zzajc.zzgg().zzds()) {
                zzfgVar = this.zzajc;
                c16 = 'C';
            } else {
                zzfgVar = this.zzajc;
                c16 = 'c';
            }
            zzfgVar.zzaim = c16;
        }
        if (this.zzajc.zzadu < 0) {
            zzfg.zza(this.zzajc, 12451L);
        }
        char cCharAt = "01VDIWEA?".charAt(this.zzaix);
        char c17 = this.zzajc.zzaim;
        long j16 = this.zzajc.zzadu;
        String strZza = zzfg.zza(true, this.zzaiy, this.zzaiz, this.zzaja, this.zzajb);
        StringBuilder sb6 = new StringBuilder(String.valueOf(strZza).length() + 24);
        sb6.append("2");
        sb6.append(cCharAt);
        sb6.append(c17);
        sb6.append(j16);
        sb6.append(":");
        sb6.append(strZza);
        String string = sb6.toString();
        if (string.length() > 1024) {
            string = this.zzaiy.substring(0, 1024);
        }
        zzfrVarZzgf.zzajt.zzc(string, 1L);
    }
}
