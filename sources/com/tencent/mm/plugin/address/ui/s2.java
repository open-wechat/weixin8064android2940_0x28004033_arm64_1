package com.tencent.mm.plugin.address.ui;

import com.tencent.mm.autogen.events.NeedVerifyQQEvent;

/* loaded from: classes10.dex */
public class s2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NeedVerifyQQEvent f70251d;

    /* renamed from: e */
    public final /* synthetic */ WalletSelectAddrUI f70252e;

    public s2(WalletSelectAddrUI walletSelectAddrUI, NeedVerifyQQEvent needVerifyQQEvent) {
        this.f70252e = walletSelectAddrUI;
        this.f70251d = needVerifyQQEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f70252e.f70125m.post(new r2(this));
    }
}
