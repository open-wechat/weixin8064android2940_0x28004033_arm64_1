package com.google.android.gms.internal.measurement;

import java.io.PrintStream;
import java.util.List;

/* loaded from: classes11.dex */
final class zzxh extends zzxe {
    private final zzxf zzbod = new zzxf();

    @Override // com.google.android.gms.internal.measurement.zzxe
    public final void zza(Throwable th6, PrintStream printStream) {
        th6.printStackTrace(printStream);
        List<Throwable> listZza = this.zzbod.zza(th6, false);
        if (listZza == null) {
            return;
        }
        synchronized (listZza) {
            for (Throwable th7 : listZza) {
                printStream.print("Suppressed: ");
                th7.printStackTrace(printStream);
            }
        }
    }
}
