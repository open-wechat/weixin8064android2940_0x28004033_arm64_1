package com.tencent.mm.app;

import android.os.Handler;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public w f50953d;

    /* renamed from: f, reason: collision with root package name */
    public Handler f50955f;

    /* renamed from: e, reason: collision with root package name */
    public int f50954e = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f50956g = true;

    public n(g gVar) {
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        int i16;
        Boolean boolValueOf = Boolean.valueOf(this.f50956g);
        Integer numValueOf = Integer.valueOf(this.f50954e);
        x xVar = x.INSTANCE;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppForegroundDelegate", "CheckExceptionRunnable... isValid=%s checkErrorCount=%s isAppForeground=%s", boolValueOf, numValueOf, Boolean.valueOf(xVar.f51246n));
        if (this.f50956g) {
            if (!xVar.f51246n || this.f50954e < 2) {
                if (!xVar.f51246n || (i16 = this.f50954e) >= 2) {
                    return;
                }
                this.f50954e = i16 + 1;
                this.f50955f.postDelayed(this, 5000L);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppForegroundDelegate", "check error! isScreenOff is true but isAppForeground is true", null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("isOpenFallbackCheck", x.f51233u);
            } catch (JSONException unused) {
            }
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.c(20459, jSONObject.toString().replaceAll(",", ";"), 3L);
            if (x.f51233u) {
                fVar.idkeyStat(1439L, 11L, 1L, false);
            } else {
                fVar.idkeyStat(1439L, 12L, 1L, false);
            }
            fVar.idkeyStat(1439L, 13L, 1L, false);
            x.f51237y.clear();
            w wVar = this.f50953d;
            if (wVar != null) {
                wVar.a(false, "fallback");
            }
        }
    }
}
