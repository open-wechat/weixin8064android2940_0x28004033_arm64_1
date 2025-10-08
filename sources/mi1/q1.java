package mi1;

import android.os.Message;
import androidx.fragment.app.Fragment;
import com.tencent.mm.autogen.events.OnFragmentPauseEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import dl.um;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes9.dex */
public final class q1 extends com.tencent.mm.sdk.event.n {
    public q1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Fragment fragment;
        OnFragmentPauseEvent event = (OnFragmentPauseEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        um umVar = event.f51921g;
        if (umVar == null || (fragment = umVar.f214262a) == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = oi1.b.f319946a;
        long j16 = umVar.f214263b;
        Iterator it = oi1.b.f319946a.iterator();
        while (it.hasNext()) {
            oi1.g gVar = (oi1.g) ((ni1.b) it.next());
            gVar.getClass();
            q3 q3VarN = gVar.n();
            Message messageObtainMessage = gVar.n().obtainMessage();
            messageObtainMessage.what = 10012;
            messageObtainMessage.obj = h65.j.c(oi1.g.f319950a.j(fragment, (14 & 2) != 0 ? "" : null, (14 & 4) != 0 ? "" : null, (14 & 8) != 0, j16), null);
            q3VarN.sendMessage(messageObtainMessage);
        }
        return false;
    }
}
