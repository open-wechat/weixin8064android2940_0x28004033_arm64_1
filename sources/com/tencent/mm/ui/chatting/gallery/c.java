package com.tencent.mm.ui.chatting.gallery;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class c extends androidx.customview.widget.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityPullDownCloseLayout f188821a;

    public c(ActivityPullDownCloseLayout activityPullDownCloseLayout) {
        this.f188821a = activityPullDownCloseLayout;
    }

    @Override // androidx.customview.widget.k
    public int a(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int b(View child, int i16, int i17) {
        kotlin.jvm.internal.o.g(child, "child");
        if (i16 >= 0) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.customview.widget.k
    public int d(View child) {
        kotlin.jvm.internal.o.g(child, "child");
        return this.f188821a.getMDialogHeight();
    }

    @Override // androidx.customview.widget.k
    public void g(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        AtomicInteger atomicInteger = new AtomicInteger(0);
        ActivityPullDownCloseLayout activityPullDownCloseLayout = this.f188821a;
        tw4.f.c(activityPullDownCloseLayout.f188576g, new b(atomicInteger, activityPullDownCloseLayout));
    }

    @Override // androidx.customview.widget.k
    public void i(View changedView, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(changedView, "changedView");
        ActivityPullDownCloseLayout activityPullDownCloseLayout = this.f188821a;
        if (kotlin.jvm.internal.o.b(changedView, activityPullDownCloseLayout.f188575f)) {
            activityPullDownCloseLayout.f188583q = i17;
        }
        boolean z16 = changedView == activityPullDownCloseLayout.f188575f && i17 >= activityPullDownCloseLayout.getMDialogHeight();
        if (i17 > 0) {
            di5.l dragTranslationListener = activityPullDownCloseLayout.getDragTranslationListener();
            if (dragTranslationListener != null) {
                dragTranslationListener.invoke(changedView);
            }
        } else {
            di5.l dragFullScreenListener = activityPullDownCloseLayout.getDragFullScreenListener();
            if (dragFullScreenListener != null) {
                dragFullScreenListener.invoke(changedView);
            }
        }
        if (z16) {
            l();
        }
    }

    @Override // androidx.customview.widget.k
    public void j(View releasedChild, float f16, float f17) {
        kotlin.jvm.internal.o.g(releasedChild, "releasedChild");
        float top = releasedChild.getTop();
        ActivityPullDownCloseLayout activityPullDownCloseLayout = this.f188821a;
        if (top <= ((float) activityPullDownCloseLayout.getMDialogHeight()) * activityPullDownCloseLayout.f188578i) {
            androidx.customview.widget.l lVar = activityPullDownCloseLayout.f188577h;
            if (lVar != null) {
                lVar.s(0, 0);
            }
        } else {
            l();
        }
        activityPullDownCloseLayout.invalidate();
    }

    @Override // androidx.customview.widget.k
    public boolean k(View child, int i16) {
        kotlin.jvm.internal.o.g(child, "child");
        ViewGroup viewGroup = this.f188821a.f188574e;
        if (viewGroup == null) {
            return true;
        }
        viewGroup.setBackgroundColor(0);
        return true;
    }

    public final void l() {
        Activity activity;
        ActivityPullDownCloseLayout activityPullDownCloseLayout = this.f188821a;
        if (activityPullDownCloseLayout.f188581o) {
            return;
        }
        activityPullDownCloseLayout.f188581o = true;
        di5.a dragFinishInterceptor = activityPullDownCloseLayout.getDragFinishInterceptor();
        if ((dragFinishInterceptor != null && ((Boolean) dragFinishInterceptor.invoke()).booleanValue()) || (activity = activityPullDownCloseLayout.f188576g) == null) {
            return;
        }
        activity.finish();
    }
}
