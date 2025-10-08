package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.view.MMPAGView;

/* loaded from: classes3.dex */
public final class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f136981d;

    public x2(MMPAGView mMPAGView) {
        this.f136981d = mMPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f136981d.g();
    }
}
