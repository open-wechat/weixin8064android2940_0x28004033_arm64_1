package df;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e implements af.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210877a;

    public e(b bVar) {
        this.f210877a = bVar;
    }

    @Override // af.t
    public String e() {
        m2.j(this.f210877a.w(), "getPosterPath, posterPath: " + this.f210877a.V, null);
        return this.f210877a.V;
    }

    @Override // af.t
    public String getTitle() {
        m2.j(this.f210877a.w(), "getTitle, title: " + this.f210877a.U, null);
        return this.f210877a.U;
    }
}
