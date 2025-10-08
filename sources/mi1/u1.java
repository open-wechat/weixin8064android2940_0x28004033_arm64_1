package mi1;

import android.app.Activity;
import android.os.Message;
import com.tencent.mm.autogen.events.OnMoveTaskToBackEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import dl.xm;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public final class u1 extends com.tencent.mm.sdk.event.n {
    public u1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnMoveTaskToBackEvent event = (OnMoveTaskToBackEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        xm xmVar = event.f51924g;
        if (xmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = xmVar.f214585a;
        kotlin.jvm.internal.o.f(activity, "activity");
        boolean z16 = xmVar.f214586b;
        long j16 = xmVar.f214587c;
        Iterator it = oi1.b.f319946a.iterator();
        while (it.hasNext()) {
            oi1.g gVar = (oi1.g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10010;
            messageObtainMessage.obj = h65.j.c(oi1.g.f319950a.i(activity, j16), Boolean.valueOf(z16));
            q3VarN.sendMessage(messageObtainMessage);
        }
        return false;
    }
}
