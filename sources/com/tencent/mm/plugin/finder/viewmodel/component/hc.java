package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import wq4.ow0;

/* loaded from: classes2.dex */
public final class hc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f126542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f126543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(xc xcVar, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f126542d = xcVar;
        this.f126543e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f126542d.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = "\u4ea7\u751f\u4e86\u65b0\u7684\u4e92\u52a8\u5f3a\u5316\u64cd\u4f5c\uff0c\u5220\u9664 " + ((ow0) this.f126543e.f66523d).f406848d.size() + " \u6761\u5220\u9664\u65e7\u7684\u5f3a\u5316\u6d41Feed";
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
