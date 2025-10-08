package a01;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import kotlin.jvm.internal.o;
import oq4.l;
import r53.b4;
import vn.w0;

/* loaded from: classes.dex */
public final class e implements b4 {

    /* renamed from: d, reason: collision with root package name */
    public static d f56d;

    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        if (o.b(str, "showpolicylist")) {
            d dVar = new d(this);
            f56d = dVar;
            if (map != null) {
                dVar.f48a = (String) map.get(".sysmsg.showpolicylist.policylist_url");
                d dVar2 = f56d;
                if (dVar2 != null) {
                    dVar2.f49b = (String) map.get(".sysmsg.showpolicylist.policylist_list");
                }
                d dVar3 = f56d;
                if (dVar3 != null) {
                    dVar3.f50c = (String) map.get(".sysmsg.showpolicylist.policylist_ticket");
                }
                d dVar4 = f56d;
                if (dVar4 != null) {
                    dVar4.f51d = (String) map.get(".sysmsg.showpolicylist.deviceid");
                }
                d dVar5 = f56d;
                if (dVar5 != null) {
                    dVar5.f52e = (String) map.get(".sysmsg.showpolicylist.doublecheck_content");
                }
                d dVar6 = f56d;
                if (dVar6 != null) {
                    dVar6.f53f = (String) map.get(".sysmsg.showpolicylist.doublecheck_cancel");
                }
                d dVar7 = f56d;
                if (dVar7 != null) {
                    dVar7.f54g = (String) map.get(".sysmsg.showpolicylist.doublecheck_ok");
                }
                d dVar8 = f56d;
                if (dVar8 != null) {
                    dVar8.f55h = x8.O((String) map.get(".sysmsg.showpolicylist.hideclosebtn"), 0) == 1;
                }
            }
            d dVar9 = f56d;
            if (dVar9 != null) {
                m2.j("MicroMsg.Account.AccountComplianceReceiver", "showpolicylist onNewXmlReceived url:" + dVar9.f48a + " list:" + dVar9.f49b + " ticket:" + dVar9.f50c + " hideCloseBtn:" + dVar9.f55h, null);
                if (x8.K0(dVar9.f48a) || !vc5.h.f380943a.a(dVar9.f51d, w0.k(), "showpolicylist", false)) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("close_dialog_title", "");
                String str2 = dVar9.f52e;
                if (str2 == null) {
                    str2 = "";
                }
                bundle.putString("close_dialog_msg", str2);
                String str3 = dVar9.f54g;
                if (str3 == null) {
                    str3 = "";
                }
                bundle.putString("close_dialog_ok", str3);
                String str4 = dVar9.f53f;
                bundle.putString("close_dialog_cancel", str4 != null ? str4 : "");
                bundle.putBoolean("close_dialog_ok_close", false);
                Bundle bundle2 = new Bundle();
                bundle2.putInt("key_close_action", 1);
                bundle2.putBoolean("hide_close_btn", dVar9.f55h);
                bundle2.putBundle("key_close_data", bundle);
                bundle2.putBoolean("hide_option_menu", true);
                bundle2.putBoolean("KRightBtn", true);
                bundle2.putBoolean("KPopUpTransition", true);
                bundle2.putBoolean("open_custom_style_url", true);
                Context context = a3.f181960a;
                String str5 = dVar9.f48a;
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str5);
                intent.putExtra("showShare", false);
                intent.putExtra("show_bottom", false);
                intent.putExtra("needRedirect", false);
                intent.putExtra("neverGetA8Key", false);
                intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
                intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
                intent.putExtras(bundle2);
                l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            }
        }
    }
}
