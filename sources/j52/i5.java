package j52;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import wq4.gn1;

/* loaded from: classes.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m5 f277050d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(m5 m5Var) {
        super(1);
        this.f277050d = m5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m5 m5Var = this.f277050d;
        FinderRefreshLayout finderRefreshLayout = m5Var.f277113d;
        if (finderRefreshLayout == null) {
            kotlin.jvm.internal.o.o("refreshLayout");
            throw null;
        }
        finderRefreshLayout.f(zBooleanValue);
        gn1 gn1Var = m5Var.f277118i;
        int integer = gn1Var != null ? gn1Var.getInteger(4) : -1;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSelfLotteryHistoryResultUIC", "continueFlag: " + integer, null);
        if (integer == 0) {
            FinderRefreshLayout finderRefreshLayout2 = m5Var.f277113d;
            if (finderRefreshLayout2 == null) {
                kotlin.jvm.internal.o.o("refreshLayout");
                throw null;
            }
            finderRefreshLayout2.setEnableLoadMode(false);
        }
        return oh5.f0.f319900a;
    }
}
