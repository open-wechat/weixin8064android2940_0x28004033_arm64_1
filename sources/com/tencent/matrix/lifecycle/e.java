package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class e implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f34104d;

    public e(h hVar) {
        this.f34104d = hVar;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        this.f34104d.onExitForeground();
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        this.f34104d.onEnterForeground();
    }
}
