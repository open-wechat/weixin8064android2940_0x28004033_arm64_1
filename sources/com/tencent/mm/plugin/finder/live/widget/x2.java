package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView;

/* loaded from: classes3.dex */
public final class x2 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ View f113588d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f113589e;

    /* renamed from: f */
    public final /* synthetic */ z2 f113590f;

    /* renamed from: g */
    public final /* synthetic */ String f113591g;

    public x2(View view, kotlin.jvm.internal.h0 h0Var, z2 z2Var, String str) {
        this.f113588d = view;
        this.f113589e = h0Var;
        this.f113590f = z2Var;
        this.f113591g = str;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Exception {
        View view = this.f113588d;
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        Object element = this.f113589e.f292782d;
        kotlin.jvm.internal.o.f(element, "element");
        FinderLiveFoldTextView finderLiveFoldTextView = (FinderLiveFoldTextView) element;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = this.f113590f.f113749a.getContext();
        ((w90.e) xVar).getClass();
        String string = com.tencent.mm.pluginsdk.ui.span.a0.n(context, this.f113591g, 0.0f).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        int width = view.getWidth();
        String str = FinderLiveFoldTextView.f109530q1;
        finderLiveFoldTextView.o(string, 5, width, true, null, false, false);
    }
}
