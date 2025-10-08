package b54;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class w implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w44.c f12723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f12724e;

    public w(w44.c cVar, di5.l lVar) {
        this.f12723d = cVar;
        this.f12724e = lVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        s1 s1VarD = j1.d();
        w44.c cVar = this.f12723d;
        cVar.getClass();
        s1VarD.r(4290, this);
        s1 s1VarD2 = j1.d();
        cVar.getClass();
        s1VarD2.s(4290, this);
        di5.l lVar = this.f12724e;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(i16 == 0 && i17 == 0));
        }
    }
}
