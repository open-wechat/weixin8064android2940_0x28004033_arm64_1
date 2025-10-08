package com.tencent.mm.wallet_core.model;

import com.tencent.mm.autogen.events.WxPayGdprResultEvent;

/* loaded from: classes10.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxPayGdprResultEvent f200543d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JumpRemind$1 f200544e;

    public g0(JumpRemind$1 jumpRemind$1, WxPayGdprResultEvent wxPayGdprResultEvent) {
        this.f200544e = jumpRemind$1;
        this.f200543d = wxPayGdprResultEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f200543d.f52341g.f212277a;
        JumpRemind$1 jumpRemind$1 = this.f200544e;
        if (str == "agree_privacy") {
            jumpRemind$1.f200487d.f200612h.onUrlOk();
        } else {
            jumpRemind$1.f200487d.f200612h.onUrlCancel();
        }
    }
}
