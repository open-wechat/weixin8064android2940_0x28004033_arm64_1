package com.google.android.gms.internal.stable;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes11.dex */
final class zzj extends ContentObserver {
    public zzj(Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z16) {
        zzi.zzagy.set(true);
    }
}
