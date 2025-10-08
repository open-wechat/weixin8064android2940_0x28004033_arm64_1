package fx4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.v0;

/* loaded from: classes3.dex */
public class c implements v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ln.l f233995d;

    public c(g gVar, ln.l lVar) {
        this.f233995d = lVar;
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        ln.l lVar;
        ln.l lVar2 = this.f233995d;
        if (lVar2 != null) {
            lVar2.a(j16, j17, n1Var);
        }
        if (j16 < j17 || (lVar = this.f233995d) == null) {
            return;
        }
        lVar.b(0, "");
    }
}
