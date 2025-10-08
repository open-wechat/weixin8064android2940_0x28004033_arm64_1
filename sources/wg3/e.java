package wg3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes6.dex */
public class e implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        String strB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).a().b(1, "MailApp", "MailAppEnterMailAppUrlAndroid");
        String strB2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).a().b(1, "MailApp", "MailAppRedirectUrAndroid");
        boolean z16 = a0.f181947b != 1 && x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).a().b(1, "MailApp", "ShowMailAppRecommend"), 0) == 1;
        Bundle bundle = new Bundle();
        if (!x8.K0(strB)) {
            strB = strB.replace("http:", "https:");
        }
        if (!x8.K0(strB2)) {
            strB2 = strB2.replace("http:", "https:");
        }
        bundle.putString("mail_app_enter_url", strB);
        bundle.putString("mail_app_download_url", strB2);
        bundle.putBoolean("mail_app_show_recommend", z16);
        rVar.a(bundle);
    }
}
