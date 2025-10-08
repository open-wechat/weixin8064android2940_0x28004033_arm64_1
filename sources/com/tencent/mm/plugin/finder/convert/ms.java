package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.List;
import wq4.gm6;
import wq4.vr2;
import wq4.w30;
import wq4.wt2;

/* loaded from: classes2.dex */
public final class ms extends c75.r {

    /* renamed from: e */
    public final oh5.g f98357e = oh5.h.a(ls.f98296d);

    @Override // c75.r
    public int e() {
        return R.layout.b7o;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        gm6 gm6Var;
        w30 w30Var;
        gm6 gm6Var2;
        w30 w30Var2;
        gm6 gm6Var3;
        w30 w30Var3;
        gm6 gm6Var4;
        w30 w30Var4;
        sf2.c5 item = (sf2.c5) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.odp);
        oh5.g gVar = this.f98357e;
        Context context = holder.f20431e;
        if (textView != null) {
            x90.x xVar = (x90.x) ((oh5.n) gVar).getValue();
            String strB = item.b();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strB));
        }
        TextView textView2 = (TextView) holder.n(R.id.odm);
        String str = null;
        vr2 vr2Var = item.f355295d;
        if (textView2 != null) {
            x90.x xVar2 = (x90.x) ((oh5.n) gVar).getValue();
            wt2 wt2Var = (wt2) vr2Var.getCustom(23);
            String str2 = (wt2Var == null || (gm6Var4 = (gm6) wt2Var.getCustom(1)) == null || (w30Var4 = gm6Var4.f400054g) == null) ? null : w30Var4.f413120n;
            if (str2 == null) {
                str2 = "";
            }
            ((w90.e) xVar2).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2));
        }
        ImageView imageView = (ImageView) holder.n(R.id.cl7);
        if (imageView != null) {
            float measuredWidth = (holder.l().getMeasuredWidth() - (3 * context.getResources().getDimension(R.dimen.dv))) / 2.0f;
            int[] iArr = new int[2];
            wt2 wt2Var2 = (wt2) vr2Var.getCustom(23);
            iArr[0] = (wt2Var2 == null || (gm6Var3 = (gm6) wt2Var2.getCustom(1)) == null || (w30Var3 = gm6Var3.f400054g) == null) ? 0 : w30Var3.f413123q;
            wt2 wt2Var3 = (wt2) vr2Var.getCustom(23);
            int i18 = (wt2Var3 == null || (gm6Var2 = (gm6) wt2Var3.getCustom(1)) == null || (w30Var2 = gm6Var2.f400054g) == null) ? 0 : w30Var2.f413122p;
            iArr[1] = i18;
            float f16 = i18 > iArr[0] ? 1.0f : 1.3333334f;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = fi5.d.b(measuredWidth);
            }
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = fi5.d.b(f16 * measuredWidth);
            }
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarE = p1Var.e();
            wt2 wt2Var4 = (wt2) vr2Var.getCustom(23);
            if (wt2Var4 != null && (gm6Var = (gm6) wt2Var4.getCustom(1)) != null && (w30Var = gm6Var.f400054g) != null) {
                str = w30Var.f413121o;
            }
            dVarE.c(new oe2.z3(str != null ? str : "", f40.f119622f), imageView, p1Var.h(oe2.o1.f319025d));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        holder.itemView.setOnClickListener(new ks(holder, this, recyclerView));
    }
}
