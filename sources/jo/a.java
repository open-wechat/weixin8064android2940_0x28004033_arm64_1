package jo;

import android.content.Context;
import bv4.n0;
import bw.d0;
import bw.m1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes6.dex */
public class a implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        if ("FLAVOR_CHATBOT".equalsIgnoreCase(z.f182636u.a("FEATURE_ID"))) {
            ((d0) ((m1) n0.c(m1.class))).Ca(context, 0, "wxid_wi_1d142z0zdj03", true, null, null);
            return true;
        }
        m2.e("MicroMsg.ChatBotTestCommand", "[-] wrong featureId, please use 'MANUAL' version.", null);
        return false;
    }
}
