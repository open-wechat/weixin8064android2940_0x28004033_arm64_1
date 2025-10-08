package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.plugin.msgquote.model.MsgQuoteItem;

/* loaded from: classes14.dex */
public final class f0 extends y {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f187358e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187359f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MsgQuoteItem f187360g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var, com.tencent.mm.storage.i8 i8Var, MsgQuoteItem msgQuoteItem, int i16, String str) {
        super(i16, str);
        this.f187358e = g0Var;
        this.f187359f = i8Var;
        this.f187360g = msgQuoteItem;
    }

    @Override // com.tencent.mm.ui.chatting.component.y
    public rn0.q a() {
        com.tencent.mm.storage.i8 i8VarB = b();
        if (i8VarB != null) {
            return this.f187358e.n0(i8VarB);
        }
        return null;
    }

    @Override // com.tencent.mm.ui.chatting.component.y
    public com.tencent.mm.storage.i8 c() {
        g0 g0Var = this.f187358e;
        boolean zB = g0Var.f186947d.B();
        String strV = g0Var.f186947d.v();
        com.tencent.mm.storage.i8 i8Var = this.f187359f;
        return com.tencent.mm.ui.chatting.viewitems.wd.b(zB, strV, i8Var.getMsgId(), i8Var.V0(), this.f187360g, "toParamsPack");
    }
}
