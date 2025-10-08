package uk2;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.FinderLivePreWarmEndReportStruct;
import pp2.j9;

/* loaded from: classes3.dex */
public final class j2 {

    /* renamed from: a, reason: collision with root package name */
    public static final j2 f373767a = new j2();

    public final void a(tb2.e liveData, j11.w0 bundle, long j16, long j17) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(bundle, "bundle");
        if (((j9) bv4.n0.c(j9.class)) != null) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            e2 e2Var = e2.f373655a;
            boolean z16 = e2.f373656b;
            boolean z17 = e2.f373657c;
            String liveid = String.valueOf(((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getLong(0));
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            String finderid = np2.c.e(context2);
            String sessionid = String.valueOf(((zd2.v0) liveData.a(zd2.v0.class)).f444144f2);
            String str = bundle.f275952b;
            if (str == null) {
                str = "";
            }
            kotlin.jvm.internal.o.g(liveid, "liveid");
            kotlin.jvm.internal.o.g(finderid, "finderid");
            kotlin.jvm.internal.o.g(sessionid, "sessionid");
            FinderLivePreWarmEndReportStruct finderLivePreWarmEndReportStruct = new FinderLivePreWarmEndReportStruct();
            finderLivePreWarmEndReportStruct.f54466d = finderLivePreWarmEndReportStruct.b("appuin", str, true);
            finderLivePreWarmEndReportStruct.f54468f = 10;
            finderLivePreWarmEndReportStruct.f54467e = finderLivePreWarmEndReportStruct.b("appversion", "", true);
            finderLivePreWarmEndReportStruct.f54475m = z16 ? 1 : 0;
            finderLivePreWarmEndReportStruct.f54476n = z17 ? 1 : 0;
            finderLivePreWarmEndReportStruct.f54470h = finderLivePreWarmEndReportStruct.b("liveid", liveid, true);
            finderLivePreWarmEndReportStruct.f54471i = finderLivePreWarmEndReportStruct.b("finderid", finderid, true);
            finderLivePreWarmEndReportStruct.f54472j = finderLivePreWarmEndReportStruct.b("shopwindowid", "", true);
            finderLivePreWarmEndReportStruct.f54473k = finderLivePreWarmEndReportStruct.b("sessionid", sessionid, true);
            finderLivePreWarmEndReportStruct.f54474l = 0L;
            finderLivePreWarmEndReportStruct.f54469g = finderLivePreWarmEndReportStruct.b("networktype", String.valueOf(gg5.z.a(context)), true);
            finderLivePreWarmEndReportStruct.f54477o = j16;
            finderLivePreWarmEndReportStruct.f54478p = j17;
            finderLivePreWarmEndReportStruct.k();
        }
    }
}
