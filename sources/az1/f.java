package az1;

import com.tencent.mm.autogen.events.ExtConnectWifiEvent;
import com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.c8;

/* loaded from: classes9.dex */
public class f extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f10458h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ExtControlProviderOpenApi extControlProviderOpenApi, long j16, Integer num, boolean z16, String[] strArr) {
        super(j16, num, z16);
        this.f10458h = strArr;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        String[] strArr = this.f10458h;
        try {
            ExtConnectWifiEvent extConnectWifiEvent = new ExtConnectWifiEvent();
            c8 c8Var = extConnectWifiEvent.f51540g;
            x8.O(strArr[0], 0);
            c8Var.getClass();
            String str = strArr[1];
            String str2 = strArr[2];
            x8.O(strArr[3], 0);
            extConnectWifiEvent.f181874d = new e(this, extConnectWifiEvent);
            if (!extConnectWifiEvent.e()) {
                m2.j("MicroMsg.ExtControlProviderOpenApi", "connectWifi publish getWifiListEvent fail", null);
                c(8);
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.ExtControlProviderOpenApi", "exception in connectWifi syncTaskInt.", e16);
            c(12);
        }
        return 0;
    }
}
