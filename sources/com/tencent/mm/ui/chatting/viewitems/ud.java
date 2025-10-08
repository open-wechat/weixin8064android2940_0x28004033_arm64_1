package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class ud implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f192795a;

    public ud(i40.d0 d0Var) {
        this.f192795a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "openLiteApp fail %s.", this.f192795a.f266620a);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.msgquote.QuoteMsgSourceClickLogic", "openLiteApp success %s.", this.f192795a.f266620a);
    }
}
