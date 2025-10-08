package m01;

import com.tencent.mm.autogen.events.RcptRecentAddrEvent;
import ph5.p0;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ RcptRecentAddrEvent f301621d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f301622e;

    public a(RcptRecentAddrEvent rcptRecentAddrEvent, di5.l lVar) {
        this.f301621d = rcptRecentAddrEvent;
        this.f301622e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RcptRecentAddrEvent rcptRecentAddrEvent = this.f301621d;
        int i16 = rcptRecentAddrEvent.f51992h.f213687a;
        boolean z16 = rcptRecentAddrEvent.f51992h.f213688b;
        if (rcptRecentAddrEvent.f51992h.f213687a < Integer.MAX_VALUE) {
            q01.a aVar = l.fa().f315816a;
            Object obj = aVar != null ? aVar.f332027d : null;
            if (obj == null) {
                obj = p0.f327427d;
            }
            this.f301622e.invoke(obj);
        }
    }
}
