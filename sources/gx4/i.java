package gx4;

import android.graphics.Rect;
import android.view.View;
import android.view.WindowInsets;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.HomeUI;

/* loaded from: classes9.dex */
public class i implements View.OnApplyWindowInsetsListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f256960d;

    public i(j jVar) {
        this.f256960d = jVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        if (windowInsets == null) {
            return null;
        }
        m2.j("ChattingCompat", "OnApplyWindowInsetsListener %s", windowInsets);
        windowInsets.consumeSystemWindowInsets();
        j jVar = this.f256960d;
        l lVar = jVar.f256964g;
        windowInsets.getSystemWindowInsetTop();
        Rect rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        lVar.getClass();
        HomeUI.FitSystemWindowLayoutView fitSystemWindowLayoutView = jVar.f256962e;
        fitSystemWindowLayoutView.setActionBarContainer(jVar.f256963f);
        fitSystemWindowLayoutView.fitSystemWindows(rect);
        return windowInsets;
    }
}
