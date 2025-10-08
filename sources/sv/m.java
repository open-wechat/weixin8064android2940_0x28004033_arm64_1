package sv;

import android.content.Context;
import android.net.Uri;
import bu0.v0;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import j11.w0;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class m implements xj.j {

    /* renamed from: a */
    public final /* synthetic */ r3 f359288a;

    /* renamed from: b */
    public final /* synthetic */ xj.j f359289b;

    /* renamed from: c */
    public final /* synthetic */ JSONObject f359290c;

    /* renamed from: d */
    public final /* synthetic */ n f359291d;

    /* renamed from: e */
    public final /* synthetic */ List f359292e;

    /* renamed from: f */
    public final /* synthetic */ Context f359293f;

    public m(r3 r3Var, xj.j jVar, JSONObject jSONObject, n nVar, List list, Context context) {
        this.f359288a = r3Var;
        this.f359289b = jVar;
        this.f359290c = jSONObject;
        this.f359291d = nVar;
        this.f359292e = list;
        this.f359293f = context;
    }

    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object obj;
        String str;
        kotlin.jvm.internal.o.g(err_msg, "err_msg");
        this.f359288a.dismiss();
        m2.j("MircoMsg.BizPublishImageExternalService", "checkHasFinishRegisterAndLogin, success: " + z16 + ", err_msg: " + err_msg + ", extraInfo: " + jSONObject, null);
        xj.j jVar = this.f359289b;
        boolean zDa = false;
        if (!z16) {
            jVar.a(false, err_msg, null);
            return;
        }
        xj.l lVar = xj.m.f424055e;
        JSONObject jSONObject3 = this.f359290c;
        int iOptInt = jSONObject3.optInt("mpPublishAction", 1);
        n nVar = this.f359291d;
        nVar.getClass();
        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("weAppParam");
        w0 w0Var = new w0();
        w0Var.f275952b = "wx0b2ec076ec39c786";
        if (jSONObjectOptJSONObject != null) {
            w0Var.f275967k = jSONObjectOptJSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            w0Var.f275968l = jSONObjectOptJSONObject.optString("sceneNote");
            String strOptString = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (strOptString.length() == 0) {
                xj.i iVar = (xj.i) n0.c(xj.i.class);
                xj.l lVar2 = xj.m.f424055e;
                int iOptInt2 = jSONObject3.optInt("mpPublishAction", 1);
                lVar2.getClass();
                Iterator it = ((ph5.h) xj.m.f424058h).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it.next();
                    if (((xj.m) next).f424059d == iOptInt2) {
                        obj = next;
                        break;
                    }
                }
                xj.m mVar = (xj.m) obj;
                if (mVar == null) {
                    mVar = xj.m.f424056f;
                }
                ((h) iVar).getClass();
                String str2 = v0.f17959c;
                int iOrdinal = mVar.ordinal();
                if (iOrdinal == 0) {
                    str = "pages/image_editor/image_editor.html?biz=" + Uri.encode(str2);
                } else if (iOrdinal == 1) {
                    str = "pages/image_editor/image_editor.html?biz=" + Uri.encode(str2);
                } else if (iOrdinal == 2) {
                    str = "pages/appmsg_editor/appmsg_editor.html?biz=" + Uri.encode(str2);
                } else if (iOrdinal == 3) {
                    str = "pages/register/register.html";
                } else {
                    if (iOrdinal != 4) {
                        throw new oh5.j();
                    }
                    str = "";
                }
                strOptString = str;
            }
            w0Var.f275960f = strOptString;
            List list = this.f359292e;
            if (list == null) {
                w0Var.f275965i = new j(jSONObjectOptJSONObject);
            } else {
                try {
                    jSONObject2 = new JSONObject(jSONObjectOptJSONObject.optString("nativeExtraData"));
                } catch (Exception e16) {
                    m2.n("MircoMsg.BizPublishImageExternalService", e16, "parse error", new Object[0]);
                    jSONObject2 = new JSONObject();
                }
                ((q) ((rl.n) n0.c(rl.n.class))).getClass();
                w0Var.f275965i = v0.f17957a.b(list, 0L, jSONObject2);
            }
        }
        w0Var.f275971o = new l(jVar);
        k kVar = new k(jVar);
        xj.l lVar3 = xj.m.f424055e;
        Context context = this.f359293f;
        if (iOptInt != 1) {
            ((h) ((xj.i) n0.c(xj.i.class))).ya(context, w0Var, kVar);
            return;
        }
        nVar.getClass();
        if (jSONObject3.has("draftType") && jSONObject3.has("draftScene")) {
            rl.m mVar2 = (rl.m) n0.c(rl.m.class);
            int iOptInt3 = jSONObject3.optInt("draftType");
            String strOptString2 = jSONObject3.optString("draftScene");
            kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
            zDa = ((gk1.r) mVar2).da(iOptInt3, strOptString2);
        }
        ((h) ((xj.i) n0.c(xj.i.class))).ma(zDa, context, w0Var, kVar);
    }
}
