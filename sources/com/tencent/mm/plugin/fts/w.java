package com.tencent.mm.plugin.fts;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fs2.c f130010d;

    /* renamed from: e */
    public final /* synthetic */ int f130011e;

    /* renamed from: f */
    public final /* synthetic */ fs2.c f130012f;

    /* renamed from: g */
    public final /* synthetic */ int f130013g;

    /* renamed from: h */
    public final /* synthetic */ b0 f130014h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(fs2.c cVar, int i16, fs2.c cVar2, int i17, b0 b0Var) {
        super(0);
        this.f130010d = cVar;
        this.f130011e = i16;
        this.f130012f = cVar2;
        this.f130013g = i17;
        this.f130014h = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("add base search task:");
        fs2.c cVar = this.f130010d;
        sb6.append(cVar.getName());
        sb6.append('|');
        sb6.append(this.f130011e);
        sb6.append(" current:");
        sb6.append(this.f130012f.getName());
        sb6.append('|');
        sb6.append(this.f130013g);
        m2.j("MicroMsg.FTS.FTSThreadPoolQueue", sb6.toString(), null);
        b0 b0Var = this.f130014h;
        b0.f(b0Var).add(cVar);
        b0Var.h();
        return oh5.f0.f319900a;
    }
}
