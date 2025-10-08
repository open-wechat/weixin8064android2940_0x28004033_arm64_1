package kq;

/* loaded from: classes10.dex */
public final class u implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f293539a;

    public u(v vVar) {
        this.f293539a = vVar;
    }

    @Override // kq.i
    public final void onResult(int i16, String str) {
        v vVar = this.f293539a;
        if (i16 == 0) {
            vVar.d(new t(vVar));
        } else {
            vVar.a(i16, null);
        }
    }
}
