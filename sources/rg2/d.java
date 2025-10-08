package rg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.FinderLiveSquareNewEntranceUI;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.jp1;
import x52.nl;
import yc2.r4;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f345683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSquareNewEntranceUI f345684e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(kotlin.jvm.internal.g0 g0Var, FinderLiveSquareNewEntranceUI finderLiveSquareNewEntranceUI) {
        super(1);
        this.f345683d = g0Var;
        this.f345684e = finderLiveSquareNewEntranceUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject feedObject;
        jp1 liveInfo;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareNewEntranceUI", "checkRedDotEnterLive: enter live failed, errCode=" + ((Number) obj).intValue(), null);
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.N0).getValue()).p()).intValue() == 1) {
            FinderItem finderItemH = cl2.k.f24702a.h(this.f345683d.f292780d);
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c), null, null, new c((finderItemH == null || (feedObject = finderItemH.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0), null), 3, null);
        }
        r4 r4Var = r4.f434488a;
        ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
        String str = ex1.a.f224471n;
        if (str == null) {
            str = "";
        }
        r4Var.f(str);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Md(this.f345684e, true);
        return oh5.f0.f319900a;
    }
}
