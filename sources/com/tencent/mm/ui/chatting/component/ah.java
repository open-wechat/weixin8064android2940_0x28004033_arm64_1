package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class ah implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hx4.k0 f186990d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f186991e;

    public ah(ug ugVar, hx4.k0 k0Var, String str) {
        this.f186990d = k0Var;
        this.f186991e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((n8) this.f186990d).f187816e.K0(this.f186991e, -1, false);
    }
}
