package dz0;

/* loaded from: classes.dex */
public final class u5 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f217429a;

    public u5(di5.l lVar) {
        this.f217429a = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        di5.l lVar = this.f217429a;
        if (i16 == 0 && fVar.f66521b == 0) {
            lVar.invoke(Boolean.TRUE);
        } else {
            lVar.invoke(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
