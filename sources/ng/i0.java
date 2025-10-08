package ng;

import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public final class i0 extends c implements Runnable {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(MBRuntime runtime, jg.g jsThreadHandler) {
        super(runtime, jsThreadHandler);
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(jsThreadHandler, "jsThreadHandler");
    }

    @Override // ng.c
    public b b() {
        return b.NativeLocker;
    }

    @Override // ng.c
    public void d() {
    }

    @Override // ng.c
    public void e() {
    }

    @Override // ng.c
    public void f() {
        this.f310995e.j(new Runnable() { // from class: ng.i0$$a
            @Override // java.lang.Runnable
            public final void run() {
                i0 this$0 = this.f311020d;
                kotlin.jvm.internal.o.g(this$0, "this$0");
                MBRuntime mBRuntime = this$0.f310994d;
                if (mBRuntime.f30017a == 0) {
                    return;
                }
                mBRuntime.nativeStopAnimationFrameLooper(mBRuntime.f30017a);
            }
        }, false);
    }

    @Override // ng.c
    public void g() {
        this.f310995e.j(this, false);
    }

    @Override // java.lang.Runnable
    public void run() {
        hg.i.b("AnimationFrameHandler", "hy: start native raf looper", new Object[0]);
        MBRuntime mBRuntime = this.f310994d;
        if (mBRuntime.f30017a == 0) {
            return;
        }
        mBRuntime.nativeNotifyAnimationFrameLooper(mBRuntime.f30017a);
    }
}
