package com.google.android.gms.internal.stable;

/* loaded from: classes11.dex */
final class zzo extends zzl {
    private final zzm zzahm = new zzm();

    @Override // com.google.android.gms.internal.stable.zzl
    public final void zza(Throwable th6, Throwable th7) {
        if (th7 == th6) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th7);
        }
        if (th7 == null) {
            throw new NullPointerException("The suppressed exception cannot be null.");
        }
        this.zzahm.zza(th6, true).add(th7);
    }
}
