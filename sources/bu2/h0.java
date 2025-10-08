package bu2;

import com.tencent.mm.autogen.events.ChatRoomLocateInfoEvent;
import dl.d2;
import java.util.Map;
import rd5.t0;
import rd5.u0;

/* loaded from: classes9.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f18043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f18044e;

    public h0(i0 i0Var, Map map) {
        this.f18044e = i0Var;
        this.f18043d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.f18043d;
        if (map == null || !map.containsKey(this.f18044e.f18049a)) {
            return;
        }
        ChatRoomLocateInfoEvent chatRoomLocateInfoEvent = new ChatRoomLocateInfoEvent();
        d2 d2Var = chatRoomLocateInfoEvent.f51385g;
        d2Var.f212546a = 0;
        d2Var.f212548c = false;
        chatRoomLocateInfoEvent.e();
        u0 u0Var = t0.f344539d;
        g0 g0Var = new g0(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(g0Var, 200L, false);
    }
}
