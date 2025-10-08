package wr2;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import as2.l1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import java.util.List;
import kotlin.jvm.internal.o;
import x90.x;

/* loaded from: classes7.dex */
public final class d extends b {
    @Override // wr2.b
    public int n() {
        return R.layout.bb_;
    }

    @Override // wr2.b
    public void o(s0 holder, yr2.c cVar, int i16, int i17, boolean z16, List list) {
        yr2.h item = (yr2.h) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        boolean z17 = l1.I.a().f8934g;
        Context context = holder.f20431e;
        if (z17) {
            TextView textView = (TextView) holder.n(R.id.odf);
            if (textView != null) {
                textView.setTextColor(context.getResources().getColor(R.color.f35981rb));
            }
            TextView textView2 = (TextView) holder.n(R.id.gcj);
            if (textView2 != null) {
                textView2.setTextColor(context.getResources().getColor(R.color.r_));
            }
        } else {
            TextView textView3 = (TextView) holder.n(R.id.odf);
            if (textView3 != null) {
                textView3.setTextColor(context.getResources().getColor(R.color.f35979r9));
            }
            TextView textView4 = (TextView) holder.n(R.id.gcj);
            if (textView4 != null) {
                textView4.setTextColor(context.getResources().getColor(R.color.f35978r8));
            }
        }
        ((TextView) holder.itemView.findViewById(R.id.odf)).setText(item.f438956h);
        TextView textView5 = (TextView) holder.itemView.findViewById(R.id.gcj);
        String str = item.f438957i;
        if (str == null || str.length() == 0) {
            textView5.setVisibility(8);
            return;
        }
        textView5.setVisibility(0);
        x xVar = (x) n0.c(x.class);
        Context context2 = textView5.getContext();
        float textSize = textView5.getTextSize();
        ((w90.e) xVar).getClass();
        textView5.setText(a0.j(context2, str, textSize));
    }

    @Override // wr2.b
    public void p(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
