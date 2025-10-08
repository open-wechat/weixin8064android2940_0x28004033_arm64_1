package xk4;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.kc;
import r53.b4;
import vn.w0;
import vr.v1;

/* loaded from: classes.dex */
public class q implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        if (map == null) {
            m2.e("GotoFileHelperChattingUI", "goto_file_helper error, no values", null);
            return;
        }
        String str2 = (String) map.get(".sysmsg.goto_file_helper.deviceid");
        m2.j("GotoFileHelperChattingUI", "goto_file_helper onNewXmlReceived, values: %s", map);
        if (vc5.h.f380943a.a(str2, w0.k(), "goto_file_helper", true)) {
            if (Math.abs(kc.e() - x8.U((String) map.get(".sysmsg.goto_file_helper.authtime"), 0L)) > 60) {
                return;
            }
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.putExtra("Chat_User", "filehelper");
            ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intent, a3.f181960a);
        }
    }
}
