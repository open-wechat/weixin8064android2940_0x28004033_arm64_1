package com.tencent.mm.plugin.sns.ui.wsfold;

import android.view.KeyEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class t0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e1 f161576e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f161577f;

    public t0(e1 e1Var, int i16) {
        this.f161576e = e1Var;
        this.f161577f = i16;
    }

    @Override // c75.r
    public View c(RecyclerView recyclerView) {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        View viewA = ImproveMainUIC.f158905t.a(this.f161576e.getContext(), this.f161577f);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1");
        return viewA;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x02b4  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r18, c75.c r19, int r20, int r21, boolean r22, java.util.List r23) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.wsfold.t0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        SnsMethodCalculate.markStartTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1");
        kotlin.jvm.internal.o.g(holder, "holder");
        KeyEvent.Callback callback = holder.itemView;
        kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.item.IImproveItemInterface");
        jz3.s0 s0Var = (jz3.s0) callback;
        e1 e1Var = this.f161576e;
        e1.C3(e1Var).D3(s0Var);
        s0Var.f();
        kotlinx.coroutines.l.d(e1Var.getMainScope(), null, null, new s0(s0Var, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("onViewRecycled", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC$buildItemConvertFactory$1$getItemConvert$1");
    }
}
