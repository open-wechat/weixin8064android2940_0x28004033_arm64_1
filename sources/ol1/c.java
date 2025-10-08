package ol1;

import bv4.n0;
import com.tencent.mm.booter.w1;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.plugin.messenger.foundation.i2;
import com.tencent.mm.plugin.messenger.foundation.n1;
import com.tencent.mm.plugin.messenger.foundation.o1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.zero.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.h9;
import dv0.a1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.cc;
import nt0.f8;
import r53.h3;
import r53.i3;
import r53.j4;
import r53.q3;
import rg0.j1;
import wq4.b4;
import wq4.gp;
import wq4.nh5;
import wq4.o3;

/* loaded from: classes7.dex */
public abstract class c implements v {

    /* renamed from: g */
    public static f8 f320431g;

    /* renamed from: d */
    public final j4 f320432d = new a(this);

    /* renamed from: e */
    public final b1 f320433e = new b1();

    /* renamed from: f */
    public final dv0.w f320434f = new b(this);

    public void Ig(LinkedList linkedList, boolean z16) {
        int i16;
        dv0.w wVar = this.f320434f;
        b1 b1Var = this.f320433e;
        m2.j("BaseBypSyncHandler", "[onReceive] size=%s", Integer.valueOf(linkedList.size()));
        LinkedList linkedList2 = new LinkedList();
        i3 i3Var = (i3) j1.s(i3.class);
        try {
            try {
                b1Var.b(wVar);
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    gp gpVar = (gp) it.next();
                    if (gpVar.f400131e == 1) {
                        o3 o3Var = new o3();
                        o3Var.parseFrom(gpVar.f400132f.f181696a);
                        if (x8.K0(o3Var.f406212e) && ((i16 = o3Var.f406211d.f395286g) == 10002 || i16 == 10001)) {
                            m2.j("BaseBypSyncHandler", "dispatchToSysCmdMsgExtension, MsgType=%s isContinue=%s", Integer.valueOf(i16), Boolean.valueOf(z16));
                            f(o3Var);
                        } else if (x8.K0(o3Var.f406212e)) {
                            m2.e("BaseBypSyncHandler", "msg_session_id is null! FromUserName=%s ToUserName=%s", yy0.j1.g(o3Var.f406211d.f395284e), yy0.j1.g(o3Var.f406211d.f395285f));
                        } else {
                            b4 b4Var = o3Var.f406211d;
                            if (b4Var.f395294r == 0) {
                                m2.e("BaseBypSyncHandler", "NewMsgId is zero! FromUserName=%s ToUserName=%s", yy0.j1.g(b4Var.f395284e), yy0.j1.g(o3Var.f406211d.f395285f));
                            } else if (b(o3Var)) {
                                linkedList2.add(o3Var);
                                r(i3Var, o3Var, gpVar);
                            } else {
                                m2.e("BaseBypSyncHandler", "[onReceive] ignore this msg %s", o3Var.f406212e);
                            }
                        }
                    }
                }
                q(linkedList2);
                b1Var.a(wVar);
                if (z16) {
                    return;
                }
            } catch (Exception e16) {
                m2.n("BaseBypSyncHandler", e16, "", new Object[0]);
                if (t(e16)) {
                    throw new RuntimeException(e16);
                }
                q(linkedList2);
                b1Var.a(wVar);
                if (z16) {
                    return;
                }
            }
            l();
        } catch (Throwable th6) {
            q(linkedList2);
            b1Var.a(wVar);
            if (!z16) {
                l();
            }
            throw th6;
        }
    }

    public boolean b(o3 o3Var) {
        return true;
    }

    public final void f(o3 o3Var) {
        b4 b4Var = o3Var.f406211d;
        if (b4Var.f395290n == null) {
            b4Var.f395290n = new nh5();
            m2.e("BaseBypSyncHandler", "[processToFunctionMsg] ImgBuf is null", null);
        }
        p0 p0Var = new p0(o3Var.f406211d, false, false, false);
        ((PluginMessengerFoundation) ((q3) n0.c(q3.class))).getClass();
        cc.f314154a.v5(p0Var);
    }

    public void l() {
        dv0.w wVar = this.f320434f;
        if (this.f320433e.f178412a != null) {
            boolean z16 = wVar instanceof a1;
            i2 i2Var = com.tencent.mm.plugin.messenger.foundation.m2.f139902b;
            if (z16) {
                i2Var.B(wVar);
            } else if (((wVar instanceof String) && wVar.equals("NetSceneInit")) || (wVar instanceof dv0.w)) {
                i2Var.B(wVar);
            }
        }
        m2.j("BaseBypSyncHandler", "[finishReceive]", null);
    }

    public abstract int n();

    public abstract int o();

    public abstract j4 p();

    public void q(List list) {
    }

    public final void r(i3 i3Var, o3 o3Var, gp gpVar) {
        String strG = yy0.j1.g(o3Var.f406215h ? o3Var.f406211d.f395284e : o3Var.f406211d.f395285f);
        String str = (String) j1.u().d().l(2, "");
        if (o3Var.f406215h && !strG.equals(str)) {
            ((h9) ((u1) i3Var).Na()).x0(strG, o());
        }
        if (o() == 11) {
            String strS = s(o3Var);
            if (!x8.K0(strS)) {
                o3Var.f406211d.f395292p = strS;
            }
        } else if (o3Var.f406215h) {
            o3Var.f406211d.f395285f = yy0.j1.i(o3Var.f406212e);
        } else {
            o3Var.f406211d.f395284e = yy0.j1.i(o3Var.f406212e);
        }
        p0 p0Var = new p0(o3Var.f406211d, false, false, false);
        p0Var.f66641g = new o3().parseFrom(gpVar.f400132f.f181696a);
        p0Var.f66642h = n();
        h3 h3Var = (h3) n0.c(h3.class);
        j4 j4VarP = p();
        ((o1) h3Var).getClass();
        n1.b(p0Var, w1.e(), j4VarP);
    }

    public String s(o3 o3Var) {
        return null;
    }

    public boolean t(Exception exc) {
        return false;
    }
}
