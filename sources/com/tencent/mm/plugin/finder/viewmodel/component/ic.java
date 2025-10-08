package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import wq4.ow0;

/* loaded from: classes2.dex */
public final class ic extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xc f126651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f126652e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ic(xc xcVar, com.tencent.mm.modelbase.f fVar) {
        super(0);
        this.f126651d = xcVar;
        this.f126652e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        Activity context = this.f126651d.getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = "\u5728\u56de\u5305\u524d\u5df2\u7ecf\u53d6\u6d88\u5bf9\u5e94\u7684\u4e92\u52a8\u64cd\u4f5c\uff0c\u53d6\u6d88" + ((ow0) this.f126652e.f66523d).f406848d.size() + " \u6761\u5f3a\u5316\u6d41Feed\u7684\u63d2\u5165";
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
