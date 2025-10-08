package ct4;

import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;

/* loaded from: classes7.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public final r f206001a;

    public t(r pipeline) {
        kotlin.jvm.internal.o.g(pipeline, "pipeline");
        this.f206001a = pipeline;
    }

    public final void a(ft4.d action) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f206001a.f206000n.v(action);
    }

    public final void b(di5.l observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        r rVar = this.f206001a;
        rVar.f206000n.r(rVar, observer);
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public final void f(di5.l processor) {
        kotlin.jvm.internal.o.g(processor, "processor");
        r rVar = this.f206001a;
        rVar.f206000n.l3(rVar, processor);
    }

    public final void g(di5.a block) {
        kotlin.jvm.internal.o.g(block, "block");
        r rVar = this.f206001a;
        rVar.getClass();
        if (rVar.f205996g) {
            zs4.b.g(block);
        } else {
            us4.i.d((SequenceLifecycleScope) ((oh5.n) rVar.f205998i).getValue(), null, new p(block, null), 1, null);
        }
    }

    public final z h() {
        return (z) this.f206001a.f206000n.f233577g;
    }
}
