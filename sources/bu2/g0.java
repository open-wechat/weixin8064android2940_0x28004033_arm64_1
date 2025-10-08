package bu2;

import com.tencent.mm.autogen.events.ChatRoomAtFunctionEvent;
import dl.b2;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f18038d;

    public g0(h0 h0Var) {
        this.f18038d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0 h0Var = this.f18038d;
        du2.h hVar = (du2.h) h0Var.f18043d.get(h0Var.f18044e.f18049a);
        boolean z16 = y.e(h0Var.f18044e.f18050b).f18036a;
        boolean z17 = y.e(h0Var.f18044e.f18050b).f18037b;
        if (hVar == null || z16 || z17) {
            return;
        }
        ChatRoomAtFunctionEvent chatRoomAtFunctionEvent = new ChatRoomAtFunctionEvent();
        hu2.e eVar = (hu2.e) hVar;
        String str = eVar.field_userName;
        b2 b2Var = chatRoomAtFunctionEvent.f51383g;
        b2Var.f212361a = str;
        b2Var.f212362b = eVar.field_nickName;
        chatRoomAtFunctionEvent.e();
    }
}
