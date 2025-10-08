package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class f implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f34105d;

    public f(h hVar) {
        this.f34105d = hVar;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        this.f34105d.onExitForeground();
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        this.f34105d.onEnterForeground();
    }
}
