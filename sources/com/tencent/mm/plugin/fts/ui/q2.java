package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import s65.n6;

/* loaded from: classes6.dex */
public final class q2 {
    public q2(kotlin.jvm.internal.i iVar) {
    }

    public final void a(View feedbackView, String query, String relatedWords) {
        kotlin.jvm.internal.o.g(feedbackView, "feedbackView");
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(relatedWords, "relatedWords");
        View viewInflate = View.inflate(feedbackView.getContext(), R.layout.f45443eb5, null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View rootView = feedbackView.getRootView();
        kotlin.jvm.internal.o.f(rootView, "getRootView(...)");
        n6.b(rootView, viewInflate);
        o55.r rVar = new o55.r(feedbackView.getContext(), feedbackView);
        rVar.E = true;
        rVar.R = false;
        rVar.f316732J = feedbackView.getContext().getString(R.string.o6f);
        rVar.f316749w = new o2(query, relatedWords, feedbackView);
        rVar.L = new p2(viewInflate);
        rVar.m();
    }
}
