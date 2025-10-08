package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class a3 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i40.d0 f189861a;

    public a3(e3 e3Var, i40.d0 d0Var) {
        this.f189861a = d0Var;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlHistoryListPresenter", "openLiteApp fail %s.", this.f189861a.f266620a);
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlHistoryListPresenter", "openLiteApp success %s.", this.f189861a.f266620a);
    }
}
