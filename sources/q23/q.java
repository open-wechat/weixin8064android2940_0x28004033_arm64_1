package q23;

import vj.y6;

/* loaded from: classes8.dex */
public final class q implements y6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332639a;

    public q(b1 b1Var) {
        this.f332639a = b1Var;
    }

    @Override // vj.y6
    public String a() {
        return this.f332639a.f332557e;
    }

    @Override // vj.y6
    public void b() {
        this.f332639a.f332569t.startInspector(0);
    }

    @Override // vj.y6
    public void c(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f332639a.M("devtools:receive", msg);
    }

    @Override // vj.y6
    public String d() {
        return this.f332639a.f332557e;
    }

    @Override // vj.y6
    public void e(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f332639a.f332569t.sendInspectorMsg(0, msg);
    }

    @Override // vj.y6
    public String name() {
        return this.f332639a.f332557e;
    }

    @Override // vj.y6
    public void onClose() {
        this.f332639a.f332569t.stopInspector(0);
    }
}
