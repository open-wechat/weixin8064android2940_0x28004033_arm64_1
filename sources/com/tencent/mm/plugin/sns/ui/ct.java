package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class ct implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f158327a;

    /* renamed from: b */
    public final /* synthetic */ Context f158328b;

    /* renamed from: c */
    public final /* synthetic */ String f158329c;

    /* renamed from: d */
    public final /* synthetic */ dt f158330d;

    public ct(dt dtVar, String str, Context context, String str2) {
        this.f158330d = dtVar;
        this.f158327a = str;
        this.f158328b = context;
        this.f158329c = str2;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1");
        Context context = this.f158328b;
        dt dtVar = this.f158330d;
        if (!z16) {
            tw4.e1.S(context, context.getString(R.string.j3u));
            dtVar.f158434p.finish();
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1");
            return;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = dtVar.f158426e;
        wXMediaMessage.description = dtVar.f158428g;
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.canvasPageXml = this.f158327a;
        wXWebpageObject.webpageUrl = dtVar.f158429h;
        wXMediaMessage.mediaObject = wXWebpageObject;
        int i17 = SnsTransparentUI.f157754f;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI");
        SnsTransparentUI snsTransparentUI = dtVar.f158434p;
        Map map = snsTransparentUI.f157755e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI");
        String str2 = dtVar.f158427f;
        if (!((HashMap) map).containsKey(str2)) {
            com.tencent.mm.sdk.platformtools.z2.a(str2);
            mx3.t0.b("adId", dtVar.f158427f, false, 1000000001, 0, new bt(this, wXMediaMessage, str));
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI");
        Map map2 = snsTransparentUI.f157755e;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI");
        Bitmap bitmap = (Bitmap) ((HashMap) map2).get(str2);
        if (bitmap != null && !bitmap.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("SnsTransparentUI", "thumb image is not null", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
        }
        SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
        dl.jt jtVar = sendAppMsgEvent.f52091g;
        jtVar.f213309a = wXMediaMessage;
        String str3 = this.f158329c;
        jtVar.f213312d = str3;
        jtVar.f213313e = 49;
        jtVar.f213314f = "";
        jtVar.f213315g = "";
        jtVar.f213326r = dtVar.f158430i;
        sendAppMsgEvent.e();
        if (!TextUtils.isEmpty(str)) {
            SendMsgEvent sendMsgEvent = new SendMsgEvent();
            dl.mt mtVar = sendMsgEvent.f52094g;
            mtVar.f213611a = str3;
            mtVar.f213612b = str;
            mtVar.f213613c = nt0.b2.A(str3);
            mtVar.f213614d = 0;
            sendMsgEvent.e();
        }
        StringBuilder sb6 = new StringBuilder("openAdCanvasPage doTransmit confirm dialog in SnsTransparentUI, uxInfo is ");
        String str4 = dtVar.f158431m;
        sb6.append(str4);
        sb6.append(", selfUserName is ");
        sb6.append(dtVar.f158432n);
        sb6.append(", sendUserName is ");
        sb6.append(str3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdNativeLandingPagesUI.uxInfo", sb6.toString(), null);
        bw3.a.b(str3, str4, dtVar.f158433o);
        tw4.e1.S(context, context.getString(R.string.yi));
        snsTransparentUI.finish();
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1");
    }
}
