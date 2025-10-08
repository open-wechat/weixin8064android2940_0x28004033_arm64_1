package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.chatting.component.ListScrollPAGView;

/* loaded from: classes3.dex */
public final class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListScrollPAGView f136501d;

    public a3(ListScrollPAGView listScrollPAGView) {
        this.f136501d = listScrollPAGView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f136501d.g();
    }
}
