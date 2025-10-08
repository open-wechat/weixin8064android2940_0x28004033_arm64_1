package c94;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingADErrorCode;
import j11.w0;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import org.json.JSONException;
import org.json.JSONObject;
import yr.a4;
import yr.b4;

/* loaded from: classes13.dex */
public final class g implements a4 {

    /* renamed from: a */
    public final /* synthetic */ c0 f21047a;

    /* renamed from: b */
    public final /* synthetic */ Context f21048b;

    /* renamed from: c */
    public final /* synthetic */ w0 f21049c;

    /* renamed from: d */
    public final /* synthetic */ h0 f21050d;

    /* renamed from: e */
    public final /* synthetic */ c0 f21051e;

    /* renamed from: f */
    public final /* synthetic */ long f21052f;

    /* renamed from: g */
    public final /* synthetic */ h0 f21053g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f21054h;

    /* renamed from: i */
    public final /* synthetic */ String f21055i;

    public g(c0 c0Var, Context context, w0 w0Var, h0 h0Var, c0 c0Var2, long j16, h0 h0Var2, di5.l lVar, String str) {
        this.f21047a = c0Var;
        this.f21048b = context;
        this.f21049c = w0Var;
        this.f21050d = h0Var;
        this.f21051e = c0Var2;
        this.f21052f = j16;
        this.f21053g = h0Var2;
        this.f21054h = lVar;
        this.f21055i = str;
    }

    @Override // yr.a4
    public void a(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (jSONObject.optInt("action") == 1) {
                Object obj = l.f21069b;
                c0 c0Var = this.f21051e;
                c0 c0Var2 = this.f21047a;
                synchronized (obj) {
                    if (!c0Var.f292771d && !c0Var2.f292771d) {
                        c0Var2.f292771d = true;
                        if (jSONObject.optBoolean("ad_load_result", false)) {
                            l lVar = l.f21068a;
                            JSONObject jSONObject2 = new JSONObject();
                            long jCurrentTimeMillis = System.currentTimeMillis() - this.f21052f;
                            if (jCurrentTimeMillis < 0) {
                                jCurrentTimeMillis = 0;
                            }
                            jSONObject2.put("PreRenderCost", jCurrentTimeMillis);
                            lVar.a(2, jSONObject2.toString());
                            this.f21047a.f292771d = true;
                            l.d(this.f21053g);
                            ((oc) ((b5) n0.c(b5.class))).Ia(this.f21048b, this.f21049c);
                        } else {
                            l.f21068a.a(12, null);
                            l.c(this.f21054h, this.f21051e, this.f21053g, TingADErrorCode.OPEN_FAIL);
                        }
                        a4 a4Var = (a4) this.f21050d.f292782d;
                        if (a4Var != null) {
                            ((t51.s) ((b4) n0.c(b4.class))).fa(this.f21055i, a4Var);
                        }
                    }
                    return;
                }
            }
            m2.j("MicroMsg.TingAdHelper", "openAD weAppDataCallback result = " + str2, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.TingAdHelper", e16, "parse back value failed", new Object[0]);
            l.c(this.f21054h, this.f21051e, this.f21053g, TingADErrorCode.OPEN_FAIL);
        }
    }
}
