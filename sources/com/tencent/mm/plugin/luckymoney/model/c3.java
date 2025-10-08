package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.chatting.component.ListScrollPAGView;

/* loaded from: classes10.dex */
public final class c3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136549d;

    public c3(ListScrollPAGView listScrollPAGView) {
        this.f136549d = listScrollPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListScrollPAGView listScrollPAGView = this.f136549d;
        listScrollPAGView.n();
        listScrollPAGView.setProgress(0.0d);
    }
}
