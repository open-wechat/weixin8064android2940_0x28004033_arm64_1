package mi1;

import android.app.Activity;
import android.os.Message;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.autogen.events.OnActivityFinishEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import dl.hm;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public final class e1 extends com.tencent.mm.sdk.event.n {
    public e1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnActivityFinishEvent event = (OnActivityFinishEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        hm hmVar = event.f51908g;
        if (hmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Activity activity = hmVar.f213045a;
        kotlin.jvm.internal.o.f(activity, "activity");
        long j16 = hmVar.f213046b;
        Iterator it = oi1.b.f319946a.iterator();
        while (it.hasNext()) {
            oi1.g gVar = (oi1.g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = CdnLogic.kMediaTypeFavoriteBigFile;
            messageObtainMessage.obj = h65.j.c(oi1.g.f319950a.i(activity, j16), null);
            q3VarN.sendMessage(messageObtainMessage);
        }
        return false;
    }
}
