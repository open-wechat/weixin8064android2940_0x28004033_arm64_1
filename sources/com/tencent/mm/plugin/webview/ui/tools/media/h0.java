package com.tencent.mm.plugin.webview.ui.tools.media;

import android.os.Bundle;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.pluginsdk.model.app.o3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.jt;
import dl.mt;
import kotlin.Metadata;
import nt0.b2;
import nt0.i2;
import nt0.k2;
import wq4.gd;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/media/h0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/media/MpVideoDataParcelable;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes7.dex */
final class h0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        MpVideoDataParcelable data = (MpVideoDataParcelable) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        gd gdVar = data.f175674h;
        boolean z16 = false;
        if (gdVar == null) {
            m2.s("MicroMsg.MPVideoTransmit", "doSendAppMsg msgInfo is null", null);
        } else {
            o3 o3Var = new o3();
            o3Var.webpageUrl = gdVar.f399822o;
            WXMediaMessage wXMediaMessage = new WXMediaMessage();
            wXMediaMessage.mediaObject = o3Var;
            wXMediaMessage.title = gdVar.f399817g;
            wi4.a.a(new i0(gdVar));
            SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
            jt jtVar = sendAppMsgEvent.f52091g;
            jtVar.f213309a = wXMediaMessage;
            jtVar.f213312d = data.f175670d;
            jtVar.f213313e = 2;
            jtVar.f213314f = gdVar.f399823p;
            jtVar.f213315g = gdVar.f399824q;
            try {
                String str = gdVar.f399825r;
                boolean z17 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                jtVar.f213320l = str;
                String strA = k2.a(str);
                i2 i2VarC = k2.d().c(strA, true);
                kotlin.jvm.internal.o.d(i2VarC);
                i2VarC.i("sendAppMsgScene", 2);
                i2VarC.i("preChatName", gdVar.f399826s);
                i2VarC.i("prePublishId", gdVar.f399825r);
                i2VarC.i("preUsername", gdVar.f399827t);
                i2VarC.i("_DATA_CENTER_ITEM_SHOW_TYPE", -1);
                i2VarC.i("_tmpl_webview_transfer_scene", 11);
                i2VarC.i("_DATA_CENTER_VID", gdVar.f399816f);
                i2VarC.i("_DATA_CENTER__DULATION", Integer.valueOf(gdVar.f399819i));
                i2VarC.i("_DATA_CENTER_VIDEO_WIDTH", Integer.valueOf(gdVar.f399820m));
                i2VarC.i("_DATA_CENTER_VIDEO_HEIGHT", Integer.valueOf(gdVar.f399821n));
                i2VarC.i("_DATA_CENTER_COVER_URL", gdVar.f399818h);
                i2VarC.i("_DATA_CENTER_VIDEO_PLAY_URL", gdVar.f399815e);
                i2VarC.i("_DATA_CENTER_VIDEO_MP_URL", gdVar.f399814d);
                i2VarC.i("_DATA_CENTER_IS_MP_SHARE_VIDEO", Boolean.TRUE);
                jtVar.f213325q = strA;
            } catch (Exception e16) {
                m2.e("MicroMsg.MPVideoTransmit", "init bunddata failed : %s", e16.getMessage());
            }
            boolean zE = sendAppMsgEvent.e();
            if (!x8.K0(data.f175672f)) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                String str2 = data.f175670d;
                mt mtVar = sendMsgEvent.f52094g;
                mtVar.f213611a = str2;
                mtVar.f213612b = data.f175672f;
                mtVar.f213613c = b2.A(str2);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
            }
            z16 = zE;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("ret", z16);
        callback.a(bundle);
    }
}
