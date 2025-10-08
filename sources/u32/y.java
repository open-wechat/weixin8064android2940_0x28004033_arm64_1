package u32;

import com.tencent.mm.plugin.finder.feed.b7;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;

/* loaded from: classes2.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f369542d;

    /* renamed from: e */
    public final /* synthetic */ k0 f369543e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(c75.s0 s0Var, k0 k0Var) {
        super(1);
        this.f369542d = s0Var;
        this.f369543e = k0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        tn2.n nVar;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Object obj2 = this.f369542d.f20435i;
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FinderFeedComment");
        ((sf2.y0) obj2).f355672t = zBooleanValue;
        if (!zBooleanValue) {
            CommentDrawerContract.NPresenter nPresenter = this.f369543e.f369371e;
            b7 b7Var = nPresenter instanceof b7 ? (b7) nPresenter : null;
            if (b7Var != null && (nVar = b7Var.f100482o) != null) {
                nVar.s().y(false);
            }
        }
        return oh5.f0.f319900a;
    }
}
