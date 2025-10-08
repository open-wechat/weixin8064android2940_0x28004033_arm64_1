package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class g7 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f142332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f142333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f142334f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xa3.u f142335g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f142336h;

    public g7(q7 q7Var, boolean z16, boolean z17, xa3.u uVar, boolean z18) {
        this.f142332d = q7Var;
        this.f142333e = z16;
        this.f142334f = z17;
        this.f142335g = uVar;
        this.f142336h = z18;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        q7 q7Var = this.f142332d;
        boolean z16 = true;
        g4Var.j(201, q7Var.getContext().getString(R.string.h4c), R.raw.icons_outlined_mv_making_share, q7Var.getContext().getResources().getColor(R.color.f35552f5), !this.f142333e);
        if (!this.f142334f) {
            g4Var.j(202, q7Var.getContext().getString(R.string.h5d), R.raw.icons_outlined_delete, q7Var.getContext().getResources().getColor(R.color.f35552f5), !this.f142336h);
        } else if (xa3.u.A.e(this.f142335g)) {
            g4Var.j(203, q7Var.getContext().getString(R.string.f48412h40), R.raw.icons_outlined_report_problem, q7Var.getContext().getResources().getColor(R.color.f35552f5), false);
        }
        g4Var.j(204, q7Var.getContext().getString(R.string.h3i), R.raw.finder_icons_screen_clear, q7Var.getContext().getResources().getColor(R.color.f35552f5), false);
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if (!(i16 == 788529167 || i16 == 788529166) && !vs4.c.a()) {
            z16 = false;
        }
        if (z16) {
            g4Var.j(205, "\u8c03\u8bd5", R.raw.icons_outlined_report_problem, q7Var.getContext().getResources().getColor(R.color.f35552f5), false);
        }
    }
}
