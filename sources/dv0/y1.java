package dv0;

import android.content.Context;
import com.tencent.mm.modelgetchatroommsg.GetChatroomMsgReceiver;
import com.tencent.mm.storage.d7;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public class y1 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public GetChatroomMsgReceiver f216464d;

    public static f2 aa() {
        return ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da();
    }

    public s53.o0 da() {
        rg0.j1.i();
        rg0.j1.b().c();
        com.tencent.mm.plugin.messenger.foundation.u1 u1Var = (com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class));
        if (u1Var.f139947t == null && rg0.j1.a()) {
            synchronized (d7.class) {
                if (u1Var.f139947t == null) {
                    u1Var.f139947t = new d7(rg0.j1.u().f345459f);
                }
            }
        }
        return u1Var.f139947t;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        GetChatroomMsgReceiver getChatroomMsgReceiver = new GetChatroomMsgReceiver();
        this.f216464d = getChatroomMsgReceiver;
        getChatroomMsgReceiver.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        GetChatroomMsgReceiver getChatroomMsgReceiver = this.f216464d;
        if (getChatroomMsgReceiver != null) {
            getChatroomMsgReceiver.f66793d.dead();
            com.tencent.mm.modelgetchatroommsg.f.d().f66800d = null;
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().e(getChatroomMsgReceiver);
            ((y1) bv4.n0.c(y1.class)).da().remove(getChatroomMsgReceiver);
            this.f216464d.dead();
        }
    }
}
