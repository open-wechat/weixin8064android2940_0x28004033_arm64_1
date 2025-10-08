package xl;

import bv4.n0;
import com.tencent.mm.autogen.events.ShouldShowAppBrandEntranceInFindMoreEvent;
import l44.a0;

/* loaded from: classes9.dex */
public class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f424589a;

    public g(n nVar) {
        this.f424589a = nVar;
    }

    @Override // xl.b
    public Object getData() {
        ShouldShowAppBrandEntranceInFindMoreEvent shouldShowAppBrandEntranceInFindMoreEvent = new ShouldShowAppBrandEntranceInFindMoreEvent();
        shouldShowAppBrandEntranceInFindMoreEvent.f52121g.f213712a = true;
        shouldShowAppBrandEntranceInFindMoreEvent.e();
        return (!shouldShowAppBrandEntranceInFindMoreEvent.f52122h.f213787a || n.b(this.f424589a, 16777216L) || (((a0) n0.c(a0.class)).isTeenMode() && ((a0) n0.c(a0.class)).Ob() == 2)) ? Boolean.FALSE : Boolean.TRUE;
    }
}
