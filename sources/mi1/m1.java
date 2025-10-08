package mi1;

import android.app.Activity;
import com.tencent.mm.autogen.events.OnActivityStopEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.lm;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public final class m1 extends com.tencent.mm.sdk.event.n {
    public m1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnActivityStopEvent event = (OnActivityStopEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        lm lmVar = event.f51912g;
        if (lmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = lmVar.f213524a;
        kotlin.jvm.internal.o.f(activity, "activity");
        return false;
    }
}
