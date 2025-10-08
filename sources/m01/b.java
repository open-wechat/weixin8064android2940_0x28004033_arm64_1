package m01;

import android.os.Looper;
import bv4.w;
import com.tencent.mm.autogen.events.RcptRecentAddrEvent;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import vr.q1;

@cv4.b
/* loaded from: classes.dex */
public final class b extends w implements q1 {
    public void aa(di5.l callback) {
        o.g(callback, "callback");
        l.fa().g();
        q01.a aVar = l.fa().f315816a;
        LinkedList linkedList = aVar != null ? aVar.f332027d : null;
        if (!(linkedList == null || linkedList.isEmpty())) {
            callback.invoke(linkedList);
            return;
        }
        RcptRecentAddrEvent rcptRecentAddrEvent = new RcptRecentAddrEvent();
        rcptRecentAddrEvent.f51992h.f213687a = Integer.MAX_VALUE;
        rcptRecentAddrEvent.f181874d = new a(rcptRecentAddrEvent, callback);
        rcptRecentAddrEvent.b(Looper.getMainLooper());
    }
}
