package go3;

/* loaded from: classes9.dex */
public class e implements tb0.q0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xn3.y f254869a;

    public e(f fVar, xn3.y yVar) {
        this.f254869a = yVar;
    }

    @Override // tb0.q0
    public void onDismiss() {
    }

    @Override // tb0.q0
    public void onEnter() {
        xn3.y yVar = this.f254869a;
        if (yVar != null) {
            yVar.a("circle_search", "session");
        }
    }
}
