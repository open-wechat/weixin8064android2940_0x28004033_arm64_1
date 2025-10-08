package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class h2 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f95141d;

    public h2(l2 l2Var) {
        this.f95141d = l2Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        l2 l2Var = this.f95141d;
        g4Var.f(0, l2Var.f95163d.getString(R.string.f47136ca4));
        g4Var.a(2, R.string.ccl);
        g4Var.f(1, l2Var.f95163d.getContext().getString(R.string.f46338t0));
    }
}
