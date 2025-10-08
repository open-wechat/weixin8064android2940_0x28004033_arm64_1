package androidx.compose.ui.platform;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class i1 extends kotlinx.coroutines.o0 {

    /* renamed from: r, reason: collision with root package name */
    public static final oh5.g f6262r;

    /* renamed from: s, reason: collision with root package name */
    public static final ThreadLocal f6263s;

    /* renamed from: e, reason: collision with root package name */
    public final Choreographer f6264e;

    /* renamed from: f, reason: collision with root package name */
    public final Handler f6265f;

    /* renamed from: n, reason: collision with root package name */
    public boolean f6270n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6271o;

    /* renamed from: q, reason: collision with root package name */
    public final j1.q2 f6273q;

    /* renamed from: g, reason: collision with root package name */
    public final Object f6266g = new Object();

    /* renamed from: h, reason: collision with root package name */
    public final ph5.q f6267h = new ph5.q();

    /* renamed from: i, reason: collision with root package name */
    public List f6268i = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public List f6269m = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public final h1 f6272p = new h1(this);

    static {
        new g1(null);
        f6262r = oh5.h.a(e1.f6232d);
        f6263s = new f1();
    }

    public i1(Choreographer choreographer, Handler handler, kotlin.jvm.internal.i iVar) {
        this.f6264e = choreographer;
        this.f6265f = handler;
        this.f6273q = new m1(choreographer);
    }

    public static final void z(i1 i1Var) {
        Runnable runnable;
        boolean z16;
        do {
            synchronized (i1Var.f6266g) {
                runnable = (Runnable) i1Var.f6267h.p();
            }
            while (runnable != null) {
                runnable.run();
                synchronized (i1Var.f6266g) {
                    runnable = (Runnable) i1Var.f6267h.p();
                }
            }
            synchronized (i1Var.f6266g) {
                if (i1Var.f6267h.isEmpty()) {
                    z16 = false;
                    i1Var.f6270n = false;
                } else {
                    z16 = true;
                }
            }
        } while (z16);
    }

    @Override // kotlinx.coroutines.o0
    public void t(th5.l context, Runnable block) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(block, "block");
        synchronized (this.f6266g) {
            this.f6267h.addLast(block);
            if (!this.f6270n) {
                this.f6270n = true;
                this.f6265f.post(this.f6272p);
                if (!this.f6271o) {
                    this.f6271o = true;
                    this.f6264e.postFrameCallback(this.f6272p);
                }
            }
        }
    }
}
