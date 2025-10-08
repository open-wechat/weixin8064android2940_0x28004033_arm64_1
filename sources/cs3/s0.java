package cs3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class s0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenChatUI");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString(d4.COL_USERNAME);
        if (strOptString == null || wk5.n0.K(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.JsApi", "the user name is empty!", null);
            b(bs3.d.h(this, null, 1, null));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenChatUI");
            return;
        }
        Activity activityA = env.a();
        if (activityA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAd.JsApi", "the activity is null!", null);
            b(bs3.d.h(this, null, 1, null));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenChatUI");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", strOptString);
        intent.putExtra("key_has_add_contact", true);
        intent.putExtra("finish_direct", true);
        intent.setClassName(activityA, "com.tencent.mm.ui.chatting.ChattingUI");
        bv3.d0.d(activityA, intent);
        activityA.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
        b(l());
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenChatUI");
    }
}
