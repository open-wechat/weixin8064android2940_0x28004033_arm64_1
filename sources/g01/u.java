package g01;

import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;

/* loaded from: classes10.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MySafeDeviceListUI f234551d;

    public u(MySafeDeviceListUI mySafeDeviceListUI) {
        this.f234551d = mySafeDeviceListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = MySafeDeviceListUI.f68965v;
        this.f234551d.N6();
    }
}
