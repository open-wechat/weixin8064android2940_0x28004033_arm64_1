package wk;

import android.os.HandlerThread;
import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import rg0.j1;

/* loaded from: classes7.dex */
public class q0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: t */
    public static boolean f392616t = true;

    /* renamed from: u */
    public static int f392617u;

    /* renamed from: d */
    public HandlerThread f392618d;

    /* renamed from: e */
    public q3 f392619e;

    /* renamed from: f */
    public volatile boolean f392620f = false;

    /* renamed from: g */
    public final Queue f392621g = new LinkedList();

    /* renamed from: h */
    public final Queue f392622h = new LinkedList();

    /* renamed from: i */
    public final Map f392623i = new HashMap();

    /* renamed from: m */
    public boolean f392624m = false;

    /* renamed from: n */
    public boolean f392625n = false;

    /* renamed from: o */
    public boolean f392626o = false;

    /* renamed from: p */
    public int f392627p = 0;

    /* renamed from: q */
    public long f392628q = 0;

    /* renamed from: r */
    public final eo.j f392629r = new eo.j();

    /* renamed from: s */
    public final e4 f392630s = new e4(d().getLooper(), (d4) new u0(this), false);

    public q0() {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.SceneVoiceService", "SceneVoiceService %s", c4.b(true));
        j1.d().a(127, this);
        j1.d().a(128, this);
    }

    public static void a(q0 q0Var) {
        synchronized (q0Var) {
            m2.j("MicroMsg.SceneVoiceService", "realStopThread", null);
            q0Var.f392619e = null;
            HandlerThread handlerThread = q0Var.f392618d;
            q0Var.f392618d = null;
            if (handlerThread != null) {
                m2.j("MicroMsg.SceneVoiceService", "finishThread " + handlerThread, null);
                handlerThread.quitSafely();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0386  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(wk.q0 r29) {
        /*
            Method dump skipped, instructions count: 1193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wk.q0.b(wk.q0):void");
    }

    public final void c() {
        ((HashMap) this.f392623i).clear();
        ((LinkedList) this.f392621g).clear();
        ((LinkedList) this.f392622h).clear();
        this.f392625n = false;
        this.f392624m = false;
        this.f392626o = false;
        f(false);
        m2.j("MicroMsg.SceneVoiceService", "Finish service use time(ms):" + this.f392629r.a() + "[" + toString() + "]", null);
    }

    public final synchronized q3 d() {
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_enable_voicd_worker_handler_thread, true)) {
            return j1.e().d();
        }
        if (this.f392618d == null || this.f392619e == null) {
            m2.j("MicroMsg.SceneVoiceService", "getWorkerHandler create new handler thread", null);
            StringBuilder sb6 = new StringBuilder("SceneVoiceService-");
            int i16 = f392617u;
            f392617u = i16 + 1;
            sb6.append(i16);
            String string = sb6.toString();
            int i17 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a(string, 0);
            this.f392618d = handlerThreadA;
            handlerThreadA.start();
            this.f392619e = new q3(this.f392618d.getLooper());
        }
        this.f392619e.removeCallbacksAndMessages(111);
        return this.f392619e;
    }

    public void e() {
        m2.j("MicroMsg.SceneVoiceService", "run() %s", toString());
        d().postToWorker(new t0(this));
    }

    public final synchronized void f(boolean z16) {
        m2.j("MicroMsg.SceneVoiceService", "tryFinishThread stopNow: %b", Boolean.valueOf(z16));
        q3 q3Var = this.f392619e;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(111);
            if (z16) {
                q3Var.removeMessages(0);
                q3Var.post(new Runnable() { // from class: wk.q0$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0.a(this.f392631d);
                    }
                });
            } else {
                q3Var.postAtTime(new Runnable() { // from class: wk.q0$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        q0.a(this.f392631d);
                    }
                }, 111, SystemClock.uptimeMillis() + 60000);
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Object[] objArr = new Object[5];
        objArr[0] = toString();
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(i17);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        objArr[4] = n1Var != null ? n1Var.toString() : 0;
        m2.j("MicroMsg.SceneVoiceService", "[%s]errType:%s errCode:%s errMsg:%s scene:%s", objArr);
        d().postToWorker(new s0(this, n1Var, i16, i17));
    }
}
