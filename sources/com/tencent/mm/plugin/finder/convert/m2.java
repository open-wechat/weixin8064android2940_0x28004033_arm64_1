package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;
import wq4.vr2;

/* loaded from: classes.dex */
public final class m2 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.agw;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.f5 item = (sf2.f5) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ohd);
        Context context = holder.f20431e;
        vr2 vr2Var = item.f355352d;
        if (textView != null) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String string = vr2Var.getString(0);
            if (string == null) {
                string = "";
            }
            String strConcat = "#".concat(string);
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strConcat));
        }
        if (item.f355354f) {
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.FG_0));
            }
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        } else {
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.FG_1));
            }
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.1f);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFavFilterConvert", "item hash:" + item.hashCode() + ", topic:" + vr2Var.getString(0) + ", selected:" + item.f355354f, null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.ohd);
        if (textView != null) {
            textView.setTextSize(1, is4.a.q(holder.f20431e) * 15.0f);
        }
    }
}
