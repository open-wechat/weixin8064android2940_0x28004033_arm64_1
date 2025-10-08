package com.tencent.mm.plugin.finder.ui;

/* loaded from: classes9.dex */
public final class q2 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ FinderConversationFragment f121992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(FinderConversationFragment finderConversationFragment) {
        super(2);
        this.f121992d = finderConversationFragment;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t32.t conv = (t32.t) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(conv, "conv");
        FinderConversationFragment fragment = this.f121992d;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        zl2.j jVar = (zl2.j) d05.z.f207384a.b(fragment).a(zl2.j.class);
        zl2.e eVar = zl2.e.f446061f;
        String field_sessionId = conv.field_sessionId;
        kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
        jVar.C3(eVar, field_sessionId, iIntValue);
        return oh5.f0.f319900a;
    }
}
