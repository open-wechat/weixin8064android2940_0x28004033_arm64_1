package s72;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.FinderLiveUIComponentLoadingTimeStruct;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.pa;
import nt0.kc;
import pp2.k9;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class w0 extends u42.c implements u42.h {

    /* renamed from: e */
    public final String f353434e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f353434e = "LiveConvertExptReportController";
    }

    public final void M3(long j16, long j17, String componentExtra) {
        kotlin.jvm.internal.o.g(componentExtra, "componentExtra");
        u42.g gVar = this.f369882d;
        c75.s0 s0Var = gVar.f369890i;
        BaseFinderFeed baseFinderFeed = gVar.f369889h;
        if (s0Var == null || baseFinderFeed == null) {
            return;
        }
        pa paVar = (pa) bv4.n0.c(pa.class);
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k9 k9VarWc = ((dz0.d2) paVar).Wc(context);
        String strValueOf = String.valueOf(k9VarWc != null ? Integer.valueOf(((jz) k9VarWc).f126830m) : null);
        pa paVar2 = (pa) bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        k9 k9VarWc2 = ((dz0.d2) paVar2).Wc(context);
        String str = k9VarWc2 != null ? ((jz) k9VarWc2).f126832o : null;
        String strT = ah0.v.t(baseFinderFeed.getItemId());
        jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
        String strT2 = ah0.v.t(liveInfo != null ? liveInfo.getLong(0) : 0L);
        long jC = kc.c();
        b2 b2Var = (b2) A3(b2.class);
        long j18 = (jC - (b2Var != null ? b2Var.f352817t : 0L)) - j17;
        com.tencent.mm.sdk.platformtools.m2.j(this.f353434e, "reportUIExposeCostTime componentType:" + j16 + ", totalDelay:" + j17 + ", cost:" + j18 + ", componentExtra:" + componentExtra, null);
        FinderLiveUIComponentLoadingTimeStruct finderLiveUIComponentLoadingTimeStruct = new FinderLiveUIComponentLoadingTimeStruct();
        finderLiveUIComponentLoadingTimeStruct.f54567d = finderLiveUIComponentLoadingTimeStruct.b("CommentScene", strValueOf, true);
        finderLiveUIComponentLoadingTimeStruct.f54568e = finderLiveUIComponentLoadingTimeStruct.b("ContextID", str, true);
        finderLiveUIComponentLoadingTimeStruct.f54569f = finderLiveUIComponentLoadingTimeStruct.b("FeedID", strT, true);
        finderLiveUIComponentLoadingTimeStruct.f54570g = finderLiveUIComponentLoadingTimeStruct.b("LiveID", strT2, true);
        finderLiveUIComponentLoadingTimeStruct.f54571h = j16;
        finderLiveUIComponentLoadingTimeStruct.f54572i = j18;
        finderLiveUIComponentLoadingTimeStruct.f54573j = finderLiveUIComponentLoadingTimeStruct.b("ComponentExtra", componentExtra, true);
        finderLiveUIComponentLoadingTimeStruct.k();
    }
}
