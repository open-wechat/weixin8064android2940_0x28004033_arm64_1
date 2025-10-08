package com.tencent.mm.plugin.base.stub;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.pluginsdk.model.app.ReportUtil$ReportArgs;
import com.tencent.mm.pluginsdk.model.app.d5;
import com.tencent.mm.repairer.config.biztimeline.RepairerConfigOpenSDKWechatAuthBlock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.nd;
import com.tencent.mm.ui.chatting.rd;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.util.ArrayList;
import java.util.Collections;
import nt0.y9;
import rg0.j1;

/* loaded from: classes7.dex */
public class m implements y9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UIEntryStub f88353a;

    public m(UIEntryStub uIEntryStub) {
        this.f88353a = uIEntryStub;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        WXImageObject wXImageObject;
        vt2.b1 b1VarA;
        UIEntryStub uIEntryStub = this.f88353a;
        if (sVar == null) {
            uIEntryStub.finish();
            return;
        }
        m2.j("MicroMsg.UIEntryStub", "onResume mHasHandled: %b", Boolean.valueOf(uIEntryStub.f88191g));
        if (uIEntryStub.f88191g) {
            return;
        }
        uIEntryStub.f88191g = true;
        Bundle extras = uIEntryStub.f88190f.getExtras();
        if (uIEntryStub.isFinishing() || extras == null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(extras == null);
            m2.e("MicroMsg.UIEntryStub", "handleWXAppMessage fail data null:%b", objArr);
            uIEntryStub.finish();
            return;
        }
        uIEntryStub.f88188d = extras.getString(ConstantsAPI.APP_PACKAGE);
        uIEntryStub.f88189e = extras.getInt(ConstantsAPI.SDK_VERSION);
        String string = extras.getString(ConstantsAPI.CONTENT);
        if (x8.K0(string)) {
            m2.e("MicroMsg.UIEntryStub", "content is null", null);
            uIEntryStub.finish();
            return;
        }
        String queryParameter = Uri.parse(string).getQueryParameter("appid");
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
        if (com.tencent.mm.pluginsdk.model.app.w.s(queryParameter) && (b1VarA = vt2.a1.a()) != null) {
            ((com.tencent.mm.plugin.game.h0) b1VarA).sa(uIEntryStub, queryParameter, uIEntryStub.f88188d);
        }
        int i16 = extras.getInt("_wxapi_command_type");
        try {
            extras.putBoolean("SendAppMessageWrapper_NoNeedStayInWeixin", false);
        } catch (Throwable unused) {
        }
        m2.j("MicroMsg.UIEntryStub", "handle wxapp message: " + uIEntryStub.f88188d + ", sdkver=" + uIEntryStub.f88189e + ", cmd=" + i16, null);
        if (i16 != 1) {
            if (i16 == 2) {
                SendMessageToWX.Req req = new SendMessageToWX.Req(extras);
                WXMediaMessage wXMediaMessage = req.message;
                if (wXMediaMessage != null && wXMediaMessage.getType() == 2 && (wXImageObject = (WXImageObject) req.message.mediaObject) != null && !wXImageObject.checkArgs()) {
                    m2.e("MicroMsg.UIEntryStub", "dealSendMsgToWx fail, WXImageObject checkArgs fail, maybe use deprecated field imageUrl", null);
                    d5.c(uIEntryStub, d5.a(uIEntryStub.getIntent().getExtras(), -5), true, false);
                    uIEntryStub.finish();
                    return;
                }
                WXMediaMessage wXMediaMessage2 = req.message;
                if (wXMediaMessage2 != null && wXMediaMessage2.getType() == 38) {
                    int i17 = req.scene;
                    if (!(i17 == 1 || i17 == 3 || i17 == 4 || i17 == 0)) {
                        m2.e("MicroMsg.UIEntryStub", "dealSendMsgToWx fail, video file object only supported share to timeline/chat", null);
                        d5.c(uIEntryStub, d5.a(uIEntryStub.getIntent().getExtras(), -5), true, false);
                        uIEntryStub.finish();
                        return;
                    }
                }
                int i18 = req.scene;
                if (i18 == 1 || i18 == 4) {
                    m2.j("MicroMsg.UIEntryStub", "sendMessageToWx, req.scene = %s", Integer.valueOf(i18));
                    if (req.message.getType() != 8) {
                        new k(uIEntryStub, queryParameter, req.openId, new o(uIEntryStub, extras, req)).a();
                        return;
                    }
                    m2.e("MicroMsg.UIEntryStub", "sendMessageToWx fail, emoji does not support WXSceneTimeline", null);
                    d5.c(uIEntryStub, d5.a(uIEntryStub.getIntent().getExtras(), -5), true, false);
                    uIEntryStub.finish();
                    return;
                }
                if (i18 == 3) {
                    new k(uIEntryStub, queryParameter, req.openId, new q(uIEntryStub, extras, req)).a();
                    return;
                }
                ReportUtil$ReportArgs reportUtil$ReportArgsA = d5.a(extras, -2);
                Intent intent = new Intent(uIEntryStub, (Class<?>) SelectConversationUI.class);
                int i19 = extras.getInt("SELECT_CONVERSATION_TYPE_FROM_TRANS_LINK", 0);
                if (i19 == 4) {
                    intent.putExtra("search_range", new int[]{131072});
                } else if (i19 == 16) {
                    intent.putExtra("search_range", new int[]{131075});
                }
                intent.putExtra("scene_from", 24);
                intent.putExtra("Select_Conv_Type", 3 | i19);
                intent.putExtra("Select_Report_Args", reportUtil$ReportArgsA);
                intent.putExtra("Select_Conv_NextStep", new Intent(uIEntryStub, (Class<?>) SendAppMessageWrapperUI.class).putExtras(extras).putExtra("SendAppMessageWrapper_Scene", req.scene).putExtra("animation_pop_in", true));
                intent.putExtra("Select_App_Id", queryParameter);
                intent.putExtra("selectionconversationui_forbid_send_to_wework", true);
                intent.putExtra("Select_Open_Id", req.openId);
                if (req.message.getType() == 36 || req.message.getType() == 46) {
                    intent.putExtra("mutil_select_is_ret", !((WXMiniProgramObject) req.message.mediaObject).withShareTicket);
                } else {
                    intent.putExtra("mutil_select_is_ret", true);
                }
                if (req.message.getType() == 45) {
                    intent.putExtra("Select_Send_Card", true);
                }
                if (!j1.a() || rg0.m.s()) {
                    m2.e("MicroMsg.UIEntryStub", "not logged in, ignore", null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(uIEntryStub, arrayList.toArray(), "com/tencent/mm/plugin/base/stub/UIEntryStub", "dealSendMsgToWx", "(Lcom/tencent/mm/opensdk/modelmsg/SendMessageToWX$Req;Landroid/os/Bundle;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    uIEntryStub.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(uIEntryStub, "com/tencent/mm/plugin/base/stub/UIEntryStub", "dealSendMsgToWx", "(Lcom/tencent/mm/opensdk/modelmsg/SendMessageToWX$Req;Landroid/os/Bundle;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                }
                uIEntryStub.finish();
                return;
            }
            if (i16 != 3) {
                if (i16 == 4) {
                    if (!j1.a() || rg0.m.s()) {
                        m2.e("MicroMsg.UIEntryStub", "not logged in, ignore", null);
                    } else {
                        ht4.t0 t0Var = rd.f190100c;
                        t0Var.d(extras);
                        t0Var.c();
                    }
                }
            } else if (!j1.a() || rg0.m.s()) {
                m2.e("MicroMsg.UIEntryStub", "not logged in, ignore", null);
            } else {
                ht4.t0 t0Var2 = nd.f189801d;
                t0Var2.d(extras);
                t0Var2.c();
            }
        } else if (!j1.a() || rg0.m.s()) {
            m2.e("MicroMsg.UIEntryStub", "not logged in, ignore", null);
        } else {
            m2.j("MicroMsg.UIEntryStub", "handleWXAppMessage  COMMAND_SENDAUTH start SDKOAuthUI", null);
            Intent intentPutExtras = new Intent().putExtras(extras);
            boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigOpenSDKWechatAuthBlock()) == 1;
            if (!(true ^ ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).m()) || z16) {
                m2.j("MicroMsg.UIEntryStub", "do auth directly!", null);
                oq4.l.j(uIEntryStub, "webview", ".ui.tools.SDKOAuthUI", intentPutExtras, null);
            } else {
                m2.j("MicroMsg.UIEntryStub", "overseas user, need to do extra auth!", null);
                oq4.l.j(uIEntryStub, "webview", ".ui.tools.SDKOAuthWechatUI", intentPutExtras, null);
            }
        }
        uIEntryStub.finish();
    }
}
