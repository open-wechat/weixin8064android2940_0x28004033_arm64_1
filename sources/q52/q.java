package q52;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.d2;
import dz0.pa;
import kotlin.Result;

/* loaded from: classes2.dex */
public final class q implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ v f333248a;

    /* renamed from: b */
    public final /* synthetic */ FinderItem f333249b;

    /* renamed from: c */
    public final /* synthetic */ kotlinx.coroutines.q f333250c;

    public q(v vVar, FinderItem finderItem, kotlinx.coroutines.q qVar) {
        this.f333248a = vVar;
        this.f333249b = finderItem;
        this.f333250c = qVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("FinderModifyFeedHelper", "[doModFeedCgi] errType:" + fVar.f66520a + " errCode:" + fVar.f66521b + " errMsg:" + fVar.f66522c, null);
        int i16 = fVar.f66520a;
        kotlinx.coroutines.q qVar = this.f333250c;
        if (i16 == 0 && fVar.f66521b == 0) {
            this.f333248a.getClass();
            pa paVar = (pa) bv4.n0.c(pa.class);
            FinderItem finderItem = this.f333249b;
            ((d2) paVar).aa(finderItem.getId()).j().K(new s(finderItem));
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.TRUE, fVar.f66522c)));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new oh5.l(Boolean.FALSE, fVar.f66522c)));
        }
        return oh5.f0.f319900a;
    }
}
