package com.tencent.mm.plugin.finder.live.widget;

import wq4.yw2;

/* loaded from: classes3.dex */
public final class ix implements jx {

    /* renamed from: a, reason: collision with root package name */
    public final yw2 f112121a;

    /* renamed from: b, reason: collision with root package name */
    public final long f112122b;

    public ix(yw2 data, long j16) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f112121a = data;
        this.f112122b = j16;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public String Q() {
        return this.f112121a.getString(2);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public String a() {
        return this.f112121a.getString(0);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public String b() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public String c() {
        return this.f112121a.getString(1);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public void d(int i16) {
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public int e() {
        return -1;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.jx
    public long f() {
        return this.f112122b;
    }
}
