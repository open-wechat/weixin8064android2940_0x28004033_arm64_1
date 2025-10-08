package j52;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidClickStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastEidExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageInStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderBroadcastPageOutStruct;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f277097a = new m();

    public final String a(int i16, int i17, int i18) {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return i16 + '-' + i17 + '-' + i18 + '-' + wk5.i0.r(string, "-", "", false);
    }

    public final void b(String eid, String pagId) throws JSONException {
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(pagId, "pagId");
        FinderBroadcastEidClickStruct finderBroadcastEidClickStruct = new FinderBroadcastEidClickStruct();
        boolean z16 = x8.f182599a;
        finderBroadcastEidClickStruct.f53678d = System.currentTimeMillis();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        finderBroadcastEidClickStruct.u(np2.c.e(context));
        finderBroadcastEidClickStruct.p("");
        finderBroadcastEidClickStruct.B("");
        finderBroadcastEidClickStruct.y("");
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidClickStruct.w(strYa);
        finderBroadcastEidClickStruct.r(f277097a.a(3, 28, 65));
        yc2.m1 m1Var = yc2.m1.f434097d;
        finderBroadcastEidClickStruct.q("temp_6");
        finderBroadcastEidClickStruct.A("");
        finderBroadcastEidClickStruct.x("");
        finderBroadcastEidClickStruct.v("");
        finderBroadcastEidClickStruct.s(eid);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_id", pagId);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderBroadcastEidClickStruct.t(wk5.i0.r(string, ",", ";", false));
        finderBroadcastEidClickStruct.z("");
        finderBroadcastEidClickStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderChatRoomLiveReporter", "report23059 eid:" + eid + ", pagId:" + pagId, null);
    }

    public final void c(String pagId) throws JSONException {
        kotlin.jvm.internal.o.g(pagId, "pagId");
        FinderBroadcastPageInStruct finderBroadcastPageInStruct = new FinderBroadcastPageInStruct();
        yc2.m1 m1Var = yc2.m1.f434097d;
        finderBroadcastPageInStruct.p("temp_6");
        finderBroadcastPageInStruct.q(a(3, 28, 65));
        finderBroadcastPageInStruct.r(pagId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_finder_role", ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie() ? 1 : 0);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderBroadcastPageInStruct.s(wk5.i0.r(string, ",", ";", false));
        finderBroadcastPageInStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderChatRoomLiveReporter", "report22946 pagId:".concat(pagId), null);
    }

    public final void d(String pagId) throws JSONException {
        kotlin.jvm.internal.o.g(pagId, "pagId");
        FinderBroadcastPageOutStruct finderBroadcastPageOutStruct = new FinderBroadcastPageOutStruct();
        yc2.m1 m1Var = yc2.m1.f434097d;
        finderBroadcastPageOutStruct.p("temp_6");
        finderBroadcastPageOutStruct.q(a(3, 28, 65));
        finderBroadcastPageOutStruct.r(pagId);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_finder_role", ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie() ? 1 : 0);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderBroadcastPageOutStruct.s(wk5.i0.r(string, ",", ";", false));
        finderBroadcastPageOutStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderChatRoomLiveReporter", "report22947 pagId:".concat(pagId), null);
    }

    public final void e(String eid, String pagId) throws JSONException {
        kotlin.jvm.internal.o.g(eid, "eid");
        kotlin.jvm.internal.o.g(pagId, "pagId");
        FinderBroadcastEidExposeStruct finderBroadcastEidExposeStruct = new FinderBroadcastEidExposeStruct();
        boolean z16 = x8.f182599a;
        finderBroadcastEidExposeStruct.f53693d = System.currentTimeMillis();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        finderBroadcastEidExposeStruct.u(np2.c.e(context));
        finderBroadcastEidExposeStruct.p("");
        finderBroadcastEidExposeStruct.A("");
        finderBroadcastEidExposeStruct.y("");
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderBroadcastEidExposeStruct.w(strYa);
        finderBroadcastEidExposeStruct.r(f277097a.a(3, 28, 65));
        yc2.m1 m1Var = yc2.m1.f434097d;
        finderBroadcastEidExposeStruct.q("temp_6");
        finderBroadcastEidExposeStruct.f53701l = finderBroadcastEidExposeStruct.b("TabContextID", "", true);
        finderBroadcastEidExposeStruct.x("");
        finderBroadcastEidExposeStruct.v("");
        finderBroadcastEidExposeStruct.s(eid);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_id", pagId);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        finderBroadcastEidExposeStruct.t(wk5.i0.r(string, ",", ";", false));
        finderBroadcastEidExposeStruct.z("");
        finderBroadcastEidExposeStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderChatRoomLiveReporter", "report23057 eid:" + eid + ", pagId:" + pagId, null);
    }
}
