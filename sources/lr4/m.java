package lr4;

import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.autogen.events.FragmentLifecycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.de;

/* loaded from: classes9.dex */
public final class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FragmentLifecycleEvent event = (FragmentLifecycleEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        de deVar = event.f51696g;
        if (deVar == null) {
            return false;
        }
        if (deVar.f212599b) {
            jr4.g gVar = (jr4.g) n0.c(jr4.g.class);
            Fragment fragment = deVar.f212598a;
            kotlin.jvm.internal.o.f(fragment, "fragment");
            ((ir4.g) gVar).getClass();
            if (!ir4.e.f272221a.n()) {
                return false;
            }
            ir4.n.f272236a.A(fragment);
            return false;
        }
        jr4.g gVar2 = (jr4.g) n0.c(jr4.g.class);
        Fragment fragment2 = deVar.f212598a;
        kotlin.jvm.internal.o.f(fragment2, "fragment");
        ((ir4.g) gVar2).getClass();
        if (!ir4.e.f272221a.n()) {
            return false;
        }
        ir4.n.f272236a.z(fragment2);
        return false;
    }
}
