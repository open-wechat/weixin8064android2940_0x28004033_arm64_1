package y31;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes.dex */
public class n0 implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ p5 f429006a;

    /* renamed from: b */
    public final /* synthetic */ int f429007b;

    /* renamed from: c */
    public final /* synthetic */ o0 f429008c;

    public n0(o0 o0Var, p5 p5Var, int i16) {
        this.f429008c = o0Var;
        this.f429006a = p5Var;
        this.f429007b = i16;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        m2.j("MicroMsg.JsApiOpenRealnameAuth", "mmOnActivityResult resultCode:%d", Integer.valueOf(i16));
        HashMap map = new HashMap();
        o0 o0Var = this.f429008c;
        int i17 = this.f429007b;
        p5 p5Var = this.f429006a;
        if (i16 == -1) {
            m2.j("MicroMsg.JsApiOpenRealnameAuth", "openRealnameAuth ok", null);
            String stringExtra = intent.getStringExtra("intent_auth_token");
            if (x8.K0(stringExtra)) {
                p5Var.a(i17, o0Var.r("fail", map));
                return;
            }
            map.put("errCode", 0);
            map.put("auth_token", stringExtra);
            p5Var.a(i17, o0Var.r("ok", map));
            return;
        }
        if (i16 == 0) {
            m2.j("MicroMsg.JsApiOpenRealnameAuth", "openRealnameAuth cancel", null);
            p5Var.a(i17, o0Var.o("cancel"));
            return;
        }
        if (i16 == 1) {
            m2.j("MicroMsg.JsApiOpenRealnameAuth", "openRealnameAuth fail", null);
            if (intent == null) {
                p5Var.a(i17, o0Var.r("fail", map));
                return;
            }
            int intExtra = intent.getIntExtra("intent_err_code", -1);
            String stringExtra2 = intent.getStringExtra("intent_err_msg");
            map.put("errCode", Integer.valueOf(intExtra));
            boolean z16 = x8.f182599a;
            p5Var.a(i17, o0Var.r("fail:".concat(stringExtra2 == null ? "" : stringExtra2), map));
            m2.j("MicroMsg.JsApiOpenRealnameAuth", "openRealnameAuth errCode:%d, errMsg:%s", Integer.valueOf(intExtra), stringExtra2);
        }
    }
}
