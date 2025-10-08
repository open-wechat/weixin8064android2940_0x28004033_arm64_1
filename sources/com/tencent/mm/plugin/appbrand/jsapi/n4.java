package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/n4;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class n4 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        Bundle bundle = (Bundle) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        Bundle bundle2 = new Bundle();
        JSONObject jSONObject = null;
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCCheckStrangerRequest", "data is null", null);
            bundle2.putString("resJo", "fail:IPCCheckStrangerRequest data is null");
            callback.a(bundle2);
        } else if (!rg0.j1.b().n()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCCheckStrangerRequest", "handleRequest, MMKernel.account().hasLogin() is false", null);
        } else {
            try {
                jSONObject = new JSONObject(bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_DATE));
            } catch (Throwable unused) {
            }
            ah0.v.K("MicroMsg.IPCCheckStrangerRequest", true, new m4(jSONObject, bundle2, callback));
        }
    }
}
