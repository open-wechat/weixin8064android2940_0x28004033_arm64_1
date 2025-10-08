package fe2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.FinderLivePreWarmStartReportStruct;
import java.lang.ref.SoftReference;
import nt0.kc;
import pp2.j9;
import wq4.ao1;
import wq4.w62;
import zd2.c6;

/* loaded from: classes3.dex */
public final class o implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final SoftReference f228247d;

    /* renamed from: e, reason: collision with root package name */
    public final String f228248e;

    public o(SoftReference softReference, String tag) {
        kotlin.jvm.internal.o.g(tag, "tag");
        this.f228247d = softReference;
        this.f228248e = tag;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l5 l5Var;
        String string;
        w62 w62Var;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SoftReference softReference = this.f228247d;
        if (softReference != null && (l5Var = (l5) softReference.get()) != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f228248e, "prepare shopping:" + zBooleanValue + ",list empty:" + ((c6) l5Var.c(c6.class)).f443652o.f15864a.isEmpty(), null);
            if (zBooleanValue) {
                uk2.e2.f373655a.a(l5Var.f389186a);
                tb2.e liveData = l5Var.f389186a;
                AppCompatActivity context = l5Var.f389182b;
                kotlin.jvm.internal.o.g(context, "context");
                kotlin.jvm.internal.o.g(liveData, "liveData");
                if (((j9) bv4.n0.c(j9.class)) != null) {
                    Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    kotlin.jvm.internal.o.f(context2, "getContext(...)");
                    ao1 ao1Var = ((c6) liveData.a(c6.class)).f443651n;
                    if (ao1Var == null || (w62Var = (w62) ao1Var.getCustom(5)) == null || (string = w62Var.getString(0)) == null) {
                        string = "";
                    }
                    boolean z16 = uk2.e2.f373656b;
                    boolean z17 = uk2.e2.f373657c;
                    String liveid = String.valueOf(((zd2.x0) liveData.a(zd2.x0.class)).f444317q.getLong(0));
                    String finderid = np2.c.e(context);
                    String sessionid = String.valueOf(((zd2.v0) liveData.a(zd2.v0.class)).f444144f2);
                    kotlin.jvm.internal.o.g(liveid, "liveid");
                    kotlin.jvm.internal.o.g(finderid, "finderid");
                    kotlin.jvm.internal.o.g(sessionid, "sessionid");
                    FinderLivePreWarmStartReportStruct finderLivePreWarmStartReportStruct = new FinderLivePreWarmStartReportStruct();
                    finderLivePreWarmStartReportStruct.f54479d = finderLivePreWarmStartReportStruct.b("appuin", "", true);
                    finderLivePreWarmStartReportStruct.f54480e = 0L;
                    finderLivePreWarmStartReportStruct.f54481f = 10;
                    finderLivePreWarmStartReportStruct.f54483h = finderLivePreWarmStartReportStruct.b("prewarmpath", string, true);
                    finderLivePreWarmStartReportStruct.f54484i = z16 ? 1 : 0;
                    finderLivePreWarmStartReportStruct.f54485j = z17 ? 1 : 0;
                    finderLivePreWarmStartReportStruct.f54486k = finderLivePreWarmStartReportStruct.b("liveid", liveid, true);
                    finderLivePreWarmStartReportStruct.f54487l = finderLivePreWarmStartReportStruct.b("finderid", finderid, true);
                    finderLivePreWarmStartReportStruct.f54488m = finderLivePreWarmStartReportStruct.b("shopwindowid", "", true);
                    finderLivePreWarmStartReportStruct.f54489n = finderLivePreWarmStartReportStruct.b("sessionid", sessionid, true);
                    finderLivePreWarmStartReportStruct.f54482g = finderLivePreWarmStartReportStruct.b("networktype", String.valueOf(gg5.z.a(context2)), true);
                    finderLivePreWarmStartReportStruct.f54490o = kc.c();
                    finderLivePreWarmStartReportStruct.k();
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
