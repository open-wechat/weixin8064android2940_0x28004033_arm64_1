package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.ViewGroup;
import android.widget.ScrollView;
import wq4.ku1;

/* loaded from: classes3.dex */
public final class kb0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb0 f107158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ku1 f107159e;

    public kb0(pb0 pb0Var, ku1 ku1Var) {
        this.f107158d = pb0Var;
        this.f107159e = ku1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pb0 pb0Var = this.f107158d;
        int width = pb0Var.u1().getWidth();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        ViewGroup viewGroup = pb0Var.f3734d;
        Context context = viewGroup.getContext();
        ku1 ku1Var = this.f107159e;
        String string = ku1Var.getString(2);
        ((w90.e) xVar).getClass();
        StaticLayout staticLayout = new StaticLayout(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string), pb0Var.u1().getPaint(), width, Layout.Alignment.ALIGN_NORMAL, pb0Var.u1().getLineSpacingMultiplier(), pb0Var.u1().getLineSpacingExtra(), true);
        int height = viewGroup.getHeight();
        oh5.g gVar = pb0Var.f107816s;
        int height2 = height - ((ScrollView) ((oh5.n) gVar).getValue()).getHeight();
        int iB = is4.a.b(viewGroup.getContext(), 155) - height2;
        if (staticLayout.getHeight() > iB) {
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            Context context2 = viewGroup.getContext();
            String string2 = ku1Var.getString(2);
            ((w90.e) xVar2).getClass();
            int height3 = (int) ((new StaticLayout(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, string2), pb0Var.u1().getPaint(), width, Layout.Alignment.ALIGN_NORMAL, pb0Var.u1().getLineSpacingMultiplier(), pb0Var.u1().getLineSpacingExtra(), true).getHeight() / staticLayout.getLineCount()) * 2 * 1.2f);
            viewGroup.getLayoutParams().height = height3 > iB ? height3 + height2 : iB + height2;
            ((ScrollView) ((oh5.n) gVar).getValue()).getHeight();
        }
        pb0Var.u1().post(new jb0(pb0Var));
    }
}
