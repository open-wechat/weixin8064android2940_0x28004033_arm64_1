package com.tencent.mm.plugin.game.ui.message;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f133120d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.e1 f133121e;

    /* renamed from: f */
    public final /* synthetic */ ImageView f133122f;

    /* renamed from: g */
    public final /* synthetic */ o0 f133123g;

    public i0(o0 o0Var, TextView textView, com.tencent.mm.plugin.game.model.e1 e1Var, ImageView imageView) {
        this.f133123g = o0Var;
        this.f133120d = textView;
        this.f133121e = e1Var;
        this.f133122f = imageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textView = this.f133120d;
        boolean zEquals = textView.getText().equals(a3.j(R.string.fml));
        ImageView imageView = this.f133122f;
        o0 o0Var = this.f133123g;
        com.tencent.mm.plugin.game.model.e1 e1Var = this.f133121e;
        if (zEquals) {
            e1Var.field_isGreet = true;
            textView.setText(a3.j(R.string.fmm));
            textView.setTextColor(o0Var.D.Y1.getResources().getColor(R.color.rx));
            imageView.setImageResource(R.raw.game_comment_liked);
            InteractiveMsgMRecycleView.n1(o0Var.D, e1Var.D2.f132129w, 2, "", 1, 0);
            InteractiveMsgMRecycleView.j1(o0Var.D, e1Var.D2.f132129w, true, e1Var.field_relationType);
        } else {
            e1Var.field_isGreet = false;
            textView.setText(a3.j(R.string.fml));
            textView.setTextColor(o0Var.D.Y1.getResources().getColor(R.color.FG_0));
            if (oj.C()) {
                imageView.setImageResource(R.raw.game_comment_like_dark);
            } else {
                imageView.setImageResource(R.raw.game_comment_like);
            }
            InteractiveMsgMRecycleView.n1(o0Var.D, e1Var.D2.f132129w, 2, "", 2, 0);
            InteractiveMsgMRecycleView.j1(o0Var.D, e1Var.D2.f132129w, false, e1Var.field_relationType);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
