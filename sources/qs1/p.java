package qs1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hx.z1;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class p implements z1 {
    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        if (x8.K0(str)) {
            m2.e("GameDetainManager.GameCloudAppDownloadUI", "pauseDownloadTaskInWidget:" + str + ' ', null);
        }
    }
}
