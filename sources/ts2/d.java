package ts2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import mh4.i2;
import org.json.JSONObject;
import sb0.a2;
import tb0.v0;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f366790a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f366791b;

    public d() {
        this.f366790a = "";
        this.f366791b = false;
        ((a2) ((v0) n0.c(v0.class))).getClass();
        JSONObject jSONObjectD = i2.d("searchAdWithYBInnerInput");
        String strOptString = jSONObjectD.optString("adTitle");
        this.f366790a = strOptString;
        if (x8.K0(strOptString)) {
            m2.e("MicroMsg.FTS.FTSAskYuanbaoConfig", "get adTitle failed", null);
        } else {
            jSONObjectD.optInt("timevalSec", 0);
            this.f366791b = true;
        }
    }
}
