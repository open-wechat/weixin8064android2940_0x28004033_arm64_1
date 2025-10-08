package com.tencent.mm.plugin.finder.convert;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.List;
import wq4.l02;
import wq4.th1;

/* loaded from: classes.dex */
public final class sk extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.ap6;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        FinderContact finderContact;
        sf2.t2 item = (sf2.t2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.eue);
        l02 l02Var = item.f355605f;
        if (textView != null) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            th1 th1Var = (th1) l02Var.getCustom(0);
            String nickname = (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname();
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(holder.f20431e, nickname, textSize));
        }
        TextView textView2 = (TextView) holder.n(R.id.eud);
        if (textView2 == null) {
            return;
        }
        th1 th1Var2 = (th1) l02Var.getCustom(0);
        textView2.setText(String.valueOf(th1Var2 != null ? Integer.valueOf(th1Var2.getInteger(3)) : null));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
