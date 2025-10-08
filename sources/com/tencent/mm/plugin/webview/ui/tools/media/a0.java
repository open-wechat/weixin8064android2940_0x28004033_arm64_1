package com.tencent.mm.plugin.webview.ui.tools.media;

import android.view.GestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tencent.mm.ui.tools.f3;
import com.tencent.mm.ui.tools.n3;
import com.tencent.mm.ui.tools.w2;

/* loaded from: classes3.dex */
public final class a0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MPVideoPlayFullScreenView f175682d;

    public a0(MPVideoPlayFullScreenView mPVideoPlayFullScreenView) {
        this.f175682d = mPVideoPlayFullScreenView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        MPVideoPlayFullScreenView mPVideoPlayFullScreenView = this.f175682d;
        String str = mPVideoPlayFullScreenView.f175648d;
        ViewGroup viewGroup = mPVideoPlayFullScreenView.f175652h;
        if (viewGroup != null && (viewTreeObserver2 = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnGlobalLayoutListener(this);
        }
        ViewGroup viewGroup2 = mPVideoPlayFullScreenView.f175652h;
        Integer numValueOf = viewGroup2 != null ? Integer.valueOf(viewGroup2.getHeight()) : null;
        kotlin.jvm.internal.o.d(numValueOf);
        if (numValueOf.intValue() <= 0) {
            ViewGroup viewGroup3 = mPVideoPlayFullScreenView.f175652h;
            if (viewGroup3 == null || (viewTreeObserver = viewGroup3.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnGlobalLayoutListener(new a0(mPVideoPlayFullScreenView));
            return;
        }
        n3 n3Var = mPVideoPlayFullScreenView.C;
        View view = mPVideoPlayFullScreenView.f175655n;
        if (n3Var != null) {
            kotlin.jvm.internal.o.d(view);
            View view2 = mPVideoPlayFullScreenView.f175649e;
            ViewGroup viewGroup4 = mPVideoPlayFullScreenView.f175652h;
            kotlin.jvm.internal.o.d(viewGroup4);
            view.setOnTouchListener(new w2(n3Var, new GestureDetector(n3Var.f197272a, new f3(n3Var)), view, view2, viewGroup4, null));
        }
        n3 n3Var2 = mPVideoPlayFullScreenView.C;
        if (n3Var2 != null) {
            n3Var2.f197271J = new u(mPVideoPlayFullScreenView);
        }
        if (n3Var2 != null) {
            n3Var2.G = new v(mPVideoPlayFullScreenView);
        }
        if (n3Var2 != null) {
            n3Var2.H = new w(mPVideoPlayFullScreenView);
        }
        if (n3Var2 != null) {
            n3Var2.I = new x(mPVideoPlayFullScreenView);
        }
        if (view != null) {
            view.setOnClickListener(y.f175771d);
        }
        n3 n3Var3 = mPVideoPlayFullScreenView.C;
        if (n3Var3 != null) {
            ViewGroup viewGroup5 = mPVideoPlayFullScreenView.f175652h;
            kotlin.jvm.internal.o.d(viewGroup5);
            n3Var3.c(viewGroup5, null, new z(mPVideoPlayFullScreenView));
        }
    }
}
