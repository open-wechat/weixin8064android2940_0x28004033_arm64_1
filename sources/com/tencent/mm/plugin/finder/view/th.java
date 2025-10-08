package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class th extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xh f125087d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th(xh xhVar) {
        super(0);
        this.f125087d = xhVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        xh xhVar = this.f125087d;
        int i16 = xhVar.f125318a.getResources().getDisplayMetrics().heightPixels;
        Context context = xhVar.f125318a;
        int i17 = context.getResources().getDisplayMetrics().widthPixels;
        int i18 = (int) (i16 * 0.8d);
        w2 w2Var = new w2(context);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorMoreActionBottomSheet", "peekHeight:" + i18, null);
        if (i18 <= 0) {
            i18 = -2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i17, -2);
        View view = xhVar.f125324g;
        w2Var.g(view, layoutParams);
        if (i18 > 0) {
            FinderMaxSizeLinearLayout finderMaxSizeLinearLayout = view instanceof FinderMaxSizeLinearLayout ? (FinderMaxSizeLinearLayout) view : null;
            if (finderMaxSizeLinearLayout != null) {
                finderMaxSizeLinearLayout.setMaxHeight(i18);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorMoreActionBottomSheet", "setMaxHeight", null);
        }
        w2Var.f125222o = true;
        w2Var.c(true);
        w2Var.a();
        return w2Var;
    }
}
