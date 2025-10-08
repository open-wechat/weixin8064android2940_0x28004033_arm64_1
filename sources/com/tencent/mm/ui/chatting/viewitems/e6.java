package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public final class e6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f190869f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        super(0);
        this.f190867d = cVar;
        this.f190868e = i8Var;
        this.f190869f = str;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.storage.i8 i8Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardViewHolder", "get card height", null);
        nx4.c cVar = this.f190867d;
        if (cVar != null && (i8Var = this.f190868e) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardViewHolder", "enable scrollToLastProtect", null);
            com.tencent.mm.storage.i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6(this.f190869f);
            if (i8VarB6 != null && i8VarB6.getMsgId() == i8Var.getMsgId()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardViewHolder", "is last item, scrollToLastProtect", null);
                cVar.I(true, true, true);
            }
        }
        return oh5.f0.f319900a;
    }
}
