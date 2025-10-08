package xy;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.ui.v9;
import ds2.x;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import rd5.t0;
import zx.u0;

/* loaded from: classes7.dex */
public final class q extends c {

    /* renamed from: d, reason: collision with root package name */
    public final j f428298d;

    /* renamed from: e, reason: collision with root package name */
    public final List f428299e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f428300f;

    /* renamed from: g, reason: collision with root package name */
    public final x f428301g;

    /* renamed from: h, reason: collision with root package name */
    public final v9 f428302h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(JSONObject jSONObject, JSONObject params, List list, wy.p callback) {
        super(list, callback);
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(callback, "callback");
        j jVar = new j();
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("shareWAAppParams");
        if (jSONObjectOptJSONObject == null) {
            jVar = null;
        } else {
            String strOptString = jSONObject != null ? jSONObject.optString("sourceAppID") : null;
            jVar.f428269a = strOptString == null ? "" : strOptString;
            if (jSONObject != null) {
                jSONObject.optString("sourceAppName");
            }
            String strOptString2 = jSONObject != null ? jSONObject.optString("sourceUsername") : null;
            jVar.f428270b = strOptString2 == null ? "" : strOptString2;
            jVar.f428271c = jSONObject != null ? jSONObject.optInt("sourceVersion") : 0;
            String strOptString3 = jSONObject != null ? jSONObject.optString("sourceBrandIconUrl") : null;
            jVar.f428272d = strOptString3 == null ? "" : strOptString3;
            String strOptString4 = jSONObject != null ? jSONObject.optString("sourceMD5") : null;
            jVar.f428273e = strOptString4 != null ? strOptString4 : "";
            jVar.f428274f = jSONObject != null ? jSONObject.optInt("sourcePkgType") : 0;
            jVar.f428275g = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            jVar.f428276h = jSONObjectOptJSONObject.optString("desc");
            jVar.f428277i = jSONObjectOptJSONObject.optString("imageUrl");
            jVar.f428278j = jSONObjectOptJSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
            jVar.f428279k = jSONObjectOptJSONObject.optInt("disableForward");
            jVar.f428280l = jSONObjectOptJSONObject.optInt("bizType");
            jVar.f428281m = jSONObjectOptJSONObject.optString("bizSourceName");
            jVar.f428282n = jSONObjectOptJSONObject.optString("bizSourceIconUrl");
            int iOptInt = jSONObjectOptJSONObject.optInt("cardType");
            if (iOptInt > 0) {
                cn4.e eVar = new cn4.e();
                eVar.x(iOptInt);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cardInfo");
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString5 = jSONObjectOptJSONObject2.optString("real_appid");
                    kotlin.jvm.internal.o.f(strOptString5, "optString(...)");
                    eVar.A(strOptString5);
                    eVar.u(jSONObjectOptJSONObject2.optLong(ConstantsAPI.WXWebPage.KEY_ACTIVITY_ID, 0L));
                    eVar.w(jSONObjectOptJSONObject2.optLong("bulk_id", 0L));
                }
                jVar.f428283o = eVar;
            }
        }
        if (jVar == null) {
            ((u0) callback).a("Failed to init model");
        }
        this.f428298d = jVar;
        this.f428299e = new ArrayList();
        this.f428301g = new p(this);
        this.f428302h = new l(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(xy.q r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xy.q.d(xy.q, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(Context context) {
        if (this.f428298d == null) {
            return;
        }
        ((t0) t0.f344539d).B(new o(this, context));
    }
}
