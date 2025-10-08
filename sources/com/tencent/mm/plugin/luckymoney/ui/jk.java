package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.chatting.component.ListScrollPAGView;

/* loaded from: classes10.dex */
public final class jk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lk f138445e;

    public jk(String str, lk lkVar) {
        this.f138444d = str;
        this.f138445e = lkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.luckymoney.model.d3 d3Var = com.tencent.mm.plugin.luckymoney.model.d3.f136561a;
        ListScrollPAGView listScrollPAGView = this.f138445e.f138535f;
        if (listScrollPAGView != null) {
            d3Var.f(1, this.f138444d, listScrollPAGView);
        } else {
            kotlin.jvm.internal.o.o("pagView");
            throw null;
        }
    }
}
