package em;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import oq4.l;
import ug0.o;

@cv4.b
/* loaded from: classes.dex */
public final class a extends o implements k {
    public boolean Ca(Context context, int i16, int i17, String str) {
        if (i16 != 4) {
            return false;
        }
        m2.j("MicroMsg.CgiErrMsgFeatureService", "handleErrMsg errType:" + i16 + " errCode:" + i17 + " errMsg:" + str, null);
        if (context == null) {
            context = a3.f181960a;
        }
        tl.a aVarB = tl.a.b(str);
        if (aVarB == null) {
            return false;
        }
        if (aVarB.f365353c != 8) {
            return aVarB.c(context, null, null);
        }
        String str2 = aVarB.f365351a;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str2);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("neverGetA8Key", false);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        return true;
    }

    public void Fa(Context context, String str) {
        f0 f0Var = null;
        m2.j("MicroMsg.CgiErrMsgFeatureService", "showErrMsgToast errMsg:" + str, null);
        if (context == null) {
            context = a3.f181960a;
        }
        tl.a aVarB = tl.a.b(str);
        if (aVarB != null) {
            co.a.makeText(context, aVarB.f365352b, 1).show();
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            if (str == null) {
                str = "";
            }
            co.a.makeText(context, str, 1).show();
        }
    }
}
