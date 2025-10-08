package rq0;

/* loaded from: classes6.dex */
public final class db implements yo0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gb f347888a;

    public db(gb gbVar) {
        this.f347888a = gbVar;
    }

    @Override // yo0.f
    public void a(boolean z16, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q composingPanel, yo0.d stack) {
        kotlin.jvm.internal.o.g(composingPanel, "composingPanel");
        kotlin.jvm.internal.o.g(stack, "stack");
        gb gbVar = this.f347888a;
        if (!z16) {
            gbVar.V3(composingPanel.b());
        } else {
            if (!stack.f438117b.isEmpty()) {
                return;
            }
            gbVar.V3(new ao0.e0(false));
        }
    }
}
