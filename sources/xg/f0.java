package xg;

import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import yg.e3;
import yg.h3;
import yg.i3;
import yg.r3;
import yg.w3;

/* loaded from: classes11.dex */
public class f0 implements r3, JiffiesMonitorFeature$JiffiesListener, yg.t, i3, Handler.Callback {

    /* renamed from: d */
    public final a0 f423264d;

    /* renamed from: e */
    public final Handler f423265e;

    /* renamed from: f */
    public final Handler f423266f;

    /* renamed from: g */
    public d0 f423267g;

    /* renamed from: h */
    public c0 f423268h;

    /* renamed from: i */
    public final Callable f423269i;

    /* renamed from: m */
    public volatile boolean f423270m = false;

    /* renamed from: n */
    public volatile boolean f423271n = false;

    /* renamed from: o */
    public boolean f423272o;

    /* renamed from: p */
    public boolean f423273p;

    /* renamed from: q */
    public boolean f423274q;

    /* renamed from: r */
    public final long f423275r;

    /* renamed from: s */
    public final long f423276s;

    /* renamed from: t */
    public final long f423277t;

    public f0(a0 a0Var) {
        this.f423269i = new b0(this);
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        this.f423272o = com.tencent.matrix.lifecycle.owners.f0.f34152u;
        this.f423264d = a0Var;
        w wVar = a0Var.f423212b;
        if (wVar instanceof v) {
            ((v) wVar).i(this);
        }
        Callable callable = a0Var.f423213c;
        if (callable != null) {
            this.f423269i = callable;
        }
        HandlerThread handlerThread = a0Var.f423211a;
        if (handlerThread != null) {
            this.f423265e = new Handler(handlerThread.getLooper(), this);
            this.f423266f = new Handler(handlerThread.getLooper(), this);
        } else {
            Handler handler = new Handler(vi.g.b().getLooper(), this);
            this.f423265e = handler;
            this.f423266f = handler;
        }
        boolean z16 = a0Var.f423222l;
        this.f423273p = z16;
        if (z16) {
            this.f423267g = new d0(this, null);
        }
        this.f423274q = a0Var.f423223m;
        this.f423275r = a0Var.f423215e;
        this.f423276s = a0Var.f423216f;
        this.f423277t = a0Var.f423217g;
        Iterator it = ((ArrayList) a0Var.f423235y).iterator();
        while (it.hasNext()) {
            ((e3) it.next()).h(this);
        }
    }

    @Override // yg.i3
    public void a(h3 h3Var) {
        this.f423264d.f423212b.a(h3Var);
    }

    public a0 b() {
        return this.f423264d;
    }

    @Override // yg.r3
    public void c(w3 w3Var, long j16) {
        this.f423264d.f423212b.c(w3Var, j16);
    }

    public Context d() {
        return pg.d.d().f326958b;
    }

    @Override // yg.r3
    public void g(int i16, w3 w3Var) {
        this.f423264d.f423212b.g(i16, w3Var);
    }

    @Override // yg.t
    public void h(boolean z16, int i16, int i17, ComponentName componentName, long j16) {
        this.f423264d.f423212b.h(z16, i16, i17, componentName, j16);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 1) {
            vi.j.a("Matrix.battery.BatteryMonitorCore", "#onTraceBegin", new Object[0]);
            synchronized (f0.class) {
                this.f423271n = true;
                this.f423264d.f423212b.f();
            }
            return true;
        }
        if (i16 != 2) {
            return false;
        }
        boolean z16 = message.arg1 == 3;
        vi.j.a("Matrix.battery.BatteryMonitorCore", "#onTraceEnd", new Object[0]);
        synchronized (f0.class) {
            if (this.f423271n) {
                this.f423264d.f423212b.d(z16);
                this.f423271n = false;
            }
        }
        return true;
    }

    public e3 i(Class cls) {
        Iterator it = ((ArrayList) this.f423264d.f423235y).iterator();
        while (it.hasNext()) {
            e3 e3Var = (e3) it.next();
            if (cls.isAssignableFrom(e3Var.getClass())) {
                return e3Var;
            }
        }
        return null;
    }
}
