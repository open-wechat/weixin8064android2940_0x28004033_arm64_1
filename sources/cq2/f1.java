package cq2;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class f1 implements fq2.c {

    /* renamed from: a */
    public final /* synthetic */ g1 f205301a;

    public f1(g1 g1Var) {
        this.f205301a = g1Var;
    }

    @Override // fq2.c
    public void a(int i16, int i17, int i18, int i19) {
        g1 g1Var = this.f205301a;
        if (g1Var.f205305f) {
            m2.e("MicroMsg.OpenFingerPrintAuthEventListener", "hy: event already end. ignore", null);
            return;
        }
        if (i16 == 0) {
            m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "hy: identify FingerPrintConst.RESULT_SUCCESS", null);
            m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "onSuccess()", null);
            g1Var.f205305f = true;
            ((fq2.a) rg0.j1.s(fq2.a.class)).D(g1Var.f205304e, i17);
            if (g1Var.f205305f) {
                g1Var.f205304e = null;
            }
            m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "callback OpenFingerPrintAuthEvent onSuccess()", null);
            g1Var.l();
            return;
        }
        if (i16 != 2007) {
            if (i16 == 2009) {
                m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "hy: on error: %d", Integer.valueOf(i16));
                OpenFingerPrintAuthEvent openFingerPrintAuthEvent = g1Var.f205304e;
                if (openFingerPrintAuthEvent != null) {
                    openFingerPrintAuthEvent.f51943g.getClass();
                    i14.n.a(3, 0);
                }
                g1Var.f205305f = true;
                String string = a3.f181960a.getString(R.string.jiv);
                g1Var.l();
                g1Var.b(i16, string);
                return;
            }
            if (i16 != 10308 && i16 != 2004 && i16 != 2005) {
                switch (i16) {
                    case 2000:
                        m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "hy: identify timeout", null);
                        break;
                    case 2001:
                        g1Var.f(false);
                        m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "hy: identify FingerPrintConst.RESULT_TIMEOUT", null);
                        break;
                    case 2002:
                        m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "hy: identify FingerPrintConst.RESULT_NO_MATCH", null);
                        g1Var.f205305f = false;
                        g1Var.l();
                        g1Var.f(true);
                        g1Var.b(1, "");
                        break;
                }
                return;
            }
        }
        m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "hy: on error: %d", Integer.valueOf(i16));
        g1Var.f205305f = true;
        String string2 = a3.f181960a.getString(R.string.jiv);
        if (i16 == 10308) {
            string2 = a3.f181960a.getString(R.string.jiw);
        } else if (i16 == 2007) {
            OpenFingerPrintAuthEvent openFingerPrintAuthEvent2 = g1Var.f205304e;
            if (openFingerPrintAuthEvent2 != null) {
                int i26 = openFingerPrintAuthEvent2.f51943g.f213933b;
            }
            d2.IML.f205294f = true;
        } else if (i16 == 2005) {
            string2 = a3.f181960a.getString(R.string.jiz);
            OpenFingerPrintAuthEvent openFingerPrintAuthEvent3 = g1Var.f205304e;
            if (openFingerPrintAuthEvent3 != null) {
                int i27 = openFingerPrintAuthEvent3.f51943g.f213933b;
            }
        }
        g1Var.l();
        g1Var.b(2, string2);
    }
}
