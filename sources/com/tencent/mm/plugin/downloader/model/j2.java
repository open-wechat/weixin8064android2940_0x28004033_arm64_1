package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j2 implements hx.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hx.n1 f91705a;

    public j2(k2 k2Var, hx.n1 n1Var) {
        this.f91705a = n1Var;
    }

    @Override // hx.i1
    public void P(int i16, long j16) throws JSONException {
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = m0.c(j16);
        JSONObject jSONObject = new JSONObject();
        if (aVarC != null) {
            try {
                jSONObject.put("downloadId", aVarC.field_downloadId);
                jSONObject.put("appId", aVarC.field_appId);
                jSONObject.put("taskSize", aVarC.field_totalSize);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ListenerManager", "toJsonObject: " + e16.getMessage(), null);
            }
            if (i16 != 9) {
                switch (i16) {
                    case 1:
                        try {
                            jSONObject.put("state", "download_started");
                            long j17 = aVarC.field_totalSize;
                            if (j17 != 0) {
                                jSONObject.put("progress", (long) ((aVarC.field_downloadedSize / j17) * 100.0f));
                                jSONObject.put("progressFloat", (aVarC.field_downloadedSize * 100.0f) / aVarC.field_totalSize);
                                break;
                            }
                        } catch (JSONException e17) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ListenerManager", "toJsonObject: " + e17.getMessage(), null);
                            break;
                        }
                        break;
                    case 2:
                        try {
                            if (!aVarC.field_downloadInWifi || w4.y(a3.f181960a)) {
                                jSONObject.put("state", "download_paused");
                            } else {
                                jSONObject.put("state", "download_wait_wifi");
                            }
                            long j18 = aVarC.field_totalSize;
                            if (j18 != 0) {
                                jSONObject.put("progress", (long) ((aVarC.field_downloadedSize / j18) * 100.0f));
                                jSONObject.put("progressFloat", (aVarC.field_downloadedSize * 100.0f) / aVarC.field_totalSize);
                                break;
                            }
                        } catch (JSONException unused) {
                            break;
                        }
                        break;
                    case 3:
                        try {
                            jSONObject.put("state", "download_succ");
                            jSONObject.put("progress", 100);
                            break;
                        } catch (JSONException e18) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ListenerManager", "toJsonObject: " + e18.getMessage(), null);
                            break;
                        }
                    case 4:
                        try {
                            jSONObject.put("state", "download_removed");
                            break;
                        } catch (JSONException e19) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ListenerManager", "toJsonObject: " + e19.getMessage(), null);
                            break;
                        }
                    case 5:
                        try {
                            if (!aVarC.field_downloadInWifi || w4.y(a3.f181960a)) {
                                jSONObject.put("state", "download_failed");
                            } else {
                                jSONObject.put("state", "download_wait_wifi");
                            }
                            break;
                        } catch (JSONException e26) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ListenerManager", "toJsonObject: " + e26.getMessage(), null);
                            break;
                        }
                        break;
                    case 6:
                        try {
                            jSONObject.put("state", "download_progress_changed");
                            long j19 = aVarC.field_totalSize;
                            if (j19 != 0) {
                                jSONObject.put("progress", (long) ((aVarC.field_downloadedSize / j19) * 100.0f));
                                jSONObject.put("progressFloat", (aVarC.field_downloadedSize * 100.0f) / aVarC.field_totalSize);
                            }
                        } catch (JSONException e27) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ListenerManager", "toJsonObject: " + e27.getMessage(), null);
                        }
                        hx.n1 n1Var = this.f91705a;
                        long j26 = aVarC.field_downloadedSize;
                        long j27 = aVarC.field_totalSize;
                        n1Var.a((j26 * 100.0f) / j27, j26, j27);
                        break;
                }
            } else {
                try {
                    jSONObject.put("state", "download_task_installed");
                } catch (JSONException e28) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ListenerManager", "toJsonObject: " + e28.getMessage(), null);
                }
            }
            this.f91705a.b(jSONObject);
        }
    }
}
