package g01;

import android.view.View;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class s implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MySafeDeviceListUI f234549d;

    public s(MySafeDeviceListUI mySafeDeviceListUI) {
        this.f234549d = mySafeDeviceListUI;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int i36 = MySafeDeviceListUI.f68965v;
        MySafeDeviceListUI mySafeDeviceListUI = this.f234549d;
        q3 q3Var = mySafeDeviceListUI.f68978t;
        Runnable runnable = mySafeDeviceListUI.f68979u;
        q3Var.removeCallbacks(runnable);
        q3Var.post(runnable);
    }
}
