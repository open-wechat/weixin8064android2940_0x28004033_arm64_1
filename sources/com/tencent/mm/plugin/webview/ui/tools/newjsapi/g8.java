package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes6.dex */
public final class g8 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g8 f175990d = new g8();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWebOnPC", "handleMsg!", null);
        String str = (String) msg.f247333a.get(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (str == null) {
            str = "";
        }
        String str2 = (String) msg.f247333a.get("url");
        String str3 = str2 != null ? str2 : "";
        boolean z16 = str3.length() == 0;
        gj4.g gVar = env.f247399d;
        if (z16) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail. url is nil or empty!", null);
            return true;
        }
        if (!((mx2.i) bv4.n0.c(mx2.i.class)).of()) {
            gVar.c(msg.f247558c, msg.f247564i + "fail. canSendOpenCommand return fail!", null);
            return true;
        }
        if (e()) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail. call too frequently!", null);
            return true;
        }
        if (str.length() == 0) {
            str = str3;
        }
        HandOffURL handOffURL = new HandOffURL(str, str3, "", 0, null, null, null, null, 248, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWebOnPC", "openUrlOnPc Success(send success) url:" + str3 + ", title:" + str, null);
        ((mx2.i) bv4.n0.c(mx2.i.class)).F5(handOffURL);
        gVar.c(msg.f247558c, msg.f247564i + ":success", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return i61.e1.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "openWebOnPC";
    }

    public final boolean e() {
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_liteapp_open_web_on_pc_total_per_day, 10);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWebOnPC", "limit count:" + iSa, null);
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWebOnPC", "currentDateString:" + str, null);
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_WEBVIEW_JSAPI_OPENWEBONPC_LAST_TIME_STRING;
        String strV = r2VarD.v(y2Var, "1970-01-01");
        kotlin.jvm.internal.o.e(strV, "null cannot be cast to non-null type kotlin.String");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWebOnPC", "lastCalledTime:".concat(strV), null);
        com.tencent.mm.storage.r2 r2VarD2 = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var2 = com.tencent.mm.storage.y2.USERINFO_WEBVIEW_JSAPI_OPENWEBONPC_CALLED_COUNT_INT;
        Object objM = r2VarD2.m(y2Var2, 0);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWebOnPC", "calledCount:" + iIntValue, null);
        if (!kotlin.jvm.internal.o.b(str, strV)) {
            iIntValue = 0;
        }
        if (iIntValue < iSa) {
            rg0.j1.u().d().x(y2Var2, Integer.valueOf(iIntValue + 1));
            rg0.j1.u().d().x(y2Var, str);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWebOnPC", "calledcount:" + iIntValue + " >= limit:" + iSa, null);
        return true;
    }
}
