package mi1;

import android.os.Message;
import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.events.OnFragmentDestroyEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import dl.tm;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public final class o1 extends com.tencent.mm.sdk.event.n {
    public o1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnFragmentDestroyEvent event = (OnFragmentDestroyEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        tm tmVar = event.f51920g;
        if (tmVar == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        Fragment fragment = tmVar.f214166a;
        kotlin.jvm.internal.o.f(fragment, "fragment");
        long j16 = tmVar.f214167b;
        Iterator it = oi1.b.f319946a.iterator();
        while (it.hasNext()) {
            oi1.g gVar = (oi1.g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10013;
            messageObtainMessage.obj = h65.j.c(oi1.g.f319950a.j(fragment, (14 & 2) != 0 ? "" : null, (14 & 4) != 0 ? "" : null, (14 & 8) != 0, j16), null);
            q3VarN.sendMessage(messageObtainMessage);
        }
        return false;
    }
}
