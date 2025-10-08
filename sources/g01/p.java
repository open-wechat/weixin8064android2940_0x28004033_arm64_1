package g01;

import android.os.Message;
import com.tencent.mm.plugin.account.security.ui.MySafeDeviceListUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class p extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MySafeDeviceListUI f234547a;

    public p(MySafeDeviceListUI mySafeDeviceListUI) {
        this.f234547a = mySafeDeviceListUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        ((com.tencent.mm.ui.base.preference.h0) this.f234547a.f68966e).notifyDataSetChanged();
    }
}
