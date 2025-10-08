package ng;

import android.view.Choreographer;
import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public final class d extends c implements Choreographer.FrameCallback {

    /* renamed from: i, reason: collision with root package name */
    public final i f310999i;

    /* renamed from: m, reason: collision with root package name */
    public Choreographer f311000m;

    /* renamed from: n, reason: collision with root package name */
    public int f311001n;

    /* renamed from: o, reason: collision with root package name */
    public final b f311002o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MBRuntime runtime, jg.g jsThreadHandler) {
        super(runtime, jsThreadHandler);
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(jsThreadHandler, "jsThreadHandler");
        this.f310999i = new i();
        this.f311002o = b.ChoreographerInJsThread;
    }

    @Override // ng.c
    public b b() {
        return this.f311002o;
    }

    @Override // ng.c
    public void d() {
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        if (this.f310997g) {
            this.f310999i.getClass();
            Choreographer choreographer = this.f311000m;
            if (choreographer != null) {
                choreographer.postFrameCallback(this);
            }
            c(j16 / 1000000.0d);
        }
    }

    @Override // ng.c
    public void e() {
    }

    @Override // ng.c
    public void f() {
        Choreographer choreographer = this.f311000m;
        if (choreographer != null) {
            choreographer.removeFrameCallback(this);
        }
    }

    @Override // ng.c
    public void g() {
        Choreographer choreographerJ = j(true);
        if (choreographerJ != null) {
            choreographerJ.removeFrameCallback(this);
        }
        if (choreographerJ != null) {
            choreographerJ.postFrameCallback(this);
        }
    }

    public final Choreographer j(boolean z16) {
        Choreographer choreographer;
        Choreographer choreographer2 = this.f311000m;
        if (choreographer2 != null) {
            return choreographer2;
        }
        this.f311001n++;
        try {
            choreographer = Choreographer.getInstance();
        } catch (Exception e16) {
            if (this.f311001n == 1 || this.f311001n % 100000 == 0) {
                hg.i.c("AnimationFrameHandler", e16, "get choreographer failed [" + this.f311001n + "] times. but it's ok, i will try it later if needed. " + e16, new Object[0]);
            }
            choreographer = null;
        }
        if (choreographer == null && z16) {
            this.f310995e.j(new Runnable() { // from class: ng.d$$a
                @Override // java.lang.Runnable
                public final void run() {
                    Choreographer choreographerJ;
                    d this$0 = this.f311003d;
                    kotlin.jvm.internal.o.g(this$0, "this$0");
                    if (this$0.f310997g && (choreographerJ = this$0.j(true)) != null) {
                        choreographerJ.removeFrameCallback(this$0);
                        choreographerJ.postFrameCallback(this$0);
                        hg.i.b("AnimationFrameHandler", "Aha! we get a choreographer after try [" + this$0.f311001n + "] times ", new Object[0]);
                    }
                }
            }, false);
            return null;
        }
        if (choreographer != null) {
            this.f311000m = choreographer;
        }
        return choreographer;
    }
}
