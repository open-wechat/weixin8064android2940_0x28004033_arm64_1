package ts2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import mh4.i2;
import org.json.JSONObject;
import sb0.a2;
import tb0.v0;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f366778a;

    /* renamed from: b, reason: collision with root package name */
    public final int f366779b;

    /* renamed from: c, reason: collision with root package name */
    public final int f366780c;

    /* renamed from: d, reason: collision with root package name */
    public final String f366781d;

    /* renamed from: e, reason: collision with root package name */
    public final String f366782e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f366783f;

    public a() {
        this.f366778a = "";
        this.f366779b = 0;
        this.f366780c = 0;
        this.f366781d = "";
        this.f366782e = "";
        this.f366783f = false;
        ((a2) ((v0) n0.c(v0.class))).getClass();
        JSONObject jSONObjectD = i2.d("aiSearch");
        String strOptString = jSONObjectD.optString("hotword");
        this.f366778a = strOptString;
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.FTS.FTSAISearchConfig", "get hotword failed", null);
            return;
        }
        this.f366781d = jSONObjectD.optString("extParams", "");
        this.f366782e = jSONObjectD.optString("navBarParams", "");
        this.f366779b = jSONObjectD.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f366780c = jSONObjectD.optInt("businessType", 0);
        this.f366783f = true;
    }
}
