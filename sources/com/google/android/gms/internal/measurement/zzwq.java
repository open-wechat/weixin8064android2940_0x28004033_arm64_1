package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes14.dex */
final class zzwq extends ContentObserver {
    private final /* synthetic */ zzwp zzbnb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzwq(zzwp zzwpVar, Handler handler) {
        super(null);
        this.zzbnb = zzwpVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z16) {
        this.zzbnb.zzru();
        this.zzbnb.zzrw();
    }
}
