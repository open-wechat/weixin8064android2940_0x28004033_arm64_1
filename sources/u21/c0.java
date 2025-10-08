package u21;

/* loaded from: classes8.dex */
public class c0 implements tn5.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v21.a f369116d;

    public c0(i0 i0Var, v21.a aVar) {
        this.f369116d = aVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        Throwable th6 = (Throwable) obj;
        if (th6 != null && th6.getMessage() != null) {
            int i16 = i0.f369134h;
            r21.b.a("i0", "sendTcpCustom fail: " + th6.getMessage());
        }
        v21.a aVar = this.f369116d;
        if (aVar != null) {
            aVar.a(null);
        }
    }
}
