package nj4;

import com.tencent.mm.plugin.webview.luggage.jsapi.w3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f311901d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(o oVar) {
        super(1);
        this.f311901d = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String str = (String) obj;
        w3.f172461e = str;
        w3.f172462f = 2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "friend");
        } catch (JSONException unused) {
        }
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.f311901d.a(str, jSONObject);
        return f0.f319900a;
    }
}
