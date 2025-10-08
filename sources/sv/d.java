package sv;

import android.content.Intent;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import pb0.a3;
import rg0.j1;

/* loaded from: classes8.dex */
public final class d implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f359267d;

    public d(e0 e0Var) {
        this.f359267d = e0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 385) {
            j1.d().s(385, this);
            ((d73.g) ((mq4.r) n0.c(mq4.r.class))).getClass();
            boolean zY = ((a3) n0.c(a3.class)).Ma().y();
            m2.j("MicroMsg.BizPublishApiFeatureService", "onSceneEnd: %s, %s, %s, unReg: %s", numValueOf, Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(zY));
            boolean z16 = !zY;
            e eVar = (e) this.f359267d;
            eVar.getClass();
            xj.j jVar = eVar.f359270a;
            if (z16) {
                jVar.a(true, "", null);
                return;
            }
            eVar.f359271b.getClass();
            m2.j("MicroMsg.BizPublishApiFeatureService", "openRealNameAuthPage", null);
            Intent intent = new Intent();
            StringBuilder sb6 = new StringBuilder("https://mp.weixin.qq.com/mp/appregister?action=bindcardpage&ticket=%@&newpage=1#wechat_redirec");
            sb6.append("&wechat_real_lang=" + k2.d());
            intent.putExtra("rawUrl", sb6.toString());
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            oq4.l.j(eVar.f359272c, "webview", ".ui.tools.WebViewUI", intent, null);
            jVar.a(false, "openRegisterPage", null);
        }
    }
}
