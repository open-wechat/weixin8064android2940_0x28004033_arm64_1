package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.view.View;
import java.util.WeakHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b\u00a2\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0016R\u001b\u0010\n\u001a\u00020\u00058BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/hc;", "Ls35/h;", "Lcom/tencent/mm/plugin/appbrand/ui/tc;", "Landroid/view/View;", "getView", "", "w", "Loh5/g;", "get_instanceDescription", "()Ljava/lang/String;", "_instanceDescription", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "luggage-wxa-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class hc extends s35.h implements tc {

    /* renamed from: w, reason: from kotlin metadata */
    public final oh5.g _instanceDescription;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        C(true);
        this._instanceDescription = oh5.h.b(oh5.i.f319905f, new gc(this));
    }

    private final void H(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.Wxa.BaseFrameLayoutLoadingSplashImpl", str + " [with instance:" + get_instanceDescription() + ']', null);
    }

    private final String get_instanceDescription() {
        return (String) this._instanceDescription.getValue();
    }

    public abstract String G();

    public View getView() {
        return this;
    }

    @Override // s35.h, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        H("onAttachedToWindow");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        H("onDetachedFromWindow");
    }

    @Override // android.view.View
    public boolean post(Runnable runnable) {
        if (runnable == null) {
            return false;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(this)) {
            return super.post(runnable);
        }
        com.tencent.mm.sdk.platformtools.x3.h(runnable);
        return true;
    }

    @Override // android.view.View
    public boolean postDelayed(Runnable runnable, long j16) {
        if (runnable == null) {
            return false;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(this)) {
            return super.postDelayed(runnable, j16);
        }
        com.tencent.mm.sdk.platformtools.x3.i(runnable, j16);
        return true;
    }

    @Override // android.view.View
    public void postOnAnimation(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(this)) {
            super.postOnAnimation(runnable);
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        }
    }

    @Override // android.view.View
    public void postOnAnimationDelayed(Runnable runnable, long j16) {
        if (runnable == null) {
            return;
        }
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (g4.a1.b(this)) {
            super.postOnAnimationDelayed(runnable, j16);
        } else {
            com.tencent.mm.sdk.platformtools.x3.i(runnable, j16);
        }
    }

    public /* bridge */ /* synthetic */ void setAppServiceType(int i16) {
    }

    public /* bridge */ /* synthetic */ void setCanShowHideAnimation(boolean z16) {
    }

    public abstract /* synthetic */ void setProgress(int i16);
}
