package w31;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y f388776d;

    /* renamed from: e */
    public final /* synthetic */ int f388777e;

    /* renamed from: f */
    public final /* synthetic */ x f388778f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar, int i16, x xVar) {
        super(0);
        this.f388776d = yVar;
        this.f388777e = i16;
        this.f388778f = xVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        x xVar = this.f388778f;
        xVar.getClass();
        String str = TextUtils.isEmpty(null) ? "cancel" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 1);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f388776d.a(this.f388777e, xVar.u(str, jSONObject));
        return f0.f319900a;
    }
}
