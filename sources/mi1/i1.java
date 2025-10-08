package mi1;

import android.app.Activity;
import com.tencent.mm.autogen.events.OnActivityPauseEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.jm;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public final class i1 extends com.tencent.mm.sdk.event.n {
    public i1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnActivityPauseEvent event = (OnActivityPauseEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        jm jmVar = event.f51910g;
        if (jmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = jmVar.f213289a;
        kotlin.jvm.internal.o.f(activity, "activity");
        return false;
    }
}
