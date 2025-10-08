package bd4;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class d0 implements ViewManager {

    /* renamed from: d, reason: collision with root package name */
    public final WindowManager f14549d;

    public d0(WindowManager windowManager) {
        kotlin.jvm.internal.o.g(windowManager, "windowManager");
        this.f14549d = windowManager;
    }

    @Override // android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m2.j("VoipBaseFloatCardManager", "addView() called with: view = " + view + ", params = " + layoutParams, null);
        try {
            this.f14549d.addView(view, layoutParams);
        } catch (Exception e16) {
            m2.e("VoipBaseFloatCardManager", "addView: ", e16);
        }
    }

    @Override // android.view.ViewManager
    public void removeView(View view) {
        m2.j("VoipBaseFloatCardManager", "removeView() called with: view = " + view, null);
        try {
            this.f14549d.removeView(view);
        } catch (Exception e16) {
            m2.e("VoipBaseFloatCardManager", "updateViewLayout: ", e16);
        }
    }

    @Override // android.view.ViewManager
    public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
        m2.j("VoipBaseFloatCardManager", "updateViewLayout() called with: view = " + view + ", params = " + layoutParams, null);
        try {
            this.f14549d.updateViewLayout(view, layoutParams);
        } catch (Exception e16) {
            m2.e("VoipBaseFloatCardManager", "updateViewLayout: ", e16);
        }
    }
}
