package g01;

import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MySafeDeviceListUI f234550d;

    public t(MySafeDeviceListUI mySafeDeviceListUI) {
        this.f234550d = mySafeDeviceListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MySafeDeviceListUI mySafeDeviceListUI = this.f234550d;
        View viewFindViewById = mySafeDeviceListUI.getListView().findViewById(R.id.m9_);
        if (viewFindViewById == null) {
            viewFindViewById = mySafeDeviceListUI.getListView().findViewById(R.id.mq8);
        }
        if (viewFindViewById != null) {
            Rect rect = new Rect();
            viewFindViewById.getHitRect(rect);
            if (mySafeDeviceListUI.f68975q == 0) {
                mySafeDeviceListUI.f68975q = mySafeDeviceListUI.f68974p;
            }
            int iMax = Math.max(mySafeDeviceListUI.f68974p, (mySafeDeviceListUI.getListView().getHeight() - rect.bottom) + mySafeDeviceListUI.f68975q);
            m2.j("MicroMsg.MySafeDeviceListUI", "marginTop:" + iMax + " minTopPadding:" + mySafeDeviceListUI.f68974p + " getListView().getHeight():" + mySafeDeviceListUI.getListView().getHeight() + " out.bottom:" + rect.bottom + " curTopPadding:" + mySafeDeviceListUI.f68975q, null);
            viewFindViewById.setPadding(0, iMax, 0, viewFindViewById.getPaddingBottom());
            if (mySafeDeviceListUI.f68975q != iMax) {
                mySafeDeviceListUI.f68975q = iMax;
                mySafeDeviceListUI.getListView().requestLayout();
            }
        }
    }
}
