package rs1;

/* loaded from: classes9.dex */
public class i implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ns1.c f348944a;

    public i(ns1.c cVar) {
        this.f348944a = cVar;
    }

    @Override // rs1.j
    public void a(boolean z16) {
        if (z16) {
            ns1.b.c(4, this.f348944a);
        }
    }

    @Override // rs1.j
    public void b(boolean z16) {
        ns1.c cVar = this.f348944a;
        if (z16) {
            ns1.b.c(23, cVar);
        } else {
            ns1.b.c(22, cVar);
        }
    }
}
