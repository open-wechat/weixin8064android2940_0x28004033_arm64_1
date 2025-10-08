package com.google.android.gms.common.internal;

import t0.g;

/* loaded from: classes11.dex */
final class zze extends g {
    private final /* synthetic */ ExpirableLruCache zzss;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zze(ExpirableLruCache expirableLruCache, int i16) {
        super(i16);
        this.zzss = expirableLruCache;
    }

    @Override // t0.g
    public final Object create(Object obj) {
        return this.zzss.create(obj);
    }

    @Override // t0.g
    public final void entryRemoved(boolean z16, Object obj, Object obj2, Object obj3) {
        this.zzss.entryRemoved(z16, obj, obj2, obj3);
        synchronized (this.zzss.mLock) {
            if (obj3 == null) {
                try {
                    if (this.zzss.zzct()) {
                        this.zzss.zzsq.remove(obj);
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
            if (obj3 == null && this.zzss.zzcu()) {
                this.zzss.zzsr.remove(obj);
            }
        }
    }

    @Override // t0.g
    public final int sizeOf(Object obj, Object obj2) {
        return this.zzss.sizeOf(obj, obj2);
    }
}
