package qb2;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes.dex */
public final class h3 implements af4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f334431a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f334432b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f334433c;

    public h3(e4 e4Var, FragmentActivity fragmentActivity, di5.l lVar) {
        this.f334431a = e4Var;
        this.f334432b = fragmentActivity;
        this.f334433c = lVar;
    }

    @Override // af4.o
    public void a(int i16, int i17, String str) {
        this.f334433c.invoke(Boolean.FALSE);
    }

    @Override // af4.o
    public void onSuccess(Object obj) {
        this.f334431a.getClass();
        FragmentActivity context = this.f334432b;
        kotlin.jvm.internal.o.g(context, "context");
        af4.h hVarE = ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).e(context, true);
        di5.l lVar = this.f334433c;
        if (hVarE != null) {
            ((ef4.p1) hVarE).f221061d = new g3(lVar);
        } else {
            lVar.invoke(Boolean.TRUE);
        }
    }
}
