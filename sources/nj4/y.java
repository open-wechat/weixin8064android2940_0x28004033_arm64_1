package nj4;

import android.content.Context;
import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.k1;
import dl.jt;
import dl.mt;
import ds.i0;
import dv0.t1;
import dv0.u1;
import dv0.v1;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import nt0.b2;
import org.json.JSONObject;
import tw4.e1;
import vr.r1;

/* loaded from: classes7.dex */
public abstract class y {
    public static final void a(Context context, String appId, String toUser, JSONObject data, String appendText) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(appendText, "appendText");
        Bitmap bitmapFa = ((c30.i) ((d30.z) n0.c(d30.z.class))).fa(data.optString("img_url"));
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = data.optString("link");
        wXWebpageObject.extInfo = data.optString("review_data");
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.mediaObject = wXWebpageObject;
        wXMediaMessage.title = data.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        wXMediaMessage.description = data.optString("desc");
        if (bitmapFa != null && !bitmapFa.isRecycled()) {
            m2.j("MicroMsg.SendAppMsgUtil", "thumb image is not null", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapFa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
        }
        ((cs.c) ((i0) n0.c(i0.class))).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(appId);
        SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
        jt jtVar = sendAppMsgEvent.f52091g;
        jtVar.f213309a = wXMediaMessage;
        jtVar.f213310b = appId;
        jtVar.f213311c = mVarG == null ? "" : mVarG.field_appName;
        jtVar.f213312d = toUser;
        jtVar.f213313e = 2;
        if (x8.K0(data.optString("src_username"))) {
            jtVar.f213316h = null;
        } else {
            jtVar.f213314f = data.optString("src_username");
            jtVar.f213315g = data.optString("src_displayname");
        }
        jtVar.f213317i = data.optString("shareUrl");
        jtVar.f213318j = data.optString("currentUrl");
        jtVar.f213319k = data.optString("preVerifyAppId");
        sendAppMsgEvent.e();
        if (!x8.K0(appendText)) {
            ((a15.a) ((r1) n0.c(r1.class))).getClass();
            HashMap mapA = k1.a(appendText);
            if (!d3.E4(toUser) || mapA == null) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                mtVar.f213611a = toUser;
                mtVar.f213612b = appendText;
                mtVar.f213613c = b2.A(toUser);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
            } else if (v1.a(toUser)) {
                t1 t1VarB = u1.b(toUser, null, 2, null);
                t1VarB.e(appendText);
                t1VarB.i(b2.A(toUser));
                t1VarB.f216435f = 1;
                t1VarB.f216437h = mapA;
                t1.d(t1VarB, null, 1, null);
            } else {
                t1 t1VarB2 = u1.b(toUser, null, 2, null);
                t1VarB2.h(toUser);
                t1VarB2.e(appendText);
                t1VarB2.i(b2.A(toUser));
                t1VarB2.f216435f = 1;
                t1VarB2.f216437h = mapA;
                t1VarB2.f216438i = 5;
                t1VarB2.a().a();
            }
        }
        if (data.optBoolean("showHasSendTips")) {
            e1.S(context, context.getResources().getString(R.string.fw6));
        } else {
            e1.S(context, context.getResources().getString(R.string.f46532yi));
        }
    }
}
