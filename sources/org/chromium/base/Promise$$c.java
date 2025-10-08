package org.chromium.base;

/* loaded from: classes14.dex */
public final /* synthetic */ class Promise$$c implements Callback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Promise f321529d;

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void lambda$bind$0(Object obj) {
        this.f321529d.reject((Exception) obj);
    }
}
