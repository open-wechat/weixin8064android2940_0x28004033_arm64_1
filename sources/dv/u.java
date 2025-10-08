package dv;

import com.tencent.mm.autogen.events.AlbumSelectImageChangeEvent;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.event.IEvent;
import rg0.j1;

/* loaded from: classes4.dex */
public final class u extends com.tencent.mm.sdk.event.n {
    public u() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        AlbumSelectImageChangeEvent event = (AlbumSelectImageChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        dl.n nVar = event.f51320g;
        if (nVar.f213634b != 36) {
            return false;
        }
        p pVar = p.f216225a;
        String imagePath = nVar.f213633a;
        kotlin.jvm.internal.o.f(imagePath, "imagePath");
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope == null) {
            return true;
        }
        us4.i.d(lifecycleScope, null, new o(imagePath, null), 1, null);
        return true;
    }
}
