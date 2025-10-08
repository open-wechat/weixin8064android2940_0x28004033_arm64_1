package xa3;

import wq4.lh4;

/* loaded from: classes9.dex */
public final class r implements xu0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lh4 f421958a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f421959b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f421960c;

    public r(lh4 lh4Var, String str, di5.l lVar) {
        this.f421958a = lh4Var;
        this.f421959b = str;
        this.f421960c = lVar;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) {
        if (z16) {
            this.f421958a.set(2, this.f421959b);
        }
        this.f421960c.invoke(Boolean.valueOf(z16));
    }
}
