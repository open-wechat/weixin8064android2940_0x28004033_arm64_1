package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.chatting.component.ListScrollPAGView;

/* loaded from: classes3.dex */
public final class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136921d;

    public u2(ListScrollPAGView listScrollPAGView) {
        this.f136921d = listScrollPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f136921d.g();
    }
}
