package com.tencent.matrix.lifecycle.supervisor;

/* loaded from: classes11.dex */
public final class g0 implements com.tencent.matrix.lifecycle.k {

    /* renamed from: d */
    public final /* synthetic */ di5.a f34252d;

    public g0(di5.a aVar) {
        this.f34252d = aVar;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        com.tencent.matrix.lifecycle.q0.f34198f.a().post(new f0(this));
    }
}
