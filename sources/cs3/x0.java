package cs3;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class x0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) {
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenEmojiStore");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("emojiProductId");
        int iOptInt = data.optInt("precedingScene", 22);
        int iOptInt2 = data.optInt("entranceScene", 33);
        String strA = fs3.h.a(env.b());
        if (env.a() == null) {
            b(g("activity is null!"));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenEmojiStore");
            return;
        }
        if (strOptString == null || wk5.n0.K(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.EmojiStore", "the emoji id is empty!", null);
            b(bs3.d.k(this, 6, ": emoji id is empty!", null, 4, null));
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenEmojiStore");
            return;
        }
        kotlin.jvm.internal.o.d(strOptString);
        vj.c0 c0Var = new vj.c0(strOptString);
        c0Var.f383223f = iOptInt;
        c0Var.f383170a = iOptInt2;
        c0Var.f383231n = strA;
        p6 p6Var = (p6) bv4.n0.c(p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.EmojiStore", "emoticon liteapp service not found", null);
            SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenEmojiStore");
            return;
        }
        ((t3) p6Var).aa(env.a(), c0Var);
        Activity activityA = env.a();
        if (activityA != null) {
            activityA.overridePendingTransition(R.anim.f34733ea, R.anim.f34729e6);
        }
        b(l());
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OpenEmojiStore");
    }
}
