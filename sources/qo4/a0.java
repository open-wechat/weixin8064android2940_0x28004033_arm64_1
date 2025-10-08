package qo4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fj5;
import wq4.oc6;

/* loaded from: classes9.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f338461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f338462e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f338463f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f338464g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b0 f338465h;

    public a0(b0 b0Var, com.tencent.mm.modelbase.n1 n1Var, int i16, int i17, String str) {
        this.f338465h = b0Var;
        this.f338461d = n1Var;
        this.f338462e = i16;
        this.f338463f = i17;
        this.f338464g = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String strR0;
        com.tencent.mm.pluginsdk.model.app.m mVarD;
        oc6 oc6VarL = ((com.tencent.mm.modelsimple.i1) ((p90.h) this.f338461d)).L();
        Object obj = this.f338461d;
        oc6 oc6Var = (oc6) ((com.tencent.mm.modelsimple.i1) ((p90.h) obj)).f67205e.f66621b.f66604a;
        String string = null;
        String str = oc6Var == null ? null : oc6Var.f406473f;
        b0 b0Var = this.f338465h;
        String str2 = b0Var.f338469g;
        Bundle bundle = b0Var.f338470h;
        p90.h hVar = (p90.h) obj;
        String str3 = x.f338566a;
        if (str2.startsWith("weixin://dl/channels/shareVideo/") && bundle != null && oc6VarL != null) {
            fj5 fj5Var = oc6VarL.f406485u;
            Object[] objArr = new Object[1];
            objArr[0] = fj5Var != null ? Integer.valueOf(fj5Var.f399123d) : null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "fillTranslateLinkResponse finderInfoResult: %s", objArr);
            if (fj5Var != null) {
                String string2 = bundle.getString("key_app_id");
                bundle.putInt("key_finder_share_video_jump_info_state", fj5Var.f399123d);
                com.tencent.mm.modelsimple.i1 i1Var = (com.tencent.mm.modelsimple.i1) hVar;
                i1Var.getClass();
                if (!x8.K0(string2)) {
                    try {
                        if (!x8.K0(i1Var.f67206f)) {
                            com.tencent.mm.pluginsdk.model.app.z zVarSa = qd3.p.sa();
                            zVarSa.getClass();
                            if (string2 == null || string2.length() == 0) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppInfoStorage", "hasIconUrl, appId is null", null);
                                strR0 = null;
                            } else {
                                strR0 = zVarSa.R0(qd3.p.sa().G0(string2), string2, 1);
                            }
                            if (x8.K0(strR0) && (mVarD = qd3.p.ma().d(string2, 3000L)) != null) {
                                strR0 = qd3.p.sa().R0(mVarD, string2, 1);
                            }
                            JSONObject jSONObject = new JSONObject(i1Var.f67206f);
                            if (strR0 == null) {
                                strR0 = "";
                            }
                            jSONObject.put("iconurl", strR0);
                            string = jSONObject.toString();
                        }
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneTranslateLink", e16, "getFinderJumpInfo exception", new Object[0]);
                    }
                }
                bundle.putString("key_finder_share_video_jump_info_string", string);
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new z(this, str, oc6VarL));
    }
}
