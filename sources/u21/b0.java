package u21;

/* loaded from: classes8.dex */
public class b0 implements tn5.b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s21.f f369113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v21.a f369114e;

    public b0(i0 i0Var, s21.f fVar, v21.a aVar) {
        this.f369113d = fVar;
        this.f369114e = aVar;
    }

    @Override // tn5.b
    public void call(Object obj) {
        w21.e eVar = (w21.e) obj;
        int i16 = i0.f369134h;
        r21.b.b("i0", "Send Tcp Custom:" + this.f369113d.b() + " response: code=" + eVar.f388634c);
        v21.a aVar = this.f369114e;
        if (aVar != null) {
            if (eVar.f388634c == 200) {
                aVar.b(eVar);
            } else {
                aVar.a(eVar);
            }
        }
    }
}
