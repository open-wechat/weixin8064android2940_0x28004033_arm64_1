package com.tencent.matrix.lifecycle.supervisor;

import java.util.Map;

/* loaded from: classes10.dex */
public final class b implements com.tencent.matrix.lifecycle.k, com.tencent.matrix.lifecycle.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f34234d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f34235e;

    public b(Map.Entry entry, di5.p pVar) {
        this.f34234d = entry;
        this.f34235e = pVar;
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        this.f34235e.invoke(this.f34234d.getKey(), Boolean.FALSE);
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        this.f34235e.invoke(this.f34234d.getKey(), Boolean.TRUE);
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return true;
    }
}
