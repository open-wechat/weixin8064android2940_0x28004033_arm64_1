package ng;

import android.os.SystemClock;
import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public final class h extends c implements Runnable {

    /* renamed from: i, reason: collision with root package name */
    public final b f311017i;

    /* renamed from: m, reason: collision with root package name */
    public double f311018m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MBRuntime runtime, jg.g jsThreadHandler) {
        super(runtime, jsThreadHandler);
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(jsThreadHandler, "jsThreadHandler");
        this.f311017i = b.EglSurfaceSwapLocker;
    }

    @Override // ng.c
    public b b() {
        return this.f311017i;
    }

    @Override // ng.c
    public void d() {
    }

    @Override // ng.c
    public void e() {
    }

    @Override // ng.c
    public void f() {
        this.f311018m = 0.0d;
    }

    @Override // ng.c
    public void g() {
        this.f310995e.j(this, false);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f310997g) {
            this.f310995e.j(this, false);
            if (this.f311018m == 0.0d) {
                this.f311018m = SystemClock.elapsedRealtime();
            }
            c(this.f311018m);
            this.f311018m = SystemClock.elapsedRealtime();
        }
    }
}
