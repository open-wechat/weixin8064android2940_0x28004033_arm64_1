package com.tencent.mm.plugin.appbrand.widget.input;

import android.app.Activity;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import com.tencent.mm.ui.ck;
import com.tencent.mm.ui.nk;

/* loaded from: classes12.dex */
public final class v5 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final t5 f86442d;

    /* renamed from: e, reason: collision with root package name */
    public de5.c f86443e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f86444f;

    public v5(t5 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f86442d = callback;
    }

    public final void a() {
        de5.c cVar = this.f86443e;
        if (cVar != null) {
            kotlin.jvm.internal.o.d(cVar);
            if (!cVar.isCancelled()) {
                de5.c cVar2 = this.f86443e;
                kotlin.jvm.internal.o.d(cVar2);
                cVar2.cancel(false);
            }
        }
        this.f86443e = null;
        this.f86442d.a(false);
        this.f86444f = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.content.Context] */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int systemWindowInsetBottom;
        int iC;
        int i16;
        View contentView = this.f86442d.getContentView();
        if (contentView == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OnEditableClientGlobalLayoutListener", "onGlobalLayout, content view is null", null);
            return;
        }
        Activity activity = this.f86442d.getActivity();
        ?? context = activity;
        if (activity == null) {
            context = mt4.a.a(contentView.getContext());
        }
        WindowInsets windowInsetsB = context != 0 ? ck.b(context) : contentView.getRootWindowInsets();
        if (windowInsetsB == null) {
            Rect rect = new Rect();
            contentView.getWindowVisibleDisplayFrame(rect);
            systemWindowInsetBottom = rect.height();
        } else {
            systemWindowInsetBottom = windowInsetsB.getSystemWindowInsetBottom();
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 < 30 || windowInsetsB == null) {
            if (context == 0) {
                context = contentView.getContext();
            }
            iC = nk.c(context);
        } else {
            iC = windowInsetsB.getInsets(WindowInsets.Type.navigationBars()).bottom;
        }
        if (i17 < 30 || windowInsetsB == null) {
            i16 = systemWindowInsetBottom - iC;
        } else {
            Insets insets = windowInsetsB.getInsets(WindowInsets.Type.ime());
            kotlin.jvm.internal.o.f(insets, "getInsets(...)");
            i16 = insets.bottom - iC;
        }
        if (i16 <= 0) {
            i16 = 0;
        }
        de5.c cVar = this.f86443e;
        if (cVar != null) {
            kotlin.jvm.internal.o.d(cVar);
            if (!cVar.isCancelled()) {
                de5.c cVar2 = this.f86443e;
                kotlin.jvm.internal.o.d(cVar2);
                cVar2.cancel(false);
            }
        }
        u5 u5Var = new u5(i16, this);
        if (this.f86442d.b() == 0) {
            if (i16 <= 0 && this.f86444f) {
                this.f86442d.a(false);
                this.f86444f = false;
            }
        } else if (i16 > 0 && !this.f86444f) {
            this.f86442d.a(true);
            this.f86444f = true;
        } else if (i16 <= 0 && this.f86444f) {
            this.f86442d.a(false);
            this.f86444f = false;
        }
        if (i16 > 0) {
            rd5.t0 t0Var = (rd5.t0) rd5.t0.f344539d;
            t0Var.getClass();
            this.f86443e = t0Var.z(u5Var, 160L, false);
        }
    }
}
