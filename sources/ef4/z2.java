package ef4;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinRechargeView;
import com.tencent.mm.ui.oj;

/* loaded from: classes4.dex */
public final class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WeCoinRechargeView f221132d;

    public z2(WeCoinRechargeView weCoinRechargeView) {
        this.f221132d = weCoinRechargeView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int iL;
        ViewGroup.LayoutParams layoutParams;
        int i16 = WeCoinRechargeView.f169167x;
        WeCoinRechargeView weCoinRechargeView = this.f221132d;
        weCoinRechargeView.getClass();
        int iJ = oj.h(weCoinRechargeView).y;
        Object systemService = weCoinRechargeView.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        Point pointH = oj.h(weCoinRechargeView);
        Math.max(point.y, point.x);
        int iMax = Math.max(pointH.y, pointH.x);
        Rect rect = new Rect();
        weCoinRechargeView.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int iMax2 = (iMax - Math.max(rect.bottom - rect.top, rect.right - rect.left)) - oj.p(weCoinRechargeView);
        if (iMax2 > 0) {
            iJ -= oj.j(weCoinRechargeView);
        }
        androidx.appcompat.app.b supportActionBar = weCoinRechargeView.getSupportActionBar();
        if (supportActionBar != null) {
            iL = supportActionBar.l();
            if (iL <= 0) {
                iL = weCoinRechargeView.getResources().getDimensionPixelSize(R.dimen.ay);
            }
        } else {
            iL = 0;
        }
        int iP = ((iJ - iL) - oj.p(weCoinRechargeView)) - weCoinRechargeView.getResources().getDimensionPixelSize(R.dimen.cc);
        int iB = is4.a.b(weCoinRechargeView, 520);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeCoinRechargeView", "updateMainContentView, [contentViewHeight] " + iP + ", [maxSpaceSize] " + iB + ", [bottomHeight] " + iMax2, null);
        if (iP > iB) {
            iP = iB;
        }
        View viewFindViewById = weCoinRechargeView.findViewById(R.id.pk0);
        if (viewFindViewById == null || (layoutParams = viewFindViewById.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height = iP;
        viewFindViewById.setLayoutParams(layoutParams);
    }
}
