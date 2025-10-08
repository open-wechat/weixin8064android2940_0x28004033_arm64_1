package mi1;

import android.app.Activity;
import com.tencent.mm.autogen.events.OnActivityCreateEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.fm;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes14.dex */
public final class a1 extends com.tencent.mm.sdk.event.n {
    public a1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnActivityCreateEvent event = (OnActivityCreateEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        fm fmVar = event.f51906g;
        if (fmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = fmVar.f212817a;
        kotlin.jvm.internal.o.f(activity, "activity");
        return false;
    }
}
