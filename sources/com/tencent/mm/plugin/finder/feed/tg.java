package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class tg implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f103222d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f103223e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f103224f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ah f103225g;

    public tg(kotlin.jvm.internal.h0 h0Var, int i16, MMActivity mMActivity, ah ahVar) {
        this.f103222d = h0Var;
        this.f103223e = i16;
        this.f103224f = mMActivity;
        this.f103225g = ahVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        rg0.j1.d().s(6276, this);
        kotlin.jvm.internal.h0 h0Var = this.f103222d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var2 = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d;
        if ((r3Var2 != null && r3Var2.isShowing()) && (r3Var = (com.tencent.mm.ui.widget.dialog.r3) h0Var.f292782d) != null) {
            r3Var.dismiss();
        }
        ah ahVar = this.f103225g;
        MMActivity mMActivity = this.f103224f;
        if (i16 == 0 && i17 == 0) {
            String string = this.f103223e == 1 ? mMActivity.getContext().getString(R.string.eb9) : mMActivity.getContext().getString(R.string.eb7);
            kotlin.jvm.internal.o.d(string);
            tw4.u7.m(mMActivity.getContext(), string);
        } else {
            ahVar.getClass();
            ah.f100399c = 0;
            tw4.u7.m(mMActivity.getContext(), mMActivity.getContext().getString(R.string.dwg));
        }
        ahVar.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = ah.f100398b;
        if (i1Var != null) {
            i1Var.t();
        }
    }
}
