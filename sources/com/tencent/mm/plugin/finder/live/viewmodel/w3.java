package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class w3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d4 f111014d;

    public w3(d4 d4Var) {
        this.f111014d = d4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d4 d4Var = this.f111014d;
        if (d4Var.f110582o.size() == 1) {
            WxRecyclerView wxRecyclerView = d4Var.f110577g;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("mentionRv");
                throw null;
            }
            androidx.recyclerview.widget.h3 h3VarO0 = wxRecyclerView.o0(0);
            s3 s3Var = h3VarO0 instanceof s3 ? (s3) h3VarO0 : null;
            if (s3Var != null) {
                d4Var.J3(s3Var);
            }
        }
    }
}
