package fx4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.pluginsdk.model.app.s0;

/* loaded from: classes3.dex */
public class e implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ln.l f233997a;

    public e(g gVar, ln.l lVar) {
        this.f233997a = lVar;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.s0
    public void S(long j16, long j17, n1 n1Var) {
        ln.l lVar;
        ln.l lVar2 = this.f233997a;
        if (lVar2 != null) {
            lVar2.a(j16, j17, n1Var);
        }
        if (j16 < j17 || (lVar = this.f233997a) == null) {
            return;
        }
        lVar.b(0, "");
    }
}
