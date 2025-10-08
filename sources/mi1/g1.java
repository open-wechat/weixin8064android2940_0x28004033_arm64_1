package mi1;

import android.app.Activity;
import android.content.Intent;
import android.os.Message;
import com.tencent.mm.autogen.events.OnActivityNewIntentEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import dl.im;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public final class g1 extends com.tencent.mm.sdk.event.n {
    public g1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnActivityNewIntentEvent event = (OnActivityNewIntentEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        im imVar = event.f51909g;
        if (imVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = imVar.f213168a;
        kotlin.jvm.internal.o.f(activity, "activity");
        Intent intent = imVar.f213169b;
        kotlin.jvm.internal.o.f(intent, "intent");
        long j16 = imVar.f213170c;
        Iterator it = oi1.b.f319946a.iterator();
        while (it.hasNext()) {
            ni1.b bVar = (ni1.b) it.next();
            Intent intent2 = new Intent(intent);
            oi1.g gVar = (oi1.g) bVar;
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10002;
            messageObtainMessage.obj = h65.j.c(oi1.g.f319950a.i(activity, j16), intent2);
            q3VarN.sendMessage(messageObtainMessage);
        }
        return false;
    }
}
