package rv;

import android.content.Context;
import bk1.d0;
import com.tencent.mm.autogen.events.BizPreSearchEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.x0;
import rg0.j1;

/* loaded from: classes9.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        BizPreSearchEvent bizPreSearchEvent = (BizPreSearchEvent) iEvent;
        if (bizPreSearchEvent != null) {
            x0 x0Var = bizPreSearchEvent.f51353g;
            if (x0Var.f214521e == 1) {
                Context context = x0Var.f214517a;
                String str = x0Var.f214519c;
                String str2 = x0Var.f214522f;
                int i16 = x0Var.f214518b;
                long j16 = x0Var.f214520d;
                if (context != null && !x8.K0(str)) {
                    j1.d().a(1071, new bk1.k(context, str, j16, 0, i16, str2, false, bizPreSearchEvent));
                    j1.d().g(new d0(str, j16, 0, i16, ""));
                    return true;
                }
                m2.e("MicroMsg.BrandService.BrandServiceLogic", "context(%s) or keyword(%s) is null or nil.", context, str);
            }
        }
        return false;
    }
}
