package wi1;

import android.content.Intent;
import com.tencent.mm.plugin.biz.scheme.BizComSchIntermediateUI;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.io.IOException;
import wq4.sx;

/* loaded from: classes4.dex */
public final class e extends a {
    public e() {
        q[] qVarArr = q.f392200d;
    }

    @Override // wi1.g
    public boolean a(BizComSchIntermediateUI ui6, b context, com.tencent.mm.protobuf.g actionBuffer, com.tencent.mm.protobuf.g gVar, String str) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(actionBuffer, "actionBuffer");
        l lVar = l.f392195a;
        if (!lVar.a(c.f392191e, context, lVar.b())) {
            return false;
        }
        sx sxVar = new sx();
        try {
            sxVar.parseFrom(actionBuffer.g());
            m2.j("MicroMsg.BizSchemeH5NoLoginPage", "urlActionBuffer.url:" + sxVar.f410257d, null);
            Intent intent = new Intent();
            intent.putExtra("rawUrl", sxVar.f410257d);
            intent.putExtra("showShare", false);
            intent.putExtra("KRightBtn", true);
            intent.putExtra("show_bottom", false);
            intent.putExtra("needRedirect", false);
            intent.putExtra("neverGetA8Key", true);
            intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
            intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
            oq4.l.j(ui6, "webview", ".ui.tools.WebViewUI", intent, null);
            r3 r3Var = ui6.f88458i;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            return true;
        } catch (IOException e16) {
            m2.e("MicroMsg.BizSchemeH5NoLoginPage", "e = " + e16.getMessage(), null);
            return false;
        }
    }
}
