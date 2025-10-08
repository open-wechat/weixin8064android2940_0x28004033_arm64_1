package x61;

import android.app.Activity;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class p0 implements yt4.m0 {

    /* renamed from: a */
    public final /* synthetic */ Activity f420959a;

    /* renamed from: b */
    public final /* synthetic */ String f420960b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f420961c;

    /* renamed from: d */
    public final /* synthetic */ int f420962d;

    /* renamed from: e */
    public final /* synthetic */ q0 f420963e;

    public p0(Activity activity, String str, com.tencent.mm.plugin.appbrand.y yVar, int i16, q0 q0Var) {
        this.f420959a = activity;
        this.f420960b = str;
        this.f420961c = yVar;
        this.f420962d = i16;
        this.f420963e = q0Var;
    }

    @Override // yt4.m0
    public final void a(yt4.i0 i0Var) throws JSONException {
        int i16 = i0Var == null ? -1 : o0.f420957a[i0Var.ordinal()];
        q0 q0Var = this.f420963e;
        int i17 = this.f420962d;
        com.tencent.mm.plugin.appbrand.y yVar = this.f420961c;
        int i18 = 2;
        if (i16 != 1) {
            if (i16 != 2) {
                i18 = 3;
                if (i16 != 3) {
                    m2.e("JsApiRequestSystemCapabilityAuthorization", "requestPermission error: " + i0Var, null);
                    kotlin.jvm.internal.o.d(yVar);
                    q0Var.getClass();
                    String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    if (str == null) {
                        str = "";
                    }
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("errno", 4);
                    } catch (Exception e16) {
                        m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                    }
                    yVar.a(i17, q0Var.u(str, jSONObject));
                    return;
                }
            } else {
                i18 = 1;
            }
        } else if (!s3.h.e(this.f420959a, this.f420960b)) {
            i18 = 6;
        }
        Map mapJ = ph5.c1.j(new oh5.l("retCode", 0), new oh5.l("status", Integer.valueOf(i18)), new oh5.l(StateEvent.ProcessResult.SUCCEED, Boolean.valueOf(i0Var == yt4.i0.GRANTED)));
        m2.j("JsApiRequestSystemCapabilityAuthorization", "invoke: result " + mapJ, null);
        q0Var.getClass();
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!(mapJ instanceof HashMap)) {
            mapJ = new HashMap(mapJ);
        }
        mapJ.put("errno", 0);
        yVar.a(i17, q0Var.t("ok", mapJ));
    }
}
