package ki4;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public abstract class c0 implements gi4.g {

    /* renamed from: a, reason: collision with root package name */
    public final y f290356a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f290357b;

    /* renamed from: c, reason: collision with root package name */
    public final String f290358c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f290359d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f290360e;

    public c0(y session, boolean z16, String title, boolean z17) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(title, "title");
        this.f290356a = session;
        this.f290357b = z16;
        this.f290358c = title;
        this.f290359d = z17;
    }

    public final hi4.e a(hi4.f fVar) {
        return new hi4.e(this.f290356a.f229609a, null, "", 0, 3, fVar, 0L, c(), "", this.f290358c, 0, null, 0, 7242, null);
    }

    public abstract String c();

    public abstract boolean d();

    public abstract void e(boolean z16);

    @Override // gi4.g
    public void w() {
        this.f290356a.f229610b.d("setting-entry-" + this.f290358c + '-' + d(), a(hi4.f.f262024e));
    }
}
