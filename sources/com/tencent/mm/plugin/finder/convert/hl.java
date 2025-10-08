package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.List;
import wq4.iw0;

/* loaded from: classes2.dex */
public final class hl extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.axw;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.e2 item = (sf2.e2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePurchaseListConvert", "bind view ", null);
        View viewN = holder.n(R.id.d5j);
        iw0 iw0Var = item.f355327d;
        String string = iw0Var.getString(9);
        if (string == null) {
            string = "";
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (viewN != null) {
            p1Var.f().c(new oe2.z3(string, f40.f119622f), (MMRoundCornerImageView) viewN, p1Var.h(oe2.o1.f319025d));
        }
        fj0.d dVarA = p1Var.a();
        String string2 = iw0Var.getString(2);
        if (string2 == null) {
            string2 = "";
        }
        oe2.w wVar = new oe2.w(string2, null, 2, null);
        View viewN2 = holder.n(R.id.d5l);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN2, p1Var.h(oe2.o1.f319029h));
        TextView textView = (TextView) holder.n(R.id.d5o);
        String string3 = iw0Var.getString(0);
        if (string3 == null) {
            string3 = "";
        }
        textView.setText(string3);
        View viewN3 = holder.n(R.id.d5n);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        TextView textView2 = (TextView) viewN3;
        String string4 = iw0Var.getString(6);
        if (string4 == null) {
            string4 = "";
        }
        textView2.setText(string4);
        String string5 = iw0Var.getString(7);
        if (string5 == null) {
            string5 = "";
        }
        if (string5.length() == 0) {
            ((TextView) holder.n(R.id.d5k)).setVisibility(8);
            ((TextView) holder.n(R.id.d5k)).setText("");
        } else {
            ((TextView) holder.n(R.id.d5k)).setVisibility(0);
            ((TextView) holder.n(R.id.d5k)).setText(string5);
        }
        String string6 = iw0Var.getString(8);
        ((TextView) holder.n(R.id.d5m)).setText(string6 != null ? string6 : "");
        View viewN4 = holder.n(R.id.d5o);
        kotlin.jvm.internal.o.f(viewN4, "getView(...)");
        TextView textView3 = (TextView) viewN4;
        View viewN5 = holder.n(R.id.d5n);
        kotlin.jvm.internal.o.f(viewN5, "getView(...)");
        textView3.getViewTreeObserver().addOnPreDrawListener(new gl(textView3, this, (TextView) viewN5));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.ui.oj.o0(((TextView) holder.n(R.id.d5o)).getPaint(), 0.8f);
    }
}
