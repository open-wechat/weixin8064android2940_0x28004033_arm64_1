package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.qk;
import com.tencent.mm.ui.uf;

/* loaded from: classes6.dex */
public final class s5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ w5 f181423d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f181424e;

    public s5(w5 w5Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f181423d = w5Var;
        this.f181424e = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        kotlin.jvm.internal.o.d(g4Var);
        w5 w5Var = this.f181423d;
        w5Var.getClass();
        boolean zS0 = oj.s0();
        MMActivity mMActivity = w5Var.f181484a;
        if (zS0 && (oj.y() || uf.d(mMActivity.getTaskId()))) {
            qk.b(mMActivity);
            if (oj.z(mMActivity.getTaskId())) {
                i5[] i5VarArr = i5.f181264e;
                g4Var.g(7, mMActivity.getString(R.string.b9c), R.raw.icons_outlined_merge);
            } else {
                i5[] i5VarArr2 = i5.f181264e;
                g4Var.g(7, mMActivity.getString(R.string.jjg), R.raw.icons_outlined_sperated);
            }
        }
        boolean zFa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).fa();
        o3 o3Var = w5Var.f181485b;
        if (zFa && o3Var.f181363l) {
            i5[] i5VarArr3 = i5.f181264e;
            g4Var.h(9, mMActivity.getString(R.string.o0b), R.raw.floating_window_regular, mMActivity.getResources().getColor(R.color.abw));
            w5Var.d("view_exp");
        }
        if (!((com.tencent.mm.plugin.multitask.i1) bv4.n0.c(com.tencent.mm.plugin.multitask.i1.class)).ga() && o3Var.f181363l) {
            i5[] i5VarArr4 = i5.f181264e;
            g4Var.h(8, mMActivity.getString(R.string.hoa), R.raw.icons_outlined_multitask, mMActivity.getResources().getColor(R.color.FG_0));
        }
        if (o3Var.f181363l) {
            i5[] i5VarArr5 = i5.f181264e;
            g4Var.h(10, mMActivity.getString(R.string.hoe), R.raw.icons_outlined_download, mMActivity.getResources().getColor(R.color.FG_0));
        }
        if (w5Var.f181488e != null) {
            i5[] i5VarArr6 = i5.f181264e;
            g4Var.g(13, mMActivity.getString(R.string.if4), R.raw.icons_outlined_chats);
        }
        di5.p pVar = w5Var.f181491h;
        if (pVar != null) {
            pVar.invoke(this.f181424e, g4Var);
        }
    }
}
