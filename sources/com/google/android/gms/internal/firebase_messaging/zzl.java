package com.google.android.gms.internal.firebase_messaging;

/* loaded from: classes11.dex */
final class zzl extends zzi {
    private final zzj zzk = new zzj();

    @Override // com.google.android.gms.internal.firebase_messaging.zzi
    public final void zza(Throwable th6, Throwable th7) {
        if (th7 == th6) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th7);
        }
        if (th7 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.zzk.zza(th6, true).add(th7);
    }
}
