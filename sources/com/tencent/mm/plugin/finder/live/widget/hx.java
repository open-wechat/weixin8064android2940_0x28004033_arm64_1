package com.tencent.mm.plugin.finder.live.widget;

import wq4.ky1;

/* loaded from: classes3.dex */
public final class hx implements jx {

    /* renamed from: a */
    public final ky1 f112019a;

    public hx(ky1 data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f112019a = data;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public String Q() {
        return this.f112019a.getString(0);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public String a() {
        return this.f112019a.getString(1);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public String b() {
        return this.f112019a.getString(2);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public String c() {
        return this.f112019a.getString(4);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public void d(int i16) {
        this.f112019a.set(5, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public int e() {
        return this.f112019a.getInteger(5);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public long f() {
        return this.f112019a.getInteger(6) * 1000;
    }
}
