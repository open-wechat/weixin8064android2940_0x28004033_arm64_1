package com.tencent.mm.plugin.game.ui.message;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.r1;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class l0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.e1 f133132d;

    /* renamed from: e */
    public final /* synthetic */ r1 f133133e;

    /* renamed from: f */
    public final /* synthetic */ o0 f133134f;

    public l0(o0 o0Var, com.tencent.mm.plugin.game.model.e1 e1Var, r1 r1Var) {
        this.f133134f = o0Var;
        this.f133132d = e1Var;
        this.f133133e = r1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f133134f;
        ViewGroup.LayoutParams layoutParams = o0Var.f133155o.getLayoutParams();
        layoutParams.width = is4.a.b(o0Var.D.Y1, 66);
        o0Var.f133155o.setTextColor(o0Var.D.Y1.getResources().getColor(R.color.BW_100));
        com.tencent.mm.plugin.game.model.e1 e1Var = this.f133132d;
        int i16 = e1Var.field_relationType;
        if (i16 == 0) {
            o0Var.f133155o.setBackgroundResource(R.drawable.aev);
            o0Var.f133155o.setText(a3.j(R.string.fmk));
            o0Var.f133155o.setTextColor(o0Var.D.Y1.getResources().getColor(R.color.BW_0_Alpha_0_2));
            e1Var.field_relationType = 1;
            InteractiveMsgMRecycleView.n1(o0Var.D, e1Var.D2.f132129w, 3, "", 0, 1);
            InteractiveMsgMRecycleView.j1(o0Var.D, e1Var.D2.f132129w, e1Var.field_isGreet, 1);
        } else if (i16 != 2) {
            r1 r1Var = this.f133133e;
            if (i16 != 3) {
                r1Var.o();
                r1Var.l(new k0(this));
            } else {
                r1Var.o();
                r1Var.l(new j0(this));
            }
        } else {
            o0Var.f133155o.setBackgroundResource(R.drawable.aev);
            o0Var.f133155o.setText(a3.j(R.string.fme));
            o0Var.f133155o.setTextColor(o0Var.D.Y1.getResources().getColor(R.color.BW_0_Alpha_0_2));
            layoutParams.width = is4.a.b(o0Var.D.Y1, 80);
            e1Var.field_relationType = 3;
            InteractiveMsgMRecycleView.n1(o0Var.D, e1Var.D2.f132129w, 3, "", 0, 1);
            InteractiveMsgMRecycleView.j1(o0Var.D, e1Var.D2.f132129w, e1Var.field_isGreet, 3);
        }
        o0Var.f133155o.setLayoutParams(layoutParams);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
