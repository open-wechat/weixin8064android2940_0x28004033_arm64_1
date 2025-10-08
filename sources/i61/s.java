package i61;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class s extends q0 {
    public static final int CTRL_INDEX = 516;
    public static final String NAME = "joinVoIPChat";

    /* renamed from: i */
    public final c1 f267263i = new c1();

    /* renamed from: m */
    public final d1 f267264m = new d1();

    /* renamed from: n */
    public final g1 f267265n = new g1();

    /* renamed from: o */
    public final e1 f267266o = new e1();

    /* renamed from: p */
    public final f1 f267267p = new f1();

    /* renamed from: q */
    public final a1 f267268q = new a1();

    /* renamed from: r */
    public final z0 f267269r = new z0();

    /* renamed from: s */
    public r11.f f267270s = null;

    /* renamed from: t */
    public final k1 f267271t = new k1();

    /* renamed from: u */
    public volatile boolean f267272u = false;

    /* renamed from: v */
    public String f267273v = "";

    /* renamed from: w */
    public long f267274w = -1;

    /* renamed from: x */
    public int f267275x = 0;

    /* renamed from: y */
    public boolean f267276y = false;

    public s() {
        ib1.e.a(NAME);
    }

    @Override // i61.q0
    public void F(com.tencent.mm.plugin.appbrand.service.c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        if (jSONObject == null) {
            String str = TextUtils.isEmpty("fail:data is null or nil") ? "fail:jsapi invalid request data" : "fail:data is null or nil";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
            return;
        }
        b41.c cVarR3 = b41.e.f11854e.R3(b41.d.f11850g, new j(this, c0Var));
        if (cVarR3 instanceof b41.a) {
            m2.e("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "can not join voip chat now, message:%s", ((b41.a) cVarR3).f11845a);
            HashMap map = new HashMap();
            C(map, D(-10086, -7));
            String str3 = String.format("fail: %d, %d, can not join voip chat now", -10086, -7);
            String str4 = str3 != null ? str3 : null;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 1107001);
            c0Var.a(i16, t(str4, map));
            return;
        }
        this.f267273v = c0Var.getAppId();
        I(c0Var);
        WeakReference weakReference = new WeakReference(c0Var);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        o2Var.L1 = new k(this, weakReference);
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: appId:" + c0Var.getAppId() + ", params:" + jSONObject.toString(), null);
        no1.b bVarG = G(c0Var, jSONObject);
        if (bVarG == null) {
            String str6 = TextUtils.isEmpty("fail: param error!") ? "fail:jsapi invalid request data" : "fail: param error!";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, u(str6, jSONObject3));
            this.f267276y = false;
            return;
        }
        this.f267275x = 0;
        this.f267274w = SystemClock.elapsedRealtime();
        bVarG.f312969c = "wx766655dab8fe851b";
        j1 j1VarB = j1.b();
        p5 p5Var = this.f267259g;
        int i17 = this.f267260h;
        j1VarB.f267225a = p5Var;
        j1VarB.f267226b = i17;
        m2.j("MicroMsg.OpenVoice.OpenVoiceCapsuleBarBlinkManager", "init, roomType:%d", Integer.valueOf(i17));
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        l lVar = new l(this, bVarG, c0Var, i16);
        m mVar = new m(this, c0Var, bVarG);
        n nVar = new n(this, c0Var);
        o oVar = new o(this, c0Var);
        p pVar = new p(this, c0Var);
        q qVar = new q(this, c0Var);
        r rVar = new r(this, c0Var);
        m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: trigger join room. %s, %s, %s, %d, %s", bVarG.f312968b, bVarG.f312970d, bVarG.f312972f, Integer.valueOf(bVarG.f312973g), bVarG.f312971e);
        o2Var.m(new y1(o2Var, bVarG, lVar, mVar, nVar, oVar, pVar, qVar, rVar));
        m2.j("MicroMsg.OpenVoice.JsApiCloudVoiceJoinVoIPChat", "hy: JsApiCloudVoiceJoinVoIPChat callbackId:" + i16, null);
    }

    public Map H(ArrayList arrayList) {
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        if (!x8.L0(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((no1.c) it.next()).f312987b);
            }
        }
        map.put("openIdList", arrayList2);
        return map;
    }

    public void I(com.tencent.mm.plugin.appbrand.service.c0 c0Var) {
        if (this.f267270s == null) {
            this.f267270s = new i(this, c0Var);
        }
        if (c0Var.I0() == null || c0Var.I0().M == null) {
            return;
        }
        c0Var.I0().M.a(this.f267270s);
    }
}
