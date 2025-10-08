package er0;

import bv4.n0;
import com.tencent.mm.autogen.events.FinderLocationRefreshEvent;
import dl.gc;
import kotlinx.coroutines.l;
import ru0.p;

/* loaded from: classes.dex */
public final class c implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ k f223250d;

    public c(k kVar) {
        this.f223250d = kVar;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
        p.d().k(this);
        if (!z16) {
            return false;
        }
        FinderLocationRefreshEvent finderLocationRefreshEvent = new FinderLocationRefreshEvent();
        gc gcVar = finderLocationRefreshEvent.f51647g;
        gcVar.getClass();
        gcVar.getClass();
        finderLocationRefreshEvent.e();
        k kVar = this.f223250d;
        l.d(kVar.f223269a, null, null, new b(kVar, f17, f16, null), 3, null);
        return true;
    }
}
