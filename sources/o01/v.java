package o01;

import com.tencent.mm.autogen.events.RcptRecentAddrEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.event.IEvent;
import dl.mp;
import dl.np;
import java.util.LinkedList;
import nt0.n8;

/* loaded from: classes.dex */
public class v extends com.tencent.mm.sdk.event.n implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public RcptRecentAddrEvent f315847d;

    public v() {
        super(0);
    }

    public final void b(int i16, boolean z16) {
        np npVar = this.f315847d.f51992h;
        npVar.f213687a = i16;
        if (i16 == 0 && z16) {
            npVar.f213688b = true;
            m01.l.aa();
            q01.a aVar = m01.l.fa().f315816a;
            if (aVar.f332027d.size() > 0) {
                LinkedList linkedList = aVar.f332027d;
                q01.b bVar = (q01.b) linkedList.getFirst();
                np npVar2 = this.f315847d.f51992h;
                npVar2.f213689c = bVar.f332037p;
                npVar2.f213691e = bVar.f332035n;
                npVar2.f213690d = bVar.f332036o;
                npVar2.f213692f = bVar.f332033i;
                npVar2.f213693g = bVar.f332030f;
                npVar2.f213694h = bVar.f332031g;
                npVar2.f213695i = bVar.f332032h;
                npVar2.f213696j = bVar.f332038q;
                npVar2.f213697k = bVar.f332034m;
                npVar2.f213698l = linkedList;
            }
        } else {
            npVar.f213688b = false;
        }
        Runnable runnable = this.f315847d.f181874d;
        if (runnable != null) {
            runnable.run();
        }
        this.f315847d = null;
        n8.e().s(417, this);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RcptRecentAddrEvent rcptRecentAddrEvent = (RcptRecentAddrEvent) iEvent;
        if (rcptRecentAddrEvent instanceof RcptRecentAddrEvent) {
            this.f315847d = rcptRecentAddrEvent;
            n8.e().a(417, this);
            mp mpVar = this.f315847d.f51991g;
            n8.e().g(new o(0, mpVar.f213601b, mpVar.f213600a, 1));
        }
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof o) {
            if (i17 == 0) {
                b(i17, true);
            } else {
                b(i17, false);
            }
        }
    }
}
