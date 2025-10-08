package com.tencent.mm.plugin.luckymoney.ui;

import com.tencent.mm.chatting.component.ListScrollPAGView;

/* loaded from: classes10.dex */
public final class hk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f138362d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lk f138363e;

    public hk(String str, lk lkVar) {
        this.f138362d = str;
        this.f138363e = lkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.luckymoney.model.d3 d3Var = com.tencent.mm.plugin.luckymoney.model.d3.f136561a;
        ListScrollPAGView listScrollPAGView = this.f138363e.f138537h;
        if (listScrollPAGView != null) {
            d3Var.f(1, this.f138362d, listScrollPAGView);
        } else {
            kotlin.jvm.internal.o.o("pagWidgetView");
            throw null;
        }
    }
}
