package com.tencent.mm.plugin.game.ui.message;

import android.graphics.drawable.GradientDrawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes9.dex */
public class j0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f133126a;

    public j0(l0 l0Var) {
        this.f133126a = l0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        l0 l0Var = this.f133126a;
        l0Var.f133134f.f133155o.setBackgroundResource(R.drawable.aev);
        l0Var.f133132d.field_relationType = 2;
        l0Var.f133134f.f133155o.setText(a3.j(R.string.fmj));
        l0Var.f133134f.f133155o.setBackgroundResource(R.drawable.aew);
        o0 o0Var = l0Var.f133134f;
        o0Var.C = (GradientDrawable) o0Var.f133155o.getBackground();
        if (oj.C()) {
            o0 o0Var2 = l0Var.f133134f;
            o0Var2.C.setColor(o0Var2.D.getResources().getColor(R.color.f36014s8));
        }
        InteractiveMsgMRecycleView.n1(l0Var.f133134f.D, l0Var.f133132d.D2.f132129w, 3, "", 0, 2);
        InteractiveMsgMRecycleView interactiveMsgMRecycleView = l0Var.f133134f.D;
        com.tencent.mm.plugin.game.model.e1 e1Var = l0Var.f133132d;
        InteractiveMsgMRecycleView.j1(interactiveMsgMRecycleView, e1Var.D2.f132129w, e1Var.field_isGreet, 2);
    }
}
