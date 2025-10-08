package mi1;

import android.app.Activity;
import com.tencent.mm.autogen.events.OnActivityDestroyEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.gm;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public final class c1 extends com.tencent.mm.sdk.event.n {
    public c1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnActivityDestroyEvent event = (OnActivityDestroyEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        gm gmVar = event.f51907g;
        if (gmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = gmVar.f212941a;
        kotlin.jvm.internal.o.f(activity, "activity");
        return false;
    }
}
