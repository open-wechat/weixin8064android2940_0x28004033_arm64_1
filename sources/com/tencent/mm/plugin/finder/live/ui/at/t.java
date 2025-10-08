package com.tencent.mm.plugin.finder.live.ui.at;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import java.util.List;
import nt0.x1;
import o10.d0;
import p53.u0;
import rt.z;
import x90.x;

/* loaded from: classes.dex */
public final class t extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f109369e;

    public t(Boolean bool) {
        this.f109369e = bool;
    }

    @Override // c75.r
    public int e() {
        return is4.a.D(a3.f181960a) ? R.layout.ck7 : R.layout.ck6;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        com.tencent.mm.plugin.finder.ui.at.s item = (com.tencent.mm.plugin.finder.ui.at.s) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.itemView.getContext();
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.a_4);
        CheckBox checkBox = (CheckBox) holder.itemView.findViewById(R.id.mie);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.odf);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.cut);
        View viewFindViewById = holder.itemView.findViewById(R.id.d1g);
        if (kotlin.jvm.internal.o.b(this.f109369e, Boolean.TRUE)) {
            textView.setTextColor(Color.parseColor("#CCFFFFFF"));
            textView2.setTextColor(Color.parseColor("#80FFFFFF"));
            viewFindViewById.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.f38336vy));
        }
        d3 d3Var = item.f121234e;
        String strH1 = d3Var.h1();
        kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
        if (strH1.length() > 0) {
            ((w) ((z) n0.c(z.class))).ma(imageView, d3Var.h1(), 0.1f);
        } else {
            imageView.setImageResource(R.drawable.bhm);
        }
        checkBox.setVisibility(8);
        fs2.w wVar = item.f121236g;
        u0 u0Var = (u0) n0.c(u0.class);
        String strH12 = d3Var.h1();
        ((o53.a) u0Var).getClass();
        CharSequence charSequenceIa = ((w90.e) ((x) n0.c(x.class))).Ia(context, x1.d(strH12, ""), is4.a.h(context, R.dimen.f36708ia));
        CharSequence charSequence = null;
        if (wVar != null) {
            int i18 = wVar.f233143c;
            if (i18 == 1) {
                fs2.i iVar = new fs2.i();
                iVar.f233066a = charSequenceIa;
                iVar.f233067b = item.f121237h;
                iVar.f233068c = false;
                iVar.f233069d = false;
                iVar.f233073h = textView2.getPaint();
                charSequenceIa = es2.q.d(iVar).f233078a;
            } else if (i18 == 15) {
                x xVar = (x) n0.c(x.class);
                String str = wVar.f233148h;
                float textSize = textView2.getPaint().getTextSize();
                ((w90.e) xVar).getClass();
                SpannableString spannableStringJ = a0.j(context, str, textSize);
                kotlin.jvm.internal.o.f(spannableStringJ, "spanForSmiley(...)");
                fs2.i iVar2 = new fs2.i();
                iVar2.f233066a = spannableStringJ;
                iVar2.f233067b = item.f121237h;
                iVar2.f233068c = false;
                iVar2.f233069d = false;
                iVar2.f233073h = textView2.getPaint();
                charSequence = es2.q.d(iVar2).f233078a;
            }
        }
        ((d0) ((q10.t) n0.c(q10.t.class))).getClass();
        e3.a(charSequenceIa, textView);
        ((d0) ((q10.t) n0.c(q10.t.class))).getClass();
        e3.a(charSequence, textView2);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
