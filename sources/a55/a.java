package a55;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import com.tencent.mm.ui.kk;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements ViewManager {

    /* renamed from: d, reason: collision with root package name */
    public final WindowManager f1300d;

    public a(WindowManager windowManager) {
        o.g(windowManager, "windowManager");
        this.f1300d = windowManager;
    }

    @Override // android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        kk.c("PushBanner", "addView() called with: view = " + view + ", params = " + layoutParams, new Object[0]);
        try {
            this.f1300d.addView(view, layoutParams);
        } catch (Exception e16) {
            kk.b("PushBanner", "addView: ", e16);
        }
    }

    @Override // android.view.ViewManager
    public void removeView(View view) {
        kk.c("PushBanner", "removeView() called with: view = " + view, new Object[0]);
        try {
            this.f1300d.removeView(view);
        } catch (Exception e16) {
            kk.b("PushBanner", "updateViewLayout: ", e16);
        }
    }

    @Override // android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        try {
            this.f1300d.updateViewLayout(view, layoutParams);
        } catch (Exception e16) {
            kk.b("PushBanner", "updateViewLayout: ", e16);
        }
    }
}
