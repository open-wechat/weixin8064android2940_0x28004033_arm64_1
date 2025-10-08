package k94;

import android.os.Build;
import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import dz0.w6;
import g94.m;
import h94.b0;
import h94.v;
import iw1.d0;
import iw1.e0;
import java.util.Iterator;
import java.util.LinkedList;
import l44.a0;
import mh4.e3;
import mh4.l2;
import o94.u;
import o94.z;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import r90.q3;
import tq4.lf;
import vn.q;
import wq4.fa6;
import wq4.kq2;
import wq4.nx6;
import wq4.ox6;
import wq4.t20;
import wq4.x96;

/* loaded from: classes9.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f287841d;

    /* renamed from: e, reason: collision with root package name */
    public final o f287842e;

    /* renamed from: f, reason: collision with root package name */
    public final x96 f287843f;

    /* renamed from: g, reason: collision with root package name */
    public final long f287844g;

    /* JADX WARN: Multi-variable type inference failed */
    public b(x96 x96Var, int i16) throws JSONException {
        fa6 fa6Var;
        String string;
        int iH;
        com.tencent.mm.protobuf.g byteString;
        String str = "";
        m2.j("MicroMsg.TopStory.NetSceneTopStory", "Create NetSceneTopStory Home channelId:%s, %s %s %s", Integer.valueOf(x96Var.f414141s), Integer.valueOf(i16), x96Var.f414138p, x96Var.f414130e);
        this.f287844g = System.currentTimeMillis();
        this.f287843f = x96Var;
        l lVar = new l();
        lVar.f66577d = 1943;
        lVar.f66576c = "/cgi-bin/mmsearch-bin/mmwebrecommend";
        lVar.f66574a = new nx6();
        lVar.f66575b = new ox6();
        o oVarA = lVar.a();
        this.f287842e = oVarA;
        nx6 nx6Var = (nx6) oVarA.f66620a.f66594a;
        nx6Var.f406109d = x96Var.f414132g;
        nx6Var.f406110e = o1.a(1);
        nx6Var.f406112g = x96Var.f414133h;
        nx6Var.f406113h = l2.i();
        nx6Var.f406114i = x96Var.f414134i;
        nx6Var.f406115m = x96Var.f414129d;
        LinkedList linkedList = nx6Var.f406118p;
        linkedList.addAll(x96Var.f414137o);
        nx6Var.f406121s = x96Var.f414141s;
        nx6Var.f406127y = i16;
        nx6Var.f406128z = x96Var.A;
        nx6Var.f406119q = x96Var.f414130e;
        String str2 = x96Var.B;
        str2 = x8.K0(str2) ? x96Var.C : str2;
        if (b0.m(x96Var.f414141s)) {
            fa6 fa6Var2 = ((m) ((v) n0.c(v.class))).aa().f236888a;
            if (fa6Var2 != null) {
                str2 = fa6Var2.f398926d;
            }
        } else if (b0.l(x96Var.f414141s)) {
            fa6 fa6Var3 = ((m) ((v) n0.c(v.class))).aa().f236889b;
            if (fa6Var3 != null) {
                str2 = fa6Var3.f398926d;
            }
        } else if (b0.n(x96Var.f414141s) && (fa6Var = ((m) ((v) n0.c(v.class))).aa().f236890c) != null) {
            str2 = fa6Var.f398926d;
        }
        nx6Var.f406123u = str2;
        nx6Var.f406122t = x96Var.f414142t;
        nx6Var.f406124v = x96Var.f414147y;
        nx6Var.C = js4.d.b() ? 1 : 0;
        nx6Var.D = ((a0) n0.c(a0.class)).isTeenMode() ? 1 : 0;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("oaid", ((q90.g) ((q3) n0.c(q3.class))).q8());
            ((q90.g) ((q3) n0.c(q3.class))).fa();
            jSONObject.put("imei", "");
            jSONObject.put("devIdInfo", ((q90.g) ((q3) n0.c(q3.class))).da());
            int i17 = lf.f366620a;
            jSONObject.put("device_type", q.f384892a);
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        nx6Var.E = string;
        t20 t20Var = new t20();
        t20Var.f410410d = "client_system_version";
        t20Var.f410411e = Build.VERSION.SDK_INT;
        linkedList.add(t20Var);
        t20 t20Var2 = new t20();
        t20Var2.f410410d = DownloadInfo.NETTYPE;
        t20Var2.f410412f = o1.b();
        linkedList.add(t20Var2);
        t20 t20Var3 = new t20();
        t20Var3.f410410d = "client_request_time";
        t20Var3.f410412f = String.valueOf(System.currentTimeMillis());
        linkedList.add(t20Var3);
        t20 t20Var4 = new t20();
        t20Var4.f410410d = "clicfg_topstory_top_tab_params";
        t20Var4.f410412f = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_topstory_top_tab_params_3, "{\"tabs\":[{\"wording\":\"\u5728\u770b\",\"wording_cn\":\"\u5728\u770b\",\"wording_en\":\"Wow\",\"wording_hk\":\"\u5728\u770b\",\"wording_tw\":\"\u5728\u770b\",\"category\":700,\"showWhenRedDot\":1,\"tabInfo\":\"{\\\"category\\\":700}\",\"bypass\":\"700\"},{\"wording\":\"\u70ed\u70b9\",\"wording_cn\":\"\u70ed\u70b9\",\"wording_en\":\"Top\",\"wording_hk\":\"\u71b1\u9ede\",\"wording_tw\":\"\u71b1\u9ede\",\"category\":100,\"showWhenRedDot\":0,\"tabInfo\":\"{\\\"category\\\":100}\"}]}", true);
        linkedList.add(t20Var4);
        wb3.v vVar = (wb3.v) ((f60.v) n0.c(f60.v.class));
        vVar.getClass();
        String strI = null;
        m2.j(vVar.f390370d, "isNewLifeRedDotEntranceShow() called " + f60.b0.f226066f, null);
        boolean z16 = f60.b0.f226066f;
        ((wb3.v) ((f60.v) n0.c(f60.v.class))).getClass();
        ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("NewLife.Entrance");
        if ((raVarI0 != null && raVarI0.i1()) != false) {
            kq2 kq2VarK0 = raVarI0.K0();
            if (kq2VarK0 != null && (byteString = kq2VarK0.getByteString(4)) != null) {
                strI = byteString.i();
            }
            if (strI != null) {
                str = strI;
            }
        }
        int i18 = x96Var.f414141s;
        ((wb3.v) ((f60.v) n0.c(f60.v.class))).getClass();
        ra raVarI02 = ((w6) ((f5) n0.c(f5.class))).ke().I0("NewLife.Entrance");
        if ((raVarI02 != null && raVarI02.i1()) == true) {
            ((z) ((h94.a0) n0.c(h94.a0.class))).getClass();
            iH = u.h(raVarI02);
        } else {
            iH = 0;
        }
        boolean z17 = i18 == iH;
        m2.j("MicroMsg.TopStory.NetSceneTopStory", "NetSceneTopStory: isNewLifeRedDotEntranceShow:%s,byPassInfo:%s enterCategory:%s redDotCategory:%s isEnterMatchRedDotCategory:%s", Boolean.valueOf(z16), Boolean.valueOf(!x8.K0(str)), Integer.valueOf(x96Var.f414141s), Integer.valueOf(iH), Boolean.valueOf(z17));
        if (z16 && !x8.K0(str) && z17) {
            t20 t20Var5 = new t20();
            t20Var5.f410410d = "ReddotBypassInfo";
            t20Var5.f410412f = str;
            linkedList.add(t20Var5);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            t20 t20Var6 = (t20) it.next();
            m2.j("MicroMsg.TopStory.NetSceneTopStory", "key: %s unit_value %s text_value %s", t20Var6.f410410d, Long.valueOf(t20Var6.f410411e), t20Var6.f410412f);
        }
        m2.j("MicroMsg.TopStory.NetSceneTopStory", "request params offset %d h5Version %d CheckDocListSize: %d", Integer.valueOf(nx6Var.f406109d), Integer.valueOf(nx6Var.f406110e), Integer.valueOf(nx6Var.f406124v.size()));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        e3.f(this.f287843f.f414134i, 2);
        this.f287841d = u0Var;
        return dispatch(sVar, this.f287842e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1943;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.TopStory.NetSceneTopStory", "netId %d | errType %d | errCode %d | errMsg %s useTime %d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(System.currentTimeMillis() - this.f287844g));
        x96 x96Var = this.f287843f;
        if (i18 == -1) {
            e3.f(x96Var.f414134i, 4);
        } else if (i17 == 0 && i18 == 0) {
            e3.f(x96Var.f414134i, 3);
        } else {
            e3.f(x96Var.f414134i, 8);
        }
        this.f287841d.onSceneEnd(i17, i18, str, this);
    }
}
