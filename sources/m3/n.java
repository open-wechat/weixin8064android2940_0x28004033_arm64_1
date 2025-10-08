package m3;

/* loaded from: classes14.dex */
public class n extends j {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ o f302103n;

    public n(o oVar) {
        this.f302103n = oVar;
    }

    @Override // m3.j
    public String f() {
        k kVar = (k) this.f302103n.f302104d.get();
        if (kVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + kVar.f302099a + "]";
    }
}
