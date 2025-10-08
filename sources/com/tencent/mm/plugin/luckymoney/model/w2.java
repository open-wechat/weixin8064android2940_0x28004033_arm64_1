package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f136948d;

    public w2(MMPAGView mMPAGView) {
        this.f136948d = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f136948d.g();
    }
}
