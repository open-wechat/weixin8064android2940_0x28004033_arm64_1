package an3;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.v9;
import dl.jt;
import dl.mt;
import java.io.ByteArrayOutputStream;
import nt0.b2;

/* loaded from: classes7.dex */
public final class r0 implements v9 {

    /* renamed from: e */
    public static Bundle f4711e;

    /* renamed from: f */
    public static o0 f4712f;

    /* renamed from: d */
    public static final r0 f4710d = new r0();

    /* renamed from: g */
    public static final p0 f4713g = new p0();

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        String str;
        boolean zE;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        StringBuilder sb6 = new StringBuilder("onActivityResult requestCode: ");
        sb6.append(i16);
        sb6.append(", resultCode: ");
        sb6.append(i17);
        sb6.append(", data == null: ");
        sb6.append(intent == null);
        m2.j("MicroMsg.ScanBoxShareHelper", sb6.toString(), null);
        if (i16 == 1) {
            String str2 = "";
            if (i17 != -1) {
                if (i17 != 0) {
                    return;
                }
                m2.s("MicroMsg.ScanBoxShareHelper", "onShareToFriendResult cancel", null);
                Bundle bundle = f4711e;
                if (bundle == null || (string4 = bundle.getString("enter_session")) == null) {
                    string4 = "";
                }
                if (bundle == null || (string5 = bundle.getString("tab_session")) == null) {
                    string5 = "";
                }
                if (bundle != null && (string6 = bundle.getString("scan_session")) != null) {
                    str2 = string6;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21537, string5, str2, 3, string4);
                return;
            }
            o0 o0Var = f4712f;
            if (o0Var == null || o0Var.f4706a == null) {
                m2.e("MicroMsg.ScanBoxShareHelper", "onShareToFriendResult shareInfo invalid", null);
                return;
            }
            String stringExtra = intent != null ? intent.getStringExtra("Select_Conv_User") : null;
            if (stringExtra == null || stringExtra.length() == 0) {
                m2.e("MicroMsg.ScanBoxShareHelper", "onShareToFriendResult fail, toUser is null", null);
                return;
            }
            String stringExtra2 = intent.getStringExtra("custom_send_text");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            o0 o0Var2 = f4712f;
            kotlin.jvm.internal.o.d(o0Var2);
            WXMediaMessage wXMediaMessage = o0Var2.f4706a;
            o0 o0Var3 = f4712f;
            String str3 = o0Var3 != null ? o0Var3.f4707b : null;
            if (wXMediaMessage == null) {
                m2.e("MicroMsg.ScanSendAppMsgHelper", "doSendAppMessage appMsg is null", null);
                zE = false;
            } else {
                Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(str3);
                if (bitmapFa != null && !bitmapFa.isRecycled()) {
                    m2.j("MicroMsg.ScanSendAppMsgHelper", "doSendAppMessage thumbImage is not null", null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapFa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
                }
                WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage.mediaObject;
                if (iMediaObject instanceof WXWebpageObject) {
                    kotlin.jvm.internal.o.e(iMediaObject, "null cannot be cast to non-null type com.tencent.mm.opensdk.modelmsg.WXWebpageObject");
                    str = ((WXWebpageObject) iMediaObject).webpageUrl;
                } else {
                    str = "";
                }
                SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
                jt jtVar = sendAppMsgEvent.f52091g;
                jtVar.f213309a = wXMediaMessage;
                jtVar.f213310b = null;
                jtVar.f213311c = "";
                jtVar.f213312d = stringExtra;
                jtVar.f213313e = 2;
                jtVar.f213314f = null;
                jtVar.f213315g = null;
                jtVar.f213317i = str;
                jtVar.f213318j = str;
                jtVar.f213319k = null;
                zE = sendAppMsgEvent.e();
                if (!x8.K0(stringExtra2)) {
                    SendMsgEvent sendMsgEvent = new SendMsgEvent();
                    mt mtVar = sendMsgEvent.f52094g;
                    mtVar.f213611a = stringExtra;
                    mtVar.f213612b = stringExtra2;
                    mtVar.f213613c = b2.A(stringExtra);
                    mtVar.f213614d = 0;
                    sendMsgEvent.e();
                }
            }
            m2.j("MicroMsg.ScanBoxShareHelper", "onShareToFriendResult sendOk: %b", Boolean.valueOf(zE));
            if (zE) {
                rd5.u0 u0Var = rd5.t0.f344539d;
                q0 q0Var = q0.f4709d;
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.z(q0Var, 200L, false);
            }
            boolean zE4 = d3.E4(stringExtra);
            Bundle bundle2 = f4711e;
            if (zE) {
                if (bundle2 == null || (string = bundle2.getString("enter_session")) == null) {
                    string = "";
                }
                if (bundle2 == null || (string2 = bundle2.getString("tab_session")) == null) {
                    string2 = "";
                }
                if (bundle2 != null && (string3 = bundle2.getString("scan_session")) != null) {
                    str2 = string3;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21537, string2, str2, Integer.valueOf(zE4 ? 1 : 2), string);
            }
        }
    }
}
