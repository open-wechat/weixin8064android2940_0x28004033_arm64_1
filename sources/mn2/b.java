package mn2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class b implements xu0.d {

    /* renamed from: a */
    public final /* synthetic */ j f305951a;

    public b(j jVar) {
        this.f305951a = jVar;
    }

    @Override // xu0.d
    public final void a(boolean z16, Object[] objArr) {
        if (z16) {
            j jVar = this.f305951a;
            jVar.d();
            m2.j(jVar.f305969c, "init download first thumb succ", null);
        }
    }
}
