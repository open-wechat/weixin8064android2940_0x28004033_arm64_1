package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class cj extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderWxConversationFragment f121322d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj(FinderWxConversationFragment finderWxConversationFragment) {
        super(2);
        this.f121322d = finderWxConversationFragment;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t32.t conv = (t32.t) obj;
        ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(conv, "conv");
        FinderWxConversationFragment fragment = this.f121322d;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        zl2.j jVar = (zl2.j) d05.z.f207384a.b(fragment).a(zl2.j.class);
        zl2.e eVar = zl2.e.f446060e;
        String field_sessionId = conv.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        jVar.C3(eVar, field_sessionId, ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc().S0(1, 3, ""));
        return oh5.f0.f319900a;
    }
}
