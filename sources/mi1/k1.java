package mi1;

import android.app.Activity;
import com.tencent.mm.autogen.events.OnActivityResumeEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.km;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public final class k1 extends com.tencent.mm.sdk.event.n {
    public k1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnActivityResumeEvent event = (OnActivityResumeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        km kmVar = event.f51911g;
        if (kmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = kmVar.f213425a;
        kotlin.jvm.internal.o.f(activity, "activity");
        return false;
    }
}
