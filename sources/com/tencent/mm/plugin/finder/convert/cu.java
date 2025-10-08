package com.tencent.mm.plugin.finder.convert;

import java.util.List;

/* loaded from: classes2.dex */
public final class cu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ tu f97569d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f97570e;

    /* renamed from: f */
    public final /* synthetic */ int f97571f;

    /* renamed from: g */
    public final /* synthetic */ int f97572g;

    /* renamed from: h */
    public final /* synthetic */ boolean f97573h;

    /* renamed from: i */
    public final /* synthetic */ List f97574i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu(tu tuVar, c75.s0 s0Var, int i16, int i17, boolean z16, List list) {
        super(1);
        this.f97569d = tuVar;
        this.f97570e = s0Var;
        this.f97571f = i16;
        this.f97572g = i17;
        this.f97573h = z16;
        this.f97574i = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.feed.kr it = (com.tencent.mm.plugin.finder.feed.kr) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!it.f101354f.isEmpty()) {
            this.f97569d.h(this.f97570e, it, this.f97571f, this.f97572g, this.f97573h, this.f97574i);
        }
        return oh5.f0.f319900a;
    }
}
