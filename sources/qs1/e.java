package qs1;

import com.tencent.mm.plugin.downloader.ui.GameCloudAppDownloadUI;
import com.tencent.mm.sdk.platformtools.m2;
import hx.z1;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class e implements z1 {

    /* renamed from: a */
    public final /* synthetic */ GameCloudAppDownloadUI f339468a;

    public e(GameCloudAppDownloadUI gameCloudAppDownloadUI) {
        this.f339468a = gameCloudAppDownloadUI;
    }

    @Override // hx.z1
    public final void a(String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f339468a.f91860g = jSONObject.optLong("download_id");
        }
        m2.e("GameDetainManager.GameCloudAppDownloadUI", "gamelog.addDownloadTaskInWidget errMsg=" + str + "  value=" + jSONObject, null);
    }
}
