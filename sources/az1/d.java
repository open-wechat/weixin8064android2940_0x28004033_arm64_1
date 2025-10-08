package az1;

import android.database.MatrixCursor;
import com.tencent.mm.autogen.events.ExtGetWifiListEvent;
import com.tencent.mm.plugin.ext.openapi.provider.ExtControlProviderOpenApi;
import com.tencent.mm.sdk.platformtools.f8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class d extends f8 {
    public d(ExtControlProviderOpenApi extControlProviderOpenApi, long j16, MatrixCursor matrixCursor, boolean z16, String[] strArr) {
        super(j16, matrixCursor, z16);
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        try {
            ExtGetWifiListEvent extGetWifiListEvent = new ExtGetWifiListEvent();
            extGetWifiListEvent.f51546g.getClass();
            extGetWifiListEvent.f181874d = new c(this, extGetWifiListEvent);
            if (!extGetWifiListEvent.e()) {
                m2.j("MicroMsg.ExtControlProviderOpenApi", "getWifiList publish getWifiListEvent fail", null);
                c(xo4.a.a(8));
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.ExtControlProviderOpenApi", "exception in getWifiList syncTaskCur.", e16);
            c(xo4.a.a(12));
        }
        return null;
    }
}
