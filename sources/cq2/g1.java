package cq2;

import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.qn;
import dl.rn;

/* loaded from: classes10.dex */
public class g1 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public f1 f205303d;

    /* renamed from: e, reason: collision with root package name */
    public OpenFingerPrintAuthEvent f205304e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f205305f;

    public g1() {
        super(0);
        this.f205305f = false;
    }

    public final void b(int i16, String str) {
        m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "onFail()", null);
        fq2.a aVar = (fq2.a) rg0.j1.s(fq2.a.class);
        OpenFingerPrintAuthEvent openFingerPrintAuthEvent = this.f205304e;
        a aVar2 = (a) aVar;
        aVar2.getClass();
        m2.j("MicroMsg.BaseFingerprintImp", "hy: onOpenFingerprintAuthFailed", null);
        if (openFingerPrintAuthEvent != null) {
            qn qnVar = openFingerPrintAuthEvent.f51943g;
            if (qnVar.f213934c != null) {
                rn rnVar = new rn();
                openFingerPrintAuthEvent.f51944h = rnVar;
                rnVar.f213998a = i16;
                rnVar.f213999b = "";
                rnVar.f214000c = "";
                rnVar.f214003f = aVar2.type();
                qnVar.f213934c.run();
            }
        }
        if (this.f205305f) {
            this.f205304e = null;
        }
        m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "callback OpenFingerPrintAuthEvent onFail()", null);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OpenFingerPrintAuthEvent openFingerPrintAuthEvent = (OpenFingerPrintAuthEvent) iEvent;
        if (!rg0.j1.a()) {
            m2.e("MicroMsg.OpenFingerPrintAuthEventListener", "OpenFingerPrintAuthEvent account is not ready", null);
            return false;
        }
        this.f205305f = false;
        if (!(openFingerPrintAuthEvent instanceof OpenFingerPrintAuthEvent)) {
            return false;
        }
        m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "handle OpenFingerPrintAuthEventListener", null);
        if (!n0.c()) {
            m2.e("MicroMsg.OpenFingerPrintAuthEventListener", "device is not support FingerPrintAuth", null);
            this.f205305f = true;
            b(1, "");
            return true;
        }
        this.f205304e = openFingerPrintAuthEvent;
        if (openFingerPrintAuthEvent == null) {
            m2.e("MicroMsg.OpenFingerPrintAuthEventListener", null, "mEvent is null !!!");
            return false;
        }
        String str = openFingerPrintAuthEvent.f51943g.f213932a;
        d2 d2Var = d2.IML;
        d2Var.f205293e = str;
        boolean zT4 = ((dq2.o) rg0.j1.s(dq2.o.class)).T4();
        if (this.f205303d == null) {
            this.f205303d = new f1(this);
        }
        if (x8.K0(d2Var.f205292d)) {
            m2.s("MicroMsg.OpenFingerPrintAuthEventListener", "no challenge!!", null);
            b(1, "");
        } else {
            f(false);
        }
        return zT4;
    }

    public final boolean f(boolean z16) {
        l();
        if (!((dq2.o) rg0.j1.s(dq2.o.class)).T4()) {
            m2.e("MicroMsg.OpenFingerPrintAuthEventListener", "no fingerprints enrolled, use settings to enroll fingerprints first", null);
            ((dq2.o) rg0.j1.s(dq2.o.class)).cancel();
            this.f205304e = null;
            this.f205305f = true;
            b(1, "");
            return false;
        }
        if (((fq2.a) rg0.j1.s(fq2.a.class)).f3(this.f205303d, 0, z16) == 0) {
            m2.j("MicroMsg.OpenFingerPrintAuthEventListener", "startIdentify()", null);
            return true;
        }
        m2.e("MicroMsg.OpenFingerPrintAuthEventListener", "failed to start identify", null);
        ((dq2.o) rg0.j1.s(dq2.o.class)).cancel();
        this.f205304e = null;
        this.f205305f = true;
        b(1, "");
        return false;
    }

    public void l() {
        ((dq2.o) rg0.j1.s(dq2.o.class)).cancel();
    }
}
