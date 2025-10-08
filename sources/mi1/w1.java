package mi1;

import android.app.Activity;
import android.content.Intent;
import android.os.Message;
import com.tencent.mm.autogen.events.OnStartActivityEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import dl.dn;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public final class w1 extends com.tencent.mm.sdk.event.n {
    public w1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnStartActivityEvent event = (OnStartActivityEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        dn dnVar = event.f51930g;
        if (dnVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = dnVar.f212613a;
        Intent intent = dnVar.f212614b;
        kotlin.jvm.internal.o.f(intent, "intent");
        long j16 = dnVar.f212615c;
        Iterator it = oi1.b.f319946a.iterator();
        while (it.hasNext()) {
            ni1.b bVar = (ni1.b) it.next();
            Intent intent2 = new Intent(intent);
            oi1.g gVar = (oi1.g) bVar;
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10000;
            messageObtainMessage.obj = h65.j.d(oi1.g.f319950a.i(activity, j16), intent2, Long.valueOf(j16));
            q3VarN.sendMessage(messageObtainMessage);
        }
        return false;
    }
}
