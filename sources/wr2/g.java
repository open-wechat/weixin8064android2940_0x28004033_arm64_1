package wr2;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import as2.l1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.pluginsdk.ui.span.a0;
import java.util.List;
import kotlin.jvm.internal.o;
import rt.z;
import wk5.i0;
import x90.x;
import yr2.p;

/* loaded from: classes7.dex */
public final class g extends b {
    @Override // wr2.b
    public int n() {
        return R.layout.bba;
    }

    @Override // wr2.b
    public void o(s0 holder, yr2.c cVar, int i16, int i17, boolean z16, List list) {
        p item = (p) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        boolean z17 = l1.I.a().f8934g;
        Context context = holder.f20431e;
        if (z17) {
            TextView textView = (TextView) holder.n(R.id.odf);
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.f35981rb));
            }
            TextView textView2 = (TextView) holder.n(R.id.po8);
            if (textView2 != null) {
                textView2.setTextColor(context.getResources().getColor(R.color.r_));
            }
        } else {
            TextView textView3 = (TextView) holder.n(R.id.odf);
            if (textView3 != null) {
                textView3.setTextColor(context.getResources().getColor(R.color.f35979r9));
            }
            TextView textView4 = (TextView) holder.n(R.id.po8);
            if (textView4 != null) {
                textView4.setTextColor(context.getResources().getColor(R.color.f35977r7));
            }
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.a_4);
        if (i0.m(item.f438946d, "@miniapp", false, 2, null)) {
            vu0.a.b().g(item.f438988o, imageView);
        } else {
            ((w) ((z) n0.c(z.class))).ma(imageView, item.f438984h, 0.12f);
        }
        TextView textView5 = (TextView) holder.itemView.findViewById(R.id.odf);
        x xVar = (x) n0.c(x.class);
        Context context2 = textView5.getContext();
        float textSize = textView5.getTextSize();
        ((w90.e) xVar).getClass();
        textView5.setText(a0.j(context2, item.f438985i, textSize));
        ((TextView) holder.itemView.findViewById(R.id.po8)).setText(item.f438986m);
        textView5.requestLayout();
    }

    @Override // wr2.b
    public void p(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
