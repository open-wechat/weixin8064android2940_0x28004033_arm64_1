package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;
import wq4.vr2;

/* loaded from: classes.dex */
public final class wv extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b_n;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.f5 item = (sf2.f5) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.ogs);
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
            if (item.f355355g) {
                if (textView != null) {
                    textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode));
                }
            } else if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.FG_0));
            }
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        } else {
            if (item.f355355g) {
                if (textView != null) {
                    textView.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_5_Night_Mode));
                }
            } else if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.FG_1));
            }
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.1f);
        }
        if (viewN != null) {
            CharSequence text = textView != null ? textView.getText() : null;
            viewN.setTag(R.id.e7l, text != null ? text : "");
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicFilterConvert", "item hash:" + item.hashCode() + ", topic:" + vr2Var.getString(0) + ", selected:" + item.f355354f, null);
    }
}
