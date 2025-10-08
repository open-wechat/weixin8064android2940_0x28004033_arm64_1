package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.plugin.emoji.ui.v2.EmojiStoreV2RewardDetailUI;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.xf0;
import wq4.zv4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/z0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class z0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String pid = jSONObject != null ? jSONObject.optString("pid") : null;
        String detailBufStr = jSONObject != null ? jSONObject.optString("detailBufStr") : null;
        boolean z17 = true;
        if (!(pid == null || pid.length() == 0)) {
            if (detailBufStr != null && detailBufStr.length() != 0) {
                z17 = false;
            }
            if (!z17) {
                o6 o6Var = (o6) bv4.n0.c(o6.class);
                Context contextC = c();
                kotlin.jvm.internal.o.f(contextC, "getContext(...)");
                com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
                r3Var.getClass();
                kotlin.jvm.internal.o.g(pid, "pid");
                kotlin.jvm.internal.o.g(detailBufStr, "detailBufStr");
                byte[] bArrDecode = Base64.decode(detailBufStr, 2);
                com.tencent.mm.sdk.platformtools.m2.j(r3Var.f62610d, "openRewardCharts, pid=".concat(pid), null);
                xf0 xf0Var = new xf0();
                if (bArrDecode != null) {
                    try {
                        xf0Var.parseFrom(bArrDecode);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                Intent intent = new Intent(contextC, (Class<?>) EmojiStoreV2RewardDetailUI.class);
                intent.putExtra("extra_id", pid);
                intent.putExtra("extra_iconurl", xf0Var.f414253e);
                intent.putExtra("extra_name", xf0Var.f414254f);
                zv4 zv4Var = xf0Var.E;
                if (zv4Var != null) {
                    intent.putExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, zv4Var.f416410e);
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(contextC, arrayList.toArray(), "com/tencent/mm/feature/emoji/EmoticonJsApiService", "openRewardCharts", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                contextC.startActivity((Intent) arrayList.get(0));
                ie0.a.f(contextC, "com/tencent/mm/feature/emoji/EmoticonJsApiService", "openRewardCharts", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                this.f134947f.b();
                return;
            }
        }
        this.f134947f.a("emoticonOpenRewardCharts:fail_missing arguments");
    }
}
