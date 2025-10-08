package qb2;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes.dex */
public final class z3 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f335184a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f335185b;

    public z3(FragmentActivity fragmentActivity, di5.l lVar) {
        this.f335184a = fragmentActivity;
        this.f335185b = lVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        this.f335185b.invoke(Boolean.FALSE);
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        af4.h hVarE = ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).e(this.f335184a, true);
        di5.l lVar = this.f335185b;
        if (hVarE != null) {
            ((ef4.p1) hVarE).f221061d = new y3(lVar);
        } else {
            lVar.invoke(Boolean.TRUE);
        }
    }
}
