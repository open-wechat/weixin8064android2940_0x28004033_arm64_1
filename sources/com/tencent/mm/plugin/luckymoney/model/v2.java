package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.chatting.component.ListScrollPAGView;

/* loaded from: classes3.dex */
public final class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136942d;

    public v2(ListScrollPAGView listScrollPAGView) {
        this.f136942d = listScrollPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f136942d.d();
        ((rd5.t0) rd5.t0.f344539d).B(new u2(this.f136942d));
    }
}
