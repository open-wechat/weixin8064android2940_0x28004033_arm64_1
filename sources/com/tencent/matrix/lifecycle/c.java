package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public final class c implements k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f34102d;

    public c(g gVar) {
        this.f34102d = gVar;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        this.f34102d.b();
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        this.f34102d.a();
    }
}
