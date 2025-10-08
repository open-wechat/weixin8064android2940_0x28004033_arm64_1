package com.google.android.gms.internal.gcm;

/* loaded from: classes11.dex */
final class zzj extends zzg {
    private final zzh zzdi = new zzh();

    @Override // com.google.android.gms.internal.gcm.zzg
    public final void zzd(Throwable th6, Throwable th7) {
        if (th7 == th6) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th7);
        }
        if (th7 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.zzdi.zzd(th6, true).add(th7);
    }
}
