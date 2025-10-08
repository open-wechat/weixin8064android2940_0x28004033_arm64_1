package ng;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: h, reason: collision with root package name */
    public static final a f310993h = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public final MBRuntime f310994d;

    /* renamed from: e, reason: collision with root package name */
    public final jg.g f310995e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f310996f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f310997g;

    public c(MBRuntime runtime, jg.g jsThreadHandler) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(jsThreadHandler, "jsThreadHandler");
        this.f310994d = runtime;
        this.f310995e = jsThreadHandler;
        this.f310996f = new Object();
    }

    public final void a() {
        hg.i.b("AnimationFrameHandler", "AnimationFrameHandler[%s] destroy", b().name());
        synchronized (this.f310996f) {
            if (this.f310997g) {
                hg.i.b("AnimationFrameHandler", "AnimationFrameHandler[%s] pause automatically", b().name());
                h();
            }
            e();
        }
    }

    public abstract b b();

    public final void c(double d16) {
        MBRuntime mBRuntime = this.f310994d;
        if (mBRuntime.f30017a == 0) {
            return;
        }
        mBRuntime.nativeNotifyAnimationFrame(mBRuntime.f30017a, d16);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public abstract void g();

    public final void h() {
        hg.i.b("AnimationFrameHandler", "AnimationFrameHandler[%s] pause", b().name());
        synchronized (this.f310996f) {
            if (this.f310997g) {
                f();
                this.f310997g = false;
            }
        }
    }

    public final void i() {
        hg.i.b("AnimationFrameHandler", "AnimationFrameHandler[%s] resume", b().name());
        synchronized (this.f310996f) {
            if (this.f310997g) {
                return;
            }
            g();
            this.f310997g = true;
        }
    }
}
