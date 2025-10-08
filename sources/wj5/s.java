package wj5;

/* loaded from: classes14.dex */
public final class s implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti5.g f392531d;

    public s(ti5.g gVar) {
        this.f392531d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.d dVar = (ti5.d) obj;
        boolean z16 = false;
        if (!ti5.f0.e(dVar.getVisibility())) {
            ti5.g gVar = this.f392531d;
            if (gVar == null) {
                ti5.f0.a(3);
                throw null;
            }
            if (ti5.f0.c(ti5.f0.f364876l, dVar, gVar, false) == null) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
