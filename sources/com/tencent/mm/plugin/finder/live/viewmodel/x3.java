package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class x3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d4 f111054d;

    public x3(d4 d4Var) {
        this.f111054d = d4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d4 d4Var = this.f111054d;
        WxRecyclerView wxRecyclerView = d4Var.f110577g;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("mentionRv");
            throw null;
        }
        androidx.recyclerview.widget.h3 h3VarO0 = wxRecyclerView.o0(0);
        s3 s3Var = h3VarO0 instanceof s3 ? (s3) h3VarO0 : null;
        if (s3Var != null) {
            d4.B3(d4Var, s3Var);
        }
        WxRecyclerView wxRecyclerView2 = d4Var.f110577g;
        if (wxRecyclerView2 != null) {
            wxRecyclerView2.setHasFixedSize(false);
        } else {
            kotlin.jvm.internal.o.o("mentionRv");
            throw null;
        }
    }
}
