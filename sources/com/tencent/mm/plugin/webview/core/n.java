package com.tencent.mm.plugin.webview.core;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import wq4.rz2;
import wq4.sz2;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171862d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q0 q0Var) {
        super(0);
        this.f171862d = q0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String str;
        String str2;
        String str3;
        q0 q0Var = this.f171862d;
        MMWebView mMWebView = q0Var.f171880a;
        String str4 = "";
        if (mMWebView.f197975t) {
            String url = mMWebView.getUrl();
            if (url == null) {
                url = "";
            }
            q0Var.R0(url);
        }
        if (!q0Var.v0()) {
            c3 c3Var = (c3) q0Var;
            c3Var.o1();
            byte[] byteArrayExtra = c3Var.d0().getByteArrayExtra("key_scan_qr_code_get_a8key_req");
            byte[] byteArrayExtra2 = c3Var.d0().getByteArrayExtra("key_scan_qr_code_get_a8key_resp");
            if (byteArrayExtra != null && byteArrayExtra2 != null) {
                com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "set outer get A8key result", null);
                com.tencent.mm.plugin.webview.permission.d dVarP = c3Var.P();
                dVarP.getClass();
                if (byteArrayExtra.length > 0 && byteArrayExtra2.length > 0) {
                    rz2 rz2Var = new rz2();
                    sz2 sz2Var = new sz2();
                    try {
                        rz2Var.parseFrom(byteArrayExtra);
                        sz2Var.parseFrom(byteArrayExtra2);
                        dVarP.f173343q = rz2Var.f409408i.f406577d;
                    } catch (Exception unused) {
                    }
                    if (x8.K0(dVarP.f173343q) || sz2Var.f410298d == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuggageGetA8Key", "ReqUrl or FullUrl is null", null);
                    } else {
                        dVarP.f173344r = sz2Var;
                        dVarP.f173345s = rz2Var;
                    }
                }
            }
            String stringExtra = c3Var.d0().getStringExtra("geta8key_username");
            String stringExtra2 = c3Var.d0().getStringExtra("msgUsername");
            String stringExtra3 = c3Var.d0().getStringExtra("serverMsgID");
            int intExtra = c3Var.d0().getIntExtra("geta8key_msg_scene", 0);
            int intExtra2 = c3Var.d0().getIntExtra("weapp_scene", 0);
            String stringExtra4 = c3Var.d0().getStringExtra("weapp_scene_note");
            String stringExtra5 = c3Var.d0().getStringExtra("weapp_username");
            com.tencent.mm.plugin.webview.permission.d dVarP2 = c3Var.P();
            dVarP2.getClass();
            dVarP2.f173348v = stringExtra2 == null ? "" : stringExtra2;
            c3Var.P().f173330d = c3Var.d0().getStringExtra("kReferrer");
            c3Var.P().A = stringExtra3;
            com.tencent.mm.plugin.webview.permission.d dVarP3 = c3Var.P();
            dVarP3.getClass();
            dVarP3.f173332f = stringExtra == null ? "" : stringExtra;
            c3Var.P().f173349w = intExtra;
            c3Var.P().f173350x = intExtra2;
            c3Var.P().f173351y = stringExtra4;
            com.tencent.mm.plugin.webview.permission.d dVarP4 = c3Var.P();
            dVarP4.getClass();
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            dVarP4.f173352z = stringExtra5;
            c3Var.P().f173329c = c3Var.k0(stringExtra);
            c3Var.P().f173333g = c3Var.d0().getStringExtra("geta8key_open_webview_appid");
            c3Var.P().f173331e = 0;
            c3Var.P().f173335i = c3Var.d0().getByteArrayExtra("geta8key_cookie");
            c3Var.P().f173341o = c3Var.d0().getIntExtra("key_wallet_region", 0);
            com.tencent.mm.plugin.webview.permission.d dVarP5 = c3Var.P();
            String stringExtra6 = c3Var.d0().getStringExtra("key_function_id");
            dVarP5.getClass();
            if (stringExtra6 == null) {
                stringExtra6 = "";
            }
            dVarP5.f173334h = stringExtra6;
            c3Var.P().F = c3Var.d0().getIntExtra("KMsgType", 0);
            c3Var.P().G = c3Var.d0().getIntExtra("KAppMsgType", 0);
            int intExtra3 = c3Var.d0().getIntExtra("geta8key_session_id", 0);
            if (intExtra3 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "set requestid:" + intExtra3, null);
                c3Var.P().f173336j = intExtra3;
            }
            int intExtra4 = c3Var.d0().getIntExtra("geta8key_init_request_id", 0);
            if (intExtra4 != 0) {
                com.tencent.mm.sdk.platformtools.m2.j(c3Var.o1(), "set initRequestId:" + intExtra4, null);
                c3Var.P().f173337k = intExtra4;
            }
            if (stringExtra2 == null || stringExtra2.length() == 0) {
                com.tencent.mm.plugin.webview.permission.d dVarP6 = c3Var.P();
                rz2 rz2Var2 = c3Var.P().f173345s;
                if (rz2Var2 == null || (str3 = rz2Var2.G) == null) {
                    str3 = "";
                }
                dVarP6.getClass();
                dVarP6.f173348v = str3;
            }
            if (stringExtra == null || stringExtra.length() == 0) {
                com.tencent.mm.plugin.webview.permission.d dVarP7 = c3Var.P();
                rz2 rz2Var3 = c3Var.P().f173345s;
                if (rz2Var3 == null || (str2 = rz2Var3.f409412p) == null) {
                    str2 = "";
                }
                dVarP7.getClass();
                dVarP7.f173332f = str2;
            }
            if (stringExtra3 == null || stringExtra3.length() == 0) {
                com.tencent.mm.plugin.webview.permission.d dVarP8 = c3Var.P();
                rz2 rz2Var4 = c3Var.P().f173345s;
                if (rz2Var4 != null && (str = rz2Var4.H) != null) {
                    str4 = str;
                }
                dVarP8.A = str4;
            }
            q0Var.I0();
            q0Var.S0();
        }
        return oh5.f0.f319900a;
    }
}
