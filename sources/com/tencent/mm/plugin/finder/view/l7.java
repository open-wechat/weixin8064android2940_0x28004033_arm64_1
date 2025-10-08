package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class l7 implements vw4.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderContactSortView f124559a;

    public l7(FinderContactSortView finderContactSortView) {
        this.f124559a = finderContactSortView;
    }

    @Override // vw4.l
    public final View a(vw4.n nVar, View view, ViewGroup viewGroup, int i16, int i17, boolean z16, boolean z17) {
        k7 k7Var;
        FinderContactSortView finderContactSortView = this.f124559a;
        if (view == null) {
            view = View.inflate(finderContactSortView.getContext(), R.layout.afm, null);
            k7Var = new k7();
            k7Var.f124478a = (ImageView) view.findViewById(R.id.a_4);
            k7Var.f124479b = (TextView) view.findViewById(R.id.kbq);
            k7Var.f124480c = (TextView) view.findViewById(R.id.bdd);
            k7Var.f124481d = view.findViewById(R.id.hhc);
            view.setTag(k7Var);
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.FinderContactSortView.ViewHolder");
            k7Var = (k7) tag;
        }
        Object obj = nVar.f387048b;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.api.LocalFinderContact");
        b32.s1 s1Var = (b32.s1) obj;
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        oe2.w wVar = new oe2.w(s1Var.getAvatarUrl(), null, 2, null);
        ImageView imageView = k7Var.f124478a;
        kotlin.jvm.internal.o.d(imageView);
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        TextView textView = k7Var.f124479b;
        if (textView != null) {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = finderContactSortView.getContext();
            String strG0 = s1Var.G0();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0));
        }
        if (finderContactSortView.f186282p && z16) {
            TextView textView2 = k7Var.f124480c;
            if (textView2 != null) {
                textView2.setText(nVar.f387047a);
            }
            TextView textView3 = k7Var.f124480c;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
        } else {
            TextView textView4 = k7Var.f124480c;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        }
        if (finderContactSortView.getMode() == 0 && z17) {
            View view2 = k7Var.f124481d;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.f38115q6);
            }
        } else {
            View view3 = k7Var.f124481d;
            if (view3 != null) {
                view3.setBackgroundResource(R.drawable.bfj);
            }
        }
        return view;
    }
}
