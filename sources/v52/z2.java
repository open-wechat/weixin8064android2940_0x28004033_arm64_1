package v52;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.FinderFeedDataStruct;
import com.tencent.mm.autogen.mmdata.rpt.LiveAudienceCommodityLogStruct;

/* loaded from: classes3.dex */
public final class z2 {

    /* renamed from: a */
    public static final z2 f378770a = new z2();

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String eventName, String params) {
        kotlin.jvm.internal.o.g(eventName, "eventName");
        kotlin.jvm.internal.o.g(params, "params");
        LiveAudienceCommodityLogStruct liveAudienceCommodityLogStruct = new LiveAudienceCommodityLogStruct();
        liveAudienceCommodityLogStruct.p(eventName);
        liveAudienceCommodityLogStruct.q(wk5.i0.r(params, ",", ";", false));
        liveAudienceCommodityLogStruct.k();
        if (!(liveAudienceCommodityLogStruct instanceof FinderFeedDataStruct)) {
            StringBuilder sb6 = new StringBuilder("report");
            sb6.append(liveAudienceCommodityLogStruct.g());
            sb6.append(' ');
            String strN = liveAudienceCommodityLogStruct.n();
            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
            sb6.append(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
            com.tencent.mm.sdk.platformtools.m2.j("FinderShopWindowShareUtil", sb6.toString(), null);
            return;
        }
        FinderFeedDataStruct finderFeedDataStruct = (FinderFeedDataStruct) liveAudienceCommodityLogStruct;
        String str = finderFeedDataStruct.f53943k;
        try {
            FinderFeedDataStruct finderFeedDataStruct2 = (FinderFeedDataStruct) liveAudienceCommodityLogStruct;
            String str2 = ((FinderFeedDataStruct) liveAudienceCommodityLogStruct).f53943k;
            finderFeedDataStruct2.p(!(str2 == null || str2.length() == 0) ? "..." : str);
            String strN2 = liveAudienceCommodityLogStruct.n();
            kotlin.jvm.internal.o.f(strN2, "toShowString(...)");
            com.tencent.mm.sdk.platformtools.m2.j("FinderShopWindowShareUtil", "report18054 ".concat(wk5.i0.r(strN2, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
        } finally {
            finderFeedDataStruct.p(str);
        }
    }
}
