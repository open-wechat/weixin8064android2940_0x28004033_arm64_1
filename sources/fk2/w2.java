package fk2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.finder_page_exposeStruct;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import nt0.kc;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes4.dex */
public final class w2 {

    /* renamed from: a, reason: collision with root package name */
    public static final w2 f230675a = new w2();

    public final void a(Context context, JSONObject udfKv, boolean z16, long j16, long j17, al2 al2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(udfKv, "udfKv");
        if (al2Var == null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2Var = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        }
        finder_page_exposeStruct finder_page_exposestruct = new finder_page_exposeStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finder_page_exposestruct.f60200d = finder_page_exposestruct.b("sessionid", strYa, true);
        String string = al2Var.getString(1);
        if (string == null) {
            string = "";
        }
        finder_page_exposestruct.f60201e = finder_page_exposestruct.b("findercontextid", string, true);
        String string2 = al2Var.getString(2);
        finder_page_exposestruct.f60207k = finder_page_exposestruct.b("clicktabcontextid", string2 != null ? string2 : "", true);
        finder_page_exposestruct.f60208l = finder_page_exposestruct.b("ref_commentscene", String.valueOf(al2Var.getInteger(7)), true);
        finder_page_exposestruct.f60202f = finder_page_exposestruct.b("commentscene", "59", true);
        String string3 = udfKv.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        finder_page_exposestruct.f60206j = finder_page_exposestruct.b("udf_kv", wk5.i0.r(string3, ",", ";", false), true);
        finder_page_exposestruct.f60203g = !z16 ? 1 : 0;
        if (j17 != -1) {
            finder_page_exposestruct.f60204h = finder_page_exposestruct.b("event_time", String.valueOf(j17), true);
        } else {
            finder_page_exposestruct.f60204h = finder_page_exposestruct.b("event_time", String.valueOf(kc.c()), true);
        }
        finder_page_exposestruct.f60209m = j16;
        finder_page_exposestruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("report21874", "\u4e0b\u9762\u662f\u6211\u672c\u6b21\u505a\u7684\u4e0a\u62a5", null);
        ((f3) bv4.n0.c(f3.class)).Dg(finder_page_exposestruct);
    }
}
