package com.tencent.mm.plugin.fav.ui.detail;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class m1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f95166d;

    public m1(q1 q1Var) {
        this.f95166d = q1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        q1 q1Var = this.f95166d;
        if (q1Var.f95183d.getIntent().getBooleanExtra("key_detail_can_share_to_friend", true)) {
            g4Var.f(2, q1Var.f95183d.getString(R.string.ccw));
        }
        g4Var.f(0, q1Var.f95183d.getString(R.string.f47135ca3));
        g4Var.f(1, q1Var.f95183d.getString(R.string.ccl));
        g4Var.f(3, q1Var.f95183d.getString(R.string.f47136ca4));
        g4Var.f(4, q1Var.f95183d.getString(R.string.f46338t0));
    }
}
