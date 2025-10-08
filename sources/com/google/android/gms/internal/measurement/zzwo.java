package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes11.dex */
final class zzwo extends ContentObserver {
    public zzwo(Handler handler) {
        super(null);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z16) {
        zzwn.zzbmk.set(true);
    }
}
