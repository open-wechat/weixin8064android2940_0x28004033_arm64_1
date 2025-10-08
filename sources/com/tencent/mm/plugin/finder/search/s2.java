package com.tencent.mm.plugin.finder.search;

import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class s2 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ u2 f118404d;

    /* renamed from: e */
    public final /* synthetic */ wl2 f118405e;

    public s2(u2 u2Var, wl2 wl2Var) {
        this.f118404d = u2Var;
        this.f118405e = wl2Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        u2 u2Var = this.f118404d;
        u2Var.f118463m.getViewTreeObserver().removeOnPreDrawListener(this);
        Object parent = u2Var.f118463m.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        int width = ((View) parent).getWidth();
        int width2 = u2Var.f118470t.getVisibility() == 0 ? u2Var.f118470t.getWidth() + ((int) u2Var.f118470t.getResources().getDimension(R.dimen.bl)) + 0 : 0;
        if (u2Var.f118469s.getVisibility() == 0) {
            width2 += u2Var.f118469s.getWidth() + ((int) u2Var.f118469s.getResources().getDimension(R.dimen.bl));
        }
        TextPaint paint = u2Var.f118463m.getPaint();
        FinderContact finderContact = (FinderContact) this.f118405e.getCustom(0);
        float fMeasureText = paint.measureText(finderContact != null ? b32.d.h(finderContact, null, false, 3, null).G0() : "");
        if (width2 + fMeasureText > width) {
            TextView textView = u2Var.f118463m;
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = (width - width2) - 1;
            textView.setLayoutParams(layoutParams);
            com.tencent.mm.sdk.platformtools.m2.j(u2Var.f118460g, "adjustTitleTvSize titleW:" + u2Var.f118463m.getLayoutParams().width + ", containerW:" + width + ",iconW:" + width2, null);
        } else {
            TextView textView2 = u2Var.f118463m;
            ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
            layoutParams2.width = (int) fMeasureText;
            textView2.setLayoutParams(layoutParams2);
            com.tencent.mm.sdk.platformtools.m2.j(u2Var.f118460g, "adjustTitleTvSize titleW:" + u2Var.f118463m.getLayoutParams().width + ", titleMaxWidth:" + fMeasureText, null);
        }
        return true;
    }
}
