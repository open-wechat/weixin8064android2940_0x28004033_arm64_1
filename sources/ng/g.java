package ng;

import android.os.Handler;
import android.view.Choreographer;
import com.tencent.magicbrush.MBRuntime;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class g extends c {

    /* renamed from: i, reason: collision with root package name */
    public final i f311010i;

    /* renamed from: m, reason: collision with root package name */
    public final b f311011m;

    /* renamed from: n, reason: collision with root package name */
    public volatile Choreographer f311012n;

    /* renamed from: o, reason: collision with root package name */
    public final e f311013o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(MBRuntime runtime, jg.g jsThreadHandler) {
        super(runtime, jsThreadHandler);
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(jsThreadHandler, "jsThreadHandler");
        this.f311010i = new i();
        this.f311011m = b.ChoreographerInMainThread;
        this.f311013o = new e(this);
    }

    @Override // ng.c
    public b b() {
        return this.f311011m;
    }

    @Override // ng.c
    public void d() {
        Handler handler = og.i.f319445a;
        final f fVar = new f(this);
        og.i.b(new Runnable() { // from class: og.i$$b
            @Override // java.lang.Runnable
            public final void run() {
                di5.a tmp0 = fVar;
                o.g(tmp0, "$tmp0");
                tmp0.invoke();
            }
        });
    }

    @Override // ng.c
    public void e() {
    }

    @Override // ng.c
    public void f() {
        if (this.f311012n != null) {
            Choreographer choreographer = this.f311012n;
            kotlin.jvm.internal.o.d(choreographer);
            choreographer.removeFrameCallback(this.f311013o);
        }
    }

    @Override // ng.c
    public void g() {
        if (this.f311012n != null) {
            Choreographer choreographer = this.f311012n;
            kotlin.jvm.internal.o.d(choreographer);
            choreographer.removeFrameCallback(this.f311013o);
            Choreographer choreographer2 = this.f311012n;
            kotlin.jvm.internal.o.d(choreographer2);
            choreographer2.postFrameCallback(this.f311013o);
        }
    }
}
