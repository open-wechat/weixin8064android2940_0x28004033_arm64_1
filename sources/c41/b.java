package c41;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.s;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.jsruntime.c0;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import nt0.i2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f19487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f19488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f19489f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JSONObject f19490g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f19491h;

    public b(d dVar, t tVar, c0 c0Var, n nVar, JSONObject jSONObject) {
        this.f19491h = dVar;
        this.f19487d = tVar;
        this.f19488e = c0Var;
        this.f19489f = nVar;
        this.f19490g = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String str;
        boolean zC;
        n nVar;
        String str2;
        int i16;
        View view;
        int i17;
        int i18;
        String str3;
        d dVar;
        n nVar2;
        String str4;
        int i19;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String str5;
        JSONObject jSONObject = this.f19490g;
        d dVar2 = this.f19491h;
        String strK = dVar2.k();
        t tVar = this.f19487d;
        if (!tVar.c(strK, this.f19488e)) {
            m2.s("MicroMsg.BaseInsertViewJsApi", "fail, component is not running", null);
            return;
        }
        s customViewContainer = tVar.getCustomViewContainer();
        n nVar3 = this.f19489f;
        if (customViewContainer == null) {
            m2.s("MicroMsg.BaseInsertViewJsApi", "fail, component custom view container is null", null);
            str5 = TextUtils.isEmpty("fail:insert view failed") ? "fail:internal error" : "fail:insert view failed";
            String str6 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            nVar3.a(dVar2.u(str5, jSONObject2));
            return;
        }
        try {
            int iH = dVar2.H(jSONObject);
            View viewL = dVar2.L(tVar, jSONObject, iH);
            if (viewL == null) {
                m2.s("MicroMsg.BaseInsertViewJsApi", "inflate view return null.", null);
                str5 = TextUtils.isEmpty("fail:inflate view failed") ? "fail:internal error" : "fail:inflate view failed";
                String str7 = z.f182616a;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("errno", 4);
                } catch (Exception e17) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                }
                nVar3.a(dVar2.u(str5, jSONObject3));
                return;
            }
            boolean zOptBoolean = jSONObject.optBoolean("independent", false);
            if ((viewL instanceof CoverViewContainer) && jSONObject.has("draggable")) {
                boolean zOptBoolean2 = jSONObject.optBoolean("draggable", false);
                CoverViewContainer coverViewContainer = (CoverViewContainer) viewL;
                str = "fail:internal error";
                String strE = ys4.c.e(jSONObject, "data");
                coverViewContainer.f75912o = zOptBoolean2;
                coverViewContainer.f75914q = iH;
                HashMap map = CoverViewContainer.C;
                if (zOptBoolean2) {
                    coverViewContainer.f75913p = strE;
                    map.put(Integer.valueOf(iH), coverViewContainer);
                } else {
                    map.remove(Integer.valueOf(iH));
                }
                coverViewContainer.setDragConfig(jSONObject.optString("dragConfig"));
            } else {
                str = "fail:internal error";
            }
            if (((ba) tVar.q(zOptBoolean)).p(iH) != null) {
                m2.s("MicroMsg.BaseInsertViewJsApi", "insert view(%d) failed, it has been inserted before.", Integer.valueOf(iH));
                String str8 = TextUtils.isEmpty("fail:the view has already exist") ? str : "fail:the view has already exist";
                String str9 = z.f182616a;
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("errno", 4);
                } catch (Exception e18) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                }
                nVar3.a(dVar2.u(str8, jSONObject4));
                return;
            }
            nVar3.f19509c = viewL;
            int iOptInt = jSONObject.optInt("parentId", 0);
            try {
                float[] fArrF = dVar2.F(jSONObject);
                try {
                    i19 = jSONObject.getBoolean("hide") ? 4 : 0;
                } catch (JSONException unused) {
                    i19 = -1;
                }
                try {
                    boolValueOf = Boolean.valueOf(jSONObject.getBoolean("fixed"));
                } catch (JSONException unused2) {
                    boolValueOf = null;
                }
                try {
                    boolValueOf2 = Boolean.valueOf(jSONObject.getBoolean("fullscreen"));
                } catch (JSONException unused3) {
                    boolValueOf2 = null;
                }
                Boolean boolG = dVar2.G(jSONObject);
                zC = tVar.q(zOptBoolean).c(viewL, iH, iOptInt, fArrF, i19, boolValueOf != null && boolValueOf.booleanValue(), boolValueOf2 != null && boolValueOf2.booleanValue(), boolG != null && boolG.booleanValue());
            } catch (JSONException e19) {
                m2.e("MicroMsg.BaseInsertViewJsApi", "parse position error. Exception :%s", e19);
                zC = false;
            }
            boolean zM = dVar2.M();
            if (zC) {
                if (dVar2.I()) {
                    i2 i2VarB = tVar.q(zOptBoolean).b(iH, true);
                    nVar = nVar3;
                    str2 = "errno";
                    i16 = 0;
                    i2VarB.j("disableScroll", jSONObject.optBoolean("disableScroll", false));
                    i2VarB.j("enableLongClick", dVar2.J());
                    i2VarB.k("data", ys4.c.e(jSONObject, "data"));
                    if (jSONObject.optBoolean("gesture", false)) {
                        viewL.setOnTouchListener(new w71.l(tVar, i2VarB));
                    }
                } else {
                    nVar = nVar3;
                    str2 = "errno";
                    i16 = 0;
                }
                if (zM) {
                    this.f19491h.O(this.f19487d, iH, viewL, this.f19490g, this.f19489f);
                } else {
                    dVar2.N(tVar, iH, viewL, jSONObject);
                }
            } else {
                nVar = nVar3;
                str2 = "errno";
                i16 = 0;
            }
            i2 i2VarB2 = tVar.q(zOptBoolean).b(iH, true);
            if (((w) i2VarB2.c("baseViewDestroyListener", null)) == null) {
                view = viewL;
                i17 = iH;
                i18 = i16;
                nVar2 = nVar;
                dVar = dVar2;
                str4 = str2;
                str3 = "makeReturnJson with JSONObject, put errno, e=%s";
                c cVar = new c(dVar2, tVar, zOptBoolean, i17, i2VarB2);
                i2VarB2.i("baseViewDestroyListener", cVar);
                tVar.f(cVar);
            } else {
                view = viewL;
                i17 = iH;
                i18 = i16;
                str3 = "makeReturnJson with JSONObject, put errno, e=%s";
                dVar = dVar2;
                nVar2 = nVar;
                str4 = str2;
            }
            m2.j("MicroMsg.BaseInsertViewJsApi", "insert view(parentId : %s, viewId : %s, view : %s, r : %s)", Integer.valueOf(iOptInt), Integer.valueOf(i17), Integer.valueOf(view.hashCode()), Boolean.valueOf(zC));
            if (zM) {
                return;
            }
            if (zC) {
                String str10 = TextUtils.isEmpty(null) ? "ok" : null;
                if (str10 == null) {
                    str10 = "";
                }
                String str11 = z.f182616a;
                JSONObject jSONObject5 = new JSONObject();
                try {
                    jSONObject5.put(str4, i18);
                } catch (Exception e26) {
                    m2.e("MicroMsg.AppBrandJsApi", str3, e26);
                }
                nVar2.a(dVar.u(str10, jSONObject5));
                return;
            }
            d dVar3 = dVar;
            n nVar4 = nVar2;
            String str12 = str3;
            String str13 = TextUtils.isEmpty("fail:insert view fail") ? str : "fail:insert view fail";
            String str14 = z.f182616a;
            JSONObject jSONObject6 = new JSONObject();
            try {
                jSONObject6.put(str4, 4);
            } catch (Exception e27) {
                m2.e("MicroMsg.AppBrandJsApi", str12, e27);
            }
            nVar4.a(dVar3.u(str13, jSONObject6));
        } catch (JSONException unused4) {
            String str15 = TextUtils.isEmpty("fail:invalid view id") ? "fail:internal error" : "fail:invalid view id";
            String str16 = z.f182616a;
            JSONObject jSONObject7 = new JSONObject();
            try {
                jSONObject7.put("errno", 4);
            } catch (Exception e28) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e28);
            }
            nVar3.a(dVar2.u(str15, jSONObject7));
        }
    }
}
