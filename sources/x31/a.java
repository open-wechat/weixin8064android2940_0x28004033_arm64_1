package x31;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.wexnet.Options;
import com.tencent.mm.wexnet.SessionCreateResult;
import com.tencent.mm.wexnet.SessionKeeper;
import com.tencent.mm.wexnet.WeXNet;
import com.tencent.mm.wexnet.v;
import com.tencent.mm.wexnet.w;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import v01.m;

/* loaded from: classes6.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f419769d;

    /* renamed from: e */
    public final /* synthetic */ int f419770e;

    /* renamed from: f */
    public final /* synthetic */ b f419771f;

    /* renamed from: g */
    public final /* synthetic */ String f419772g;

    /* renamed from: h */
    public final /* synthetic */ int f419773h;

    /* renamed from: i */
    public final /* synthetic */ r6 f419774i;

    /* renamed from: m */
    public final /* synthetic */ boolean f419775m;

    /* renamed from: n */
    public final /* synthetic */ boolean f419776n;

    /* renamed from: o */
    public final /* synthetic */ boolean f419777o;

    /* renamed from: p */
    public final /* synthetic */ int f419778p;

    /* renamed from: q */
    public final /* synthetic */ HashMap f419779q;

    /* renamed from: r */
    public final /* synthetic */ HashMap f419780r;

    /* renamed from: s */
    public final /* synthetic */ boolean f419781s;

    public a(l lVar, int i16, b bVar, String str, int i17, r6 r6Var, boolean z16, boolean z17, boolean z18, int i18, HashMap map, HashMap map2, boolean z19) {
        this.f419769d = lVar;
        this.f419770e = i16;
        this.f419771f = bVar;
        this.f419772g = str;
        this.f419773h = i17;
        this.f419774i = r6Var;
        this.f419775m = z16;
        this.f419776n = z17;
        this.f419777o = z18;
        this.f419778p = i18;
        this.f419779q = map;
        this.f419780r = map2;
        this.f419781s = z19;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        int i16;
        long j16 = 1000;
        int iNanoTime = (int) (System.nanoTime() / j16);
        try {
            r6 r6Var = this.f419774i;
            String str2 = this.f419772g;
            boolean z16 = this.f419775m;
            boolean z17 = this.f419776n;
            boolean z18 = this.f419777o;
            int i17 = this.f419778p;
            HashMap map = this.f419779q;
            HashMap map2 = this.f419780r;
            boolean z19 = this.f419781s;
            long jCurrentTimeMillis = System.currentTimeMillis();
            WeXNet.Companion companion = WeXNet.INSTANCE;
            String strT = r6Var.t();
            o.f(strT, "getPath(...)");
            Options options = new Options(1, str2, z16, z17, z18, i17, map, map2, z19, v.f201001a.c());
            companion.getClass();
            companion.a();
            SessionCreateResult sessionCreateResultCreateSession = WeXNet.createSession(strT, options);
            m2.j("MicroMsg.JsApiCreateInferenceSession", "tryCreateSession cost[" + (System.currentTimeMillis() - jCurrentTimeMillis) + ']', null);
            this.f419771f.C(this.f419772g);
            m mVar = (m) n0.c(m.class);
            if (mVar == null) {
                m2.s("MicroMsg.JsApiCreateInferenceSession", "AppBrandXNetSessionMgr is null", null);
                l lVar = this.f419769d;
                int i18 = this.f419770e;
                b bVar = this.f419771f;
                bVar.getClass();
                str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                if (str == null) {
                    str = "";
                }
                String str3 = z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 4);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                lVar.a(i18, bVar.u(str, jSONObject));
                return;
            }
            String appId = this.f419769d.getAppId();
            o.f(appId, "getAppId(...)");
            SessionKeeper sessionPtr = sessionCreateResultCreateSession.getSessionKeeper();
            h11.a aVar = (h11.a) mVar;
            synchronized (aVar) {
                o.g(sessionPtr, "sessionPtr");
                i16 = aVar.f257960d;
                aVar.f257960d = i16 + 1;
                aVar.f257961e.put(Integer.valueOf(i16), sessionPtr);
                aVar.f257962f.put(Integer.valueOf(i16), appId);
            }
            int i19 = 0;
            if (sessionCreateResultCreateSession.getSuccess()) {
                l lVar2 = this.f419769d;
                int i26 = this.f419770e;
                b bVar2 = this.f419771f;
                HashMap map3 = new HashMap();
                map3.put("sessionId", "" + i16);
                bVar2.getClass();
                String str4 = z.f182616a;
                map3.put("errno", 0);
                lVar2.a(i26, bVar2.t("ok", map3));
                m2.j("MicroMsg.JsApiCreateInferenceSession", "createInferenceSession invoke cost[" + ((((int) (System.nanoTime() / j16)) - iNanoTime) + this.f419773h) + ']', null);
                return;
            }
            String string = "";
            long[] codes = sessionCreateResultCreateSession.getCodes();
            int length = codes.length;
            int i27 = 0;
            while (i19 < length) {
                long j17 = codes[i19];
                int i28 = i27 + 1;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string);
                sb6.append(j17);
                sb6.append(':');
                sb6.append(sessionCreateResultCreateSession.getDesc().length > i27 ? sessionCreateResultCreateSession.getDesc()[i27] : "");
                sb6.append('\n');
                string = sb6.toString();
                i19++;
                i27 = i28;
            }
            l lVar3 = this.f419769d;
            int i29 = this.f419770e;
            b bVar3 = this.f419771f;
            String str5 = String.format("fail:create session fail : %s", Arrays.copyOf(new Object[]{string}, 1));
            o.f(str5, "format(...)");
            bVar3.getClass();
            str = TextUtils.isEmpty(null) ? str5 : null;
            if (str == null) {
                str = "";
            }
            String str6 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 2004001);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            lVar3.a(i29, bVar3.u(str, jSONObject2));
        } catch (w unused) {
            l lVar4 = this.f419769d;
            int i36 = this.f419770e;
            b bVar4 = this.f419771f;
            bVar4.getClass();
            str = TextUtils.isEmpty(null) ? "fail:environment not ready" : null;
            if (str == null) {
                str = "";
            }
            String str7 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 2004010);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            lVar4.a(i36, bVar4.u(str, jSONObject3));
        }
    }
}
