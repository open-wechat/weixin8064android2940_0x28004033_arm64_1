package km3;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bu0.j1;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.MaskLayout;
import java.util.List;
import mx0.b0;
import nt0.b2;
import nt0.k0;
import nt0.x7;
import ox0.i2;
import rt.z;
import tw4.s8;
import vj.t6;
import x90.x;

/* loaded from: classes7.dex */
public final class o extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.cgt;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        p item = (p) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = holder.itemView.getContext();
        MaskLayout maskLayout = (MaskLayout) holder.itemView.findViewById(R.id.a5y);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.a5z);
        View contentView = maskLayout.getContentView();
        kotlin.jvm.internal.o.e(contentView, "null cannot be cast to non-null type android.widget.ImageView");
        d3 d3Var = item.f291510e;
        textView.setTextColor(is4.a.e(context, !b2.B(d3Var.h1()) ? R.color.f36248yk : R.color.f36249yl));
        z zVar = (z) n0.c(z.class);
        View contentView2 = maskLayout.getContentView();
        kotlin.jvm.internal.o.e(contentView2, "null cannot be cast to non-null type android.widget.ImageView");
        ((w) zVar).aa((ImageView) contentView2, d3Var.h1());
        if (d3Var.l1() == 0 || x7.b() == null) {
            maskLayout.setMaskDrawable(null);
        } else {
            String strB = ((o24.d) x7.b()).b(d3Var.l1(), false);
            if (strB != null) {
                ((k0) ((t6) n0.c(t6.class))).getClass();
                maskLayout.b(j1.b(strB, 1.5f), s8.SUBSCRIPT_DRAWABLE_DIRECTION_BOTTOM_RIGHT);
            } else {
                maskLayout.setMaskDrawable(null);
            }
        }
        String strF0 = x8.K0(d3Var.F0()) ? null : d3Var.F0();
        String strK2 = x8.K0(strF0) ? d3Var.k2() : strF0;
        if (d3.d4(d3Var.h1())) {
            ((i2) ((b0) n0.c(b0.class))).Ra(context, textView, strK2, d3Var.V0(), d3Var.O0(), (int) textView.getTextSize());
        } else {
            x xVar = (x) n0.c(x.class);
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(a0.j(context, strK2, textSize));
        }
        if (!item.f291513h) {
            TextView textView2 = (TextView) holder.itemView.findViewById(R.id.bde);
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.bde);
        if (textView3 != null) {
            textView3.setText(item.f291515m);
            textView3.setVisibility(0);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
