package nl4;

import android.os.Bundle;
import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.zl;
import java.util.Iterator;
import ol4.o;
import ol4.v;
import org.json.JSONException;
import org.json.JSONObject;
import pl4.r;
import wq4.tl0;
import wq4.vl0;

/* loaded from: classes13.dex */
public class f extends m4 {
    public f(e eVar) {
        super(eVar);
    }

    public static String A2(r rVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("topIsOpenFromSession", rVar.f328390d);
            jSONObject.put("topLocalId", rVar.f328391e);
            jSONObject.put("topMsgId", rVar.f328392f);
            jSONObject.put("topMsgTalker", rVar.f328393g);
            jSONObject.put("isChatRoom", rVar.f328394h);
            String str = rVar.f328395i;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("topTitle", str);
            String str3 = rVar.f328396m;
            if (str3 != null) {
                str2 = str3;
            }
            jSONObject.put("topNoteXml", str2);
            jSONObject.put("topLastPosition", rVar.f328397n);
            jSONObject.put("topLastOffset", rVar.f328398o);
            jSONObject.put("topMsgTalker", rVar.f328393g);
        } catch (Exception e16) {
            m2.n("MicroMsg.Fav.NoteFloatBallHelper", e16, "topItemToJson", new Object[0]);
        }
        return jSONObject.toString();
    }

    public static String w2(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : bundle.keySet()) {
                jSONObject.put(str, JSONObject.wrap(bundle.get(str)));
            }
            return jSONObject.toString();
        } catch (JSONException e16) {
            m2.n("MicroMsg.Fav.NoteFloatBallHelper", e16, "bundleToJson", new Object[0]);
            return null;
        }
    }

    public static String x2(zl zlVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", zlVar.f214749a);
            String str = zlVar.f214750b;
            String strEncodeToString = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("editorId", str);
            jSONObject.put("field_localId", zlVar.field_localId);
            String str2 = zlVar.f214753e;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("insertJsonData", str2);
            String str3 = zlVar.f214754f;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("exportJsonData", str3);
            jSONObject.put("isInsert", zlVar.f214755g);
            Bundle bundle = zlVar.f214756h;
            jSONObject.put("bundleData", bundle == null ? "" : w2(bundle));
            jSONObject.put("itemType", zlVar.f214757i);
            String str4 = zlVar.f214758j;
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, str4);
            jSONObject.put("intdata", zlVar.f214759k);
            jSONObject.put("showShare", zlVar.f214760l);
            tl0 tl0Var = zlVar.field_favProto;
            jSONObject.put("field_favProto", tl0Var == null ? "" : Base64.encodeToString(tl0Var.toByteArray(), 0));
            vl0 vl0Var = zlVar.f214761m;
            if (vl0Var != null) {
                strEncodeToString = Base64.encodeToString(vl0Var.toByteArray(), 0);
            }
            jSONObject.put("reportInfo", strEncodeToString);
        } catch (Exception e16) {
            m2.n("MicroMsg.Fav.NoteFloatBallHelper", e16, "eventToJson NotifyWNNoteOperationEvent", new Object[0]);
        }
        return jSONObject.toString();
    }

    public static Bundle y2(String str) {
        Bundle bundle = new Bundle();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObject.getString(next));
            }
            bundle.putBoolean("openFormFloatBall", true);
            return bundle;
        } catch (Exception e16) {
            m2.n("MicroMsg.Fav.NoteFloatBallHelper", e16, "jsonToBundle", new Object[0]);
            return null;
        }
    }

    public static void z2(r rVar, boolean z16) {
        if (rVar.f328390d) {
            m2.j("MicroMsg.Fav.NoteFloatBallHelper", "isOpenFromSession: true", null);
            v vVar = new v();
            vVar.f320566p = A2(rVar);
            vVar.f320567q = 3;
            ((ol4.f) ol4.f.aa()).f320551d = vVar;
            vl0 vl0Var = new vl0();
            vl0Var.f412605d = 8;
            vVar.s(rVar.f328396m, Long.valueOf(rVar.f328392f), rVar.f328393g, true, a3.f181960a, rVar.f328397n, rVar.f328398o, vl0Var, null);
            vVar.f320562i.f320570b = rVar.f328394h ? 3 : 2;
            return;
        }
        m2.j("MicroMsg.Fav.NoteFloatBallHelper", "isOpenFromSession: false", null);
        o oVar = new o();
        oVar.f320566p = A2(rVar);
        oVar.f320567q = 3;
        ((ol4.f) ol4.f.aa()).f320551d = oVar;
        vl0 vl0Var2 = new vl0();
        vl0Var2.f412605d = 8;
        oVar.u(rVar.f328391e, a3.f181960a, rVar.f328396m, Boolean.TRUE, rVar.f328397n, rVar.f328398o, vl0Var2, null, null, z16);
        oVar.f320562i.f320570b = 1;
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return this.f87776n.t();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void O1() {
        q2();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        this.f87783u = false;
        this.f87776n.q(false);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        super.r2();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return true;
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean v2() {
        return D1() && B1() && this.f87783u && !this.f87776n.k();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        super.x(i16, str);
        U1(1);
        A1().f87673f = 5;
        A1().f87672e = 6;
        A1().f87676i = "";
        G0();
    }
}
