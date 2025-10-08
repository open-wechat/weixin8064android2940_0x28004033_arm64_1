package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.chatting.component.ListScrollPAGView;

/* loaded from: classes3.dex */
public final class z2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f137044d;

    public z2(ListScrollPAGView listScrollPAGView) {
        this.f137044d = listScrollPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f137044d.g();
    }
}
