package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.hl4;
import wq4.rv1;

/* loaded from: classes.dex */
public final class iq extends d0 {
    public TextView H;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f112110J;
    public TextView K;
    public View L;
    public TextView M;
    public View N;
    public View P;
    public TextView Q;
    public View R;
    public final oh5.g S;
    public rv1 T;
    public final String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq(Context context) {
        super(context, false, null, 0.5f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.S = oh5.h.a(new eq(context));
        this.U = "FinderLivePostNoticeInfoPanel";
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.R = rootView.findViewById(R.id.tke);
        TextView textView = (TextView) rootView.findViewById(R.id.f41277fe0);
        this.H = textView;
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        this.I = (TextView) rootView.findViewById(R.id.feo);
        this.f112110J = (TextView) rootView.findViewById(R.id.fdt);
        this.K = (TextView) rootView.findViewById(R.id.r6r);
        this.L = rootView.findViewById(R.id.r6m);
        TextView textView2 = (TextView) rootView.findViewById(R.id.r6k);
        this.M = textView2;
        if (textView2 != null) {
            com.tencent.mm.ui.sj.a(textView2);
        }
        P();
        M(this.f111497e.getDrawable(R.drawable.clh));
        this.N = rootView.findViewById(R.id.r6l);
        this.P = rootView.findViewById(R.id.tjs);
        this.Q = (TextView) rootView.findViewById(R.id.tjo);
    }

    public final void Q() {
        TextView textView = this.K;
        if (textView == null) {
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        rv1 rv1Var = this.T;
        if (rv1Var != null) {
            textView.setText(k4Var.i1(hl4.a(rv1Var.getInteger(18))));
        } else {
            kotlin.jvm.internal.o.o("noticeInfo");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.f45026do5;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public String y() {
        String string = this.f111497e.getString(R.string.m8x);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }
}
