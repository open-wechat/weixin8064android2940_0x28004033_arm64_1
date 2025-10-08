package am2;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import pj0.u;

/* loaded from: classes2.dex */
public final class s implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ t f4471a;

    /* renamed from: b */
    public final /* synthetic */ o f4472b;

    public s(t tVar, o oVar) {
        this.f4471a = tVar;
        this.f4472b = oVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        o oVar = this.f4472b;
        t tVar = this.f4471a;
        if (i16 == 0 && fVar.f66521b == 0) {
            int likeCount = tVar.f4474d.getLikeCount();
            fm2.c cVar = tVar.f4474d;
            boolean z16 = cVar.D0().getLikeFlag() != 1 ? 0 : 1;
            boolean z17 = tVar.f4475e;
            if (z17) {
                cVar.D0().setLikeCount(cVar.getLikeCount() + (!z16));
            } else {
                cVar.D0().setLikeCount(cVar.getLikeCount() + (z16 != 0 ? -1 : 0));
            }
            cVar.D0().setLikeFlag(z17 ? 1 : 0);
            m2.j("Finder.LikeCommentAction", "CgiFinderLikeFeed end likeFlag: " + cVar.D0().getLikeFlag() + " likeCount " + cVar.getLikeCount() + ' ' + z16 + ' ' + likeCount, null);
            n.f4461f.c(tVar);
            u uVar = u.f327774f;
            p pVar = (p) oVar;
            pVar.getClass();
            q qVar = pVar.f4467a;
            qVar.f4469g = false;
            qVar.b(uVar);
        } else if (i16 == 4) {
            v.V(new r(tVar));
            u uVar2 = u.f327775g;
            p pVar2 = (p) oVar;
            pVar2.getClass();
            q qVar2 = pVar2.f4467a;
            qVar2.f4469g = false;
            qVar2.b(uVar2);
        } else {
            u uVar3 = u.f327775g;
            p pVar3 = (p) oVar;
            pVar3.getClass();
            q qVar3 = pVar3.f4467a;
            qVar3.f4469g = true;
            qVar3.b(uVar3);
        }
        return f0.f319900a;
    }
}
