package m11;

import com.tencent.mm.modelbase.o;
import e65.u;
import h65.j;
import wq4.xi3;
import wq4.yi3;

/* loaded from: classes8.dex */
public class b implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e65.b f301949a;

    /* renamed from: b */
    public final /* synthetic */ boolean f301950b;

    /* renamed from: c */
    public final /* synthetic */ int f301951c;

    public b(e eVar, e65.b bVar, boolean z16, int i16) {
        this.f301949a = bVar;
        this.f301950b = z16;
        this.f301951c = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (ha1.a.b(fVar)) {
            o oVar = (o) fVar.f66524e.getReqResp();
            return j.c((xi3) oVar.f66620a.f66594a, (yi3) oVar.f66621b.f66604a);
        }
        Boolean bool = Boolean.FALSE;
        this.f301949a.c(bool);
        u.b().a(bool);
        o11.f.INSTANCE.b(this.f301951c, this.f301950b ? 50 : 49);
        return null;
    }
}
