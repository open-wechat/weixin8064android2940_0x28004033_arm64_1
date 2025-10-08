package l12;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class b {
    public b(i iVar) {
    }

    public final FinderAccountSwitchDrawer a(Context context, Window window, a builder) {
        o.g(context, "context");
        o.g(window, "window");
        o.g(builder, "builder");
        m2.j("Finder.FinderAccountSwitchDrawer", "createDrawerToAttachWindow ", null);
        FinderAccountSwitchDrawer drawer = builder.k(context);
        d dVar = (d) builder;
        o.g(drawer, "drawer");
        Context context2 = drawer.getContext();
        o.f(context2, "getContext(...)");
        dVar.f295090d = context2;
        dVar.f295091e = drawer;
        drawer.setSquaresBackgroundResource(R.drawable.v6);
        drawer.setEnableClickBackgroundToCloseDrawer(true);
        drawer.h(dVar);
        int iG = nk.g(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        m2.j("Finder.FinderAccountSwitchDrawer", "[initView] bottomMargin= " + iG, null);
        View decorView = window.getDecorView();
        o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) decorView).addView(drawer, layoutParams);
        builder.g(context, drawer.getHeaderLayout());
        builder.h(context, drawer.getCenterLayout());
        FrameLayout loadingLayout = drawer.getLoadingLayout();
        o.g(loadingLayout, "loadingLayout");
        loadingLayout.setVisibility(8);
        builder.l(context, drawer.getFooterLayout());
        return drawer;
    }
}
