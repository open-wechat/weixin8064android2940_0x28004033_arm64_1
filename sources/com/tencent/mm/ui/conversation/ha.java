package com.tencent.mm.ui.conversation;

import com.tencent.mm.openim.api.OpenIMKefuStartConversationRequest;

/* loaded from: classes7.dex */
public final class ha extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI f194854d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha(OpenImKefuServiceConversationUI openImKefuServiceConversationUI) {
        super(1);
        this.f194854d = openImKefuServiceConversationUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        mx0.u uVar = (mx0.u) obj;
        l9 l9Var = OpenImKefuServiceConversationUI.f194472o;
        OpenImKefuServiceConversationUI openImKefuServiceConversationUI = this.f194854d;
        int i16 = ((Boolean) ((oh5.n) openImKefuServiceConversationUI.f194476i).getValue()).booleanValue() ? 24 : 23;
        nx0.g0 g0Var = uVar instanceof nx0.g0 ? (nx0.g0) uVar : null;
        OpenIMKefuStartConversationRequest openIMKefuStartConversationRequestO6 = openImKefuServiceConversationUI.O6();
        kotlin.jvm.internal.o.d(openIMKefuStartConversationRequestO6);
        sx0.f.c(g0Var, i16, openIMKefuStartConversationRequestO6.f68087f, 0L, 8, null);
        if (uVar != null ? kotlin.jvm.internal.o.b(Boolean.valueOf(((nx0.g0) uVar).field_needReport), Boolean.TRUE) : false) {
            ox0.j1 j1Var = ox0.j1.f322901a;
            nx0.g0 g0Var2 = (nx0.g0) uVar;
            String str = g0Var2.field_username;
            kotlin.jvm.internal.o.f(str, "getUsername(...)");
            String field_locationType = g0Var2.field_locationType;
            kotlin.jvm.internal.o.f(field_locationType, "field_locationType");
            ox0.j1.b(j1Var, str, field_locationType, 1, null, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
