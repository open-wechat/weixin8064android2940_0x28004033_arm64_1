package com.tencent.mm.plugin.textstatus.ui;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class f1 extends a {

    /* renamed from: J, reason: collision with root package name */
    public int f163974J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(c75.s itemConvertFactory, ArrayList data) {
        super(itemConvertFactory, data);
        kotlin.jvm.internal.o.g(itemConvertFactory, "itemConvertFactory");
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        StringBuilder sb6 = new StringBuilder("onViewAttachedToWindow count:");
        int i16 = this.f163974J + 1;
        this.f163974J = i16;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("RecyclerViewAdapterEx", sb6.toString(), null);
        Object obj = holder.f20434h;
        if (obj instanceof e3) {
            e3 e3Var = (e3) obj;
            e3Var.getClass();
            try {
                e3Var.u(e3Var.A);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n(e3Var.f163923e, th6, "update handleThirdBack failed", new Object[0]);
            }
        }
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0, androidx.recyclerview.widget.c2
    /* renamed from: y0 */
    public void onViewDetachedFromWindow(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        StringBuilder sb6 = new StringBuilder("onViewDetachedFromWindow count:");
        int i16 = this.f163974J - 1;
        this.f163974J = i16;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("RecyclerViewAdapterEx", sb6.toString(), null);
        Object obj = holder.f20434h;
        if (obj instanceof e3) {
            ((e3) obj).y();
        }
    }
}
