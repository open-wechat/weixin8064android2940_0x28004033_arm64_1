package wa2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class e implements oj0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f390122a;

    public e(i iVar) {
        this.f390122a = iVar;
    }

    @Override // oj0.c
    public void a(sj0.a aVar, mj0.n nVar, rj0.e eVar) {
        String tag = this.f390122a.getTAG();
        StringBuilder sb6 = new StringBuilder("onImageLoadFinish url: ");
        sb6.append(aVar);
        sb6.append(" from ");
        sb6.append(eVar != null ? Integer.valueOf(eVar.f346456a) : null);
        m2.j(tag, sb6.toString(), null);
    }

    @Override // oj0.c
    public void b(sj0.a aVar, mj0.n nVar) {
        m2.j(this.f390122a.getTAG(), "onImageLoadStart url: " + aVar, null);
    }
}
