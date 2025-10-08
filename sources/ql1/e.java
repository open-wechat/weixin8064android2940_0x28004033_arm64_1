package ql1;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import r53.i3;
import r53.j4;
import wq4.o3;
import yy0.j1;

/* loaded from: classes9.dex */
public abstract class e extends ol1.c {

    /* renamed from: h */
    public final String f337990h = "BasePrivateMsgReceiveHandler";

    /* renamed from: i */
    public final d f337991i = new d(this);

    public abstract boolean A(Object obj, o3 o3Var);

    @Override // ol1.c
    public boolean b(o3 rawBypMsg) {
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        if (y(rawBypMsg)) {
            return false;
        }
        String str = rawBypMsg.f406212e;
        kotlin.jvm.internal.o.d(str);
        Object objU = u(str);
        if (!A(objU, rawBypMsg)) {
            return true;
        }
        String msg_session_id = rawBypMsg.f406212e;
        kotlin.jvm.internal.o.f(msg_session_id, "msg_session_id");
        z(objU, msg_session_id);
        return true;
    }

    @Override // ol1.c
    public j4 p() {
        return this.f337991i;
    }

    public abstract Object u(String str);

    public String v(o3 rawBypMsg) {
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        String strG = j1.g(rawBypMsg.f406211d.f395284e);
        String strG2 = j1.g(rawBypMsg.f406211d.f395285f);
        if (rawBypMsg.f406215h) {
            kotlin.jvm.internal.o.d(strG);
            return strG;
        }
        kotlin.jvm.internal.o.d(strG2);
        return strG2;
    }

    public String w(o3 rawBypMsg) {
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        String strG = j1.g(rawBypMsg.f406211d.f395284e);
        String strG2 = j1.g(rawBypMsg.f406211d.f395285f);
        if (rawBypMsg.f406215h) {
            kotlin.jvm.internal.o.d(strG2);
            return strG2;
        }
        kotlin.jvm.internal.o.d(strG);
        return strG;
    }

    public String x() {
        return this.f337990h;
    }

    public boolean y(o3 rawBypMsg) {
        kotlin.jvm.internal.o.g(rawBypMsg, "rawBypMsg");
        if (((u1) ((i3) rg0.j1.s(i3.class))).Ka().H2(rawBypMsg.f406212e, rawBypMsg.f406211d.f395294r).getMsgId() == 0) {
            return false;
        }
        m2.j(x(), "msg already exist", null);
        return true;
    }

    public abstract void z(Object obj, String str);
}
