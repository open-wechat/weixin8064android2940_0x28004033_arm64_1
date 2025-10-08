package com.tencent.mm.plugin.finder.live.plugin;

import wq4.rv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class h00 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f106801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i00 f106802e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h00(di5.a aVar, i00 i00Var) {
        super(1);
        this.f106801d = aVar;
        this.f106802e = i00Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ym2 ci6 = (ym2) obj;
        kotlin.jvm.internal.o.g(ci6, "ci");
        wq4.l1 l1Var = (wq4.l1) ci6.getCustom(19);
        if (l1Var != null) {
            com.tencent.mm.plugin.finder.assist.a.b(l1Var);
        }
        md2.o.d((rv1) this.f106801d.invoke(), ci6);
        this.f106802e.c();
        return oh5.f0.f319900a;
    }
}
