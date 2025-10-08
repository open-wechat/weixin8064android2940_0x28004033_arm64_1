package com.tencent.wechat.aff.affroam;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;

/* loaded from: classes7.dex */
class ZIDL_esFfkZCzK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202358a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202359b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f202360c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f202361d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f202362e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f202363f = new ConcurrentHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f202364g = new ConcurrentHashMap();

    /* renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f202365h = new ConcurrentHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f202366i = new ConcurrentHashMap();

    /* renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f202367j = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_CX(Object obj, int i16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_DX(Object obj, int i16) {
        ((jh1.y) ((a2) obj)).f280028a.invoke(Integer.valueOf(i16));
    }

    private void ZIDL_EX(Object obj, int i16) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_FX(Object obj, int i16) {
        ((jh1.x) ((z1) obj)).f280026a.invoke(Integer.valueOf(i16));
    }

    private void ZIDL_GX(Object obj, int i16) {
        ((c2) obj).complete(i16);
    }

    private void ZIDL_JI(float f16) {
        this.f202358a.size();
        for (Map.Entry entry : this.f202358a.entrySet()) {
            jh1.m mVar = (jh1.m) ((y1) entry.getValue());
            mVar.getClass();
            m2.j("MicroMsg.BaseRoamTask", "[+] Received a progress event(" + (100 * f16) + "/100)", null);
            rd5.u0 u0Var = rd5.t0.f344539d;
            jh1.f0 f0Var = mVar.f279995a;
            ((rd5.t0) u0Var).h(new jh1.l(f16, f0Var), f0Var.n());
        }
    }

    private void ZIDL_KI(int i16) throws JSONException {
        this.f202359b.size();
        for (Map.Entry entry : this.f202359b.entrySet()) {
            b2 b2Var = (b2) entry.getValue();
            q0 q0VarA = q0.a(i16);
            jh1.p pVar = (jh1.p) b2Var;
            pVar.getClass();
            m2.j("MicroMsg.BaseRoamTask", "[+] Received a state changed event. state=" + q0VarA + ", pkgId=" + pVar.f280005a.f279950i, null);
            jh1.f0 f0Var = pVar.f280005a;
            kotlin.jvm.internal.o.d(q0VarA);
            if (f0Var.f279946e != null) {
                ((rd5.t0) rd5.t0.f344539d).h(new jh1.w(f0Var, q0VarA), "ROAM_TASK_REPORT_THREAD");
            }
            jh1.f0 f0Var2 = pVar.f280005a;
            if (f0Var2.f279943b != r0.AFFROAM_TASK_TYPE_RESTORE && q0VarA == q0.AFFROAM_TASK_STATE_COMPLETED) {
                ((rd5.t0) rd5.t0.f344539d).q(new yg1.j(f0Var2.f279950i), "RoamBackup.MediaPullObserver");
            }
            if (q0VarA == q0.AFFROAM_TASK_STATE_COMPLETED || q0VarA == q0.AFFROAM_TASK_STATE_STOPPED) {
                pVar.f280005a.f279945d = -1L;
            }
            if (q0VarA == q0.AFFROAM_TASK_STATE_RUNNING) {
                jh1.f0 f0Var3 = pVar.f280005a;
                f0Var3.f279948g = -1L;
                f0Var3.f279949h = false;
                if (!f0Var3.f279961t) {
                    f0Var3.q(0);
                }
            }
            ih1.g gVarA = ih1.g.f270032d.a(pVar.f280005a.f279942a.f202443g.f202603d);
            if (q0VarA != q0.AFFROAM_TASK_STATE_PAUSED || gVarA == ih1.g.f270036h) {
                if (q0VarA == q0.AFFROAM_TASK_STATE_PREPARING) {
                    jh1.f0 f0Var4 = pVar.f280005a;
                    synchronized (f0Var4.f279951j) {
                        if (f0Var4.f279952k == q0VarA) {
                            m2.j("MicroMsg.BaseRoamTask", "Target state is preparing state already.", null);
                        }
                    }
                }
                rd5.u0 u0Var = rd5.t0.f344539d;
                jh1.f0 f0Var5 = pVar.f280005a;
                ((rd5.t0) u0Var).h(new jh1.o(f0Var5, q0VarA), f0Var5.n());
            } else {
                m2.j("MicroMsg.BaseRoamTask", "Pause(disconnect) for the first time and try to resume the task. pkgId=" + pVar.f280005a.f279950i, null);
                rd5.u0 u0Var2 = rd5.t0.f344539d;
                jh1.f0 f0Var6 = pVar.f280005a;
                ((rd5.t0) u0Var2).h(new jh1.n(f0Var6), f0Var6.n());
            }
        }
    }

    private void ZIDL_LI(long j16, int i16) {
        ConcurrentHashMap concurrentHashMap = this.f202360c;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_MI(String str) {
        this.f202361d.size();
        for (Map.Entry entry : this.f202361d.entrySet()) {
            jh1.t tVar = (jh1.t) ((v1) entry.getValue());
            tVar.f280014a.f279944c++;
            m2.j("MicroMsg.BaseRoamTask", "ConversationCompleted convId=" + str + ", convCount=" + tVar.f280014a.f279944c, null);
        }
    }

    private void ZIDL_NI(long j16, String str) {
        ConcurrentHashMap concurrentHashMap = this.f202362e;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_OI(int i16, String str) {
        this.f202363f.size();
        for (Map.Entry entry : this.f202363f.entrySet()) {
            d2 d2Var = (d2) entry.getValue();
            z zVarA = z.a(i16);
            jh1.s sVar = (jh1.s) d2Var;
            sVar.getClass();
            m2.j("MicroMsg.BaseRoamTask", "[+] Received a task completed event. error=" + zVarA + ", msg=" + str + ", pkgId=" + sVar.f280013a.f279950i, null);
            if (sVar.f280013a.f279943b == r0.AFFROAM_TASK_TYPE_RESTORE) {
                ((rd5.t0) rd5.t0.f344539d).h(jh1.q.f280007d, "endRecover");
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            jh1.f0 f0Var = sVar.f280013a;
            ((rd5.t0) u0Var).h(new jh1.r(f0Var, zVarA, str), f0Var.n());
        }
    }

    private void ZIDL_PI(boolean z16, boolean z17) {
        this.f202364g.size();
        for (Map.Entry entry : this.f202364g.entrySet()) {
            jh1.v vVar = (jh1.v) ((x1) entry.getValue());
            vVar.getClass();
            m2.j("MicroMsg.BaseRoamTask", "[+] on downgrade scheduled event: is downgrade? " + z16 + " is stop? " + z17 + " pkgId " + vVar.f280020a.f279950i, null);
            if (z17) {
                m2.s("MicroMsg.BaseRoamTask", "[-] downgrade: on scheduled to STOP", null);
                vVar.f280020a.stop();
            }
            ((rd5.t0) rd5.t0.f344539d).g(new jh1.u(z17, z16));
        }
    }

    private void ZIDL_QI(long j16, boolean z16, boolean z17) {
        ConcurrentHashMap concurrentHashMap = this.f202365h;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_SI(byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202366i;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_TI(long j16, float f16, byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202367j;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    public static native void ZIDL_esFfkZCzD(long j16, String str, String str2);

    public native int ZIDL_B(long j16, byte[] bArr);

    public native void ZIDL_CV(long j16, Object obj);

    public native void ZIDL_DV(long j16, Object obj);

    public native void ZIDL_EV(long j16, Object obj);

    public native void ZIDL_FV(long j16, Object obj);

    public native void ZIDL_GV(long j16, Object obj);

    public native byte[] ZIDL_H(long j16);

    public native float ZIDL_I(long j16);

    public native byte[] ZIDL_R(long j16);

    public native byte[] ZIDL_U(long j16);

    public native int ZIDL_V(long j16);

    public native void ZIDL_esFfkZCzC(Object obj, String str, String str2, Object obj2);
}
