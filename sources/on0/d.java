package on0;

/* loaded from: classes10.dex */
public class d implements rj.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f321072a;

    public d(f fVar) {
        this.f321072a = fVar;
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        f fVar = this.f321072a;
        rj.h hVar = fVar.f321077e;
        if (hVar != null) {
            hVar.a(obj, fVar.s(obj2), fVar.s(obj3));
        }
    }
}
