package pm;

import com.tencent.mm.R;
import tw4.e1;

/* loaded from: classes7.dex */
public final class j implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f328690a;

    public j(n nVar) {
        this.f328690a = nVar;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public final void a(int i16, int i17, String str, ns4.c cVar) {
        tl.a aVarB = tl.a.b(str);
        n nVar = this.f328690a;
        if (aVarB != null) {
            aVarB.c(nVar.f328694a, null, null);
        } else {
            e1.r(nVar.f328694a, nVar.c(R.string.f48166g24), nVar.c(R.string.f46545yv));
            nVar.f328699f.c1();
        }
    }
}
