package u51;

import com.google.android.gms.common.Scopes;
import com.tencent.mm.autogen.events.AppBrandNetWorkReqHeaderReceivedEvent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.mf;
import com.tencent.mm.plugin.appbrand.jsapi.nf;
import com.tencent.mm.plugin.appbrand.jsapi.of;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.t3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import com.tencent.mm.plugin.appbrand.utils.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import ia1.n0;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o implements a81.h {

    /* renamed from: a */
    public boolean f370029a = false;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f370030b;

    /* renamed from: c */
    public final /* synthetic */ String f370031c;

    /* renamed from: d */
    public final /* synthetic */ boolean f370032d;

    /* renamed from: e */
    public final /* synthetic */ q f370033e;

    public o(q qVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str, boolean z16) {
        this.f370033e = qVar;
        this.f370030b = lVar;
        this.f370031c = str;
        this.f370032d = z16;
    }

    public void a(int i16, String str) {
        AppBrandRuntime runtime;
        n0 n0Var = q.f370034p;
        if (n0Var != null) {
            com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f370030b;
            String str2 = this.f370031c;
            ((nf) n0Var).getClass();
            r11.f fVar = (r11.f) ((HashMap) of.f77599a).get(str2);
            if (fVar != null && (runtime = ((com.tencent.mm.plugin.appbrand.jsapi.c0) lVar).getRuntime()) != null) {
                runtime.M.c(fVar);
            }
        }
        HashMap map = new HashMap();
        int iOrdinal = this.f370030b.getAppState().ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            map.put(TPReportKeys.PlayerStep.PLAYER_REASON, "interrupted");
        } else if (!x8.K0(str)) {
            map.put(TPReportKeys.PlayerStep.PLAYER_REASON, str);
        }
        map.put("code", Integer.valueOf(i16));
        map.put("socketTaskId", this.f370031c);
        map.put("state", "close");
        String string = new JSONObject(map).toString();
        p pVar = new p();
        pVar.p(this.f370030b);
        pVar.r(string);
        pVar.n(this.f370033e.f369994g.a(this.f370031c));
        this.f370033e.f369994g.b(this.f370031c);
    }

    public void b(String str) {
        this.f370033e.D(this.f370030b, this.f370031c, str);
    }

    public void c(String str) {
        if (this.f370029a) {
            m2.j("MicroMsg.JsApiCreateSocketTask", "onSocketError is true", null);
            return;
        }
        this.f370029a = true;
        HashMap map = new HashMap();
        String str2 = this.f370031c;
        map.put("socketTaskId", str2);
        map.put("state", "error");
        map.put("errMsg", str);
        String string = new JSONObject(map).toString();
        p pVar = new p();
        pVar.p(this.f370030b);
        pVar.r(string);
        q qVar = this.f370033e;
        pVar.n(qVar.f369994g.a(str2));
        qVar.f369994g.b(str2);
        if (qVar.f370037m || qVar.f370038n) {
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 2L, 1L, false);
        } else {
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(972L, 1L, 1L, false);
        }
    }

    public void d(String str) {
        HashMap map = new HashMap();
        map.put("data", v3.a(str));
        map.put("isBuffer", Boolean.FALSE);
        String str2 = this.f370031c;
        map.put("socketTaskId", str2);
        map.put("state", StateEvent.Name.MESSAGE);
        String string = new JSONObject(map).toString();
        p pVar = new p();
        pVar.p(this.f370030b);
        pVar.r(string);
        pVar.n(this.f370033e.f369994g.a(str2));
    }

    public void e(ByteBuffer byteBuffer) {
        HashMap map = new HashMap();
        String str = this.f370031c;
        map.put("socketTaskId", str);
        map.put("data", byteBuffer);
        map.put("isBuffer", Boolean.TRUE);
        map.put("state", StateEvent.Name.MESSAGE);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f370030b;
        t3 t3VarD = u3.d(lVar.getF139120e(), map, (s3) lVar.b(s3.class));
        if (t3VarD != t3.OK) {
            if (t3VarD == t3.FAIL_SIZE_EXCEED_LIMIT) {
                u3.b(lVar, p.NAME);
            }
        } else {
            String string = new JSONObject(map).toString();
            p pVar = new p();
            pVar.p(lVar);
            pVar.r(string);
            pVar.n(this.f370033e.f369994g.a(str));
        }
    }

    public void f(od1.g gVar, Map map) {
        n0 n0Var = q.f370034p;
        if (n0Var != null) {
            com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f370030b;
            String str = this.f370031c;
            q qVar = this.f370033e;
            nf nfVar = (nf) n0Var;
            nfVar.getClass();
            mf mfVar = new mf(nfVar, lVar, str, qVar);
            ((HashMap) of.f77599a).put(str, mfVar);
            ((com.tencent.mm.plugin.appbrand.jsapi.c0) lVar).getRuntime().M.a(mfVar);
        }
        HashMap map2 = new HashMap();
        map2.put("socketTaskId", this.f370031c);
        map2.put("state", "open");
        map2.put("header", q.C(this.f370033e, gVar));
        if (map != null && map.size() > 0 && this.f370032d) {
            map2.put(Scopes.PROFILE, map);
        }
        String string = new JSONObject(map2).toString();
        p pVar = new p();
        pVar.p(this.f370030b);
        pVar.r(string);
        pVar.n(this.f370033e.f369994g.a(this.f370031c));
    }

    public void g(od1.a aVar) {
        if (aVar == null || !((ia1.a) this.f370030b.b(ia1.a.class)).F) {
            return;
        }
        AppBrandNetWorkReqHeaderReceivedEvent appBrandNetWorkReqHeaderReceivedEvent = new AppBrandNetWorkReqHeaderReceivedEvent();
        dl.u uVar = appBrandNetWorkReqHeaderReceivedEvent.f51327g;
        uVar.f214190a = "socket";
        uVar.f214192c = q.C(this.f370033e, aVar);
        uVar.f214191b = this.f370031c;
        appBrandNetWorkReqHeaderReceivedEvent.e();
    }
}
