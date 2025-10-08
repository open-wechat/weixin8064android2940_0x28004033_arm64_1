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
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f366784a;

    /* renamed from: b, reason: collision with root package name */
    public final int f366785b;

    /* renamed from: c, reason: collision with root package name */
    public final int f366786c;

    /* renamed from: d, reason: collision with root package name */
    public final String f366787d;

    /* renamed from: e, reason: collision with root package name */
    public final String f366788e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f366789f;

    public c() {
        this.f366784a = "";
        this.f366785b = 0;
        this.f366786c = 0;
        this.f366787d = "";
        this.f366788e = "";
        this.f366789f = false;
        ((a2) ((v0) n0.c(v0.class))).getClass();
        JSONObject jSONObjectD = i2.d("aiSearchWithYBInnerInput");
        String strOptString = jSONObjectD.optString("hotword");
        this.f366784a = strOptString;
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.FTS.FTSAISearchWithYBInnerInputConfig", "get hotword failed", null);
            return;
        }
        this.f366787d = jSONObjectD.optString("extParams", "");
        this.f366788e = jSONObjectD.optString("navBarParams", "");
        this.f366785b = jSONObjectD.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f366786c = jSONObjectD.optInt("businessType", 0);
        jSONObjectD.optInt("timevalSec", 0);
        this.f366789f = true;
    }
}
