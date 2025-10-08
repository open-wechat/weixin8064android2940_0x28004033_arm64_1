package nd4;

import com.tencent.midas.api.APMidasPayAPI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import yg.c1;

/* loaded from: classes11.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f310501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f310502e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(boolean z16, c1 c1Var) {
        super(1);
        this.f310501d = z16;
        this.f310502e = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        JSONObject subJson = (JSONObject) obj;
        kotlin.jvm.internal.o.g(subJson, "$this$subJson");
        c1 c1Var = this.f310502e;
        boolean z16 = this.f310501d;
        x.a(subJson, APMidasPayAPI.ENV_DEV, new s(c1Var, z16));
        x.a(subJson, "app", new t(c1Var));
        if (z16) {
            x.a(subJson, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, new u(c1Var));
        }
        return oh5.f0.f319900a;
    }
}
