package jp3;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import r53.b4;

/* loaded from: classes.dex */
public class r0 implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        if (map != null) {
            String str2 = (String) map.get(".sysmsg.showtrustedfriends.wording");
            if (x8.K0(str2)) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("trust_friend_show_tips", str2);
            oq4.l.j(a3.f181960a, "setting", ".ui.setting.SettingsTrustFriendUI", intent, null);
        }
    }
}
