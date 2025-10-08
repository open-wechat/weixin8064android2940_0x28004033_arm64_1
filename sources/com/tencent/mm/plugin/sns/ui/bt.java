package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class bt implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f158240a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f158241b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ct f158242c;

    public bt(ct ctVar, WXMediaMessage wXMediaMessage, String str) {
        this.f158242c = ctVar;
        this.f158240a = wXMediaMessage;
        this.f158241b = str;
    }

    @Override // mx3.e0
    public void b(String str) throws Throwable {
        String str2 = this.f158241b;
        ct ctVar = this.f158242c;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1$1");
        try {
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
            dt dtVar = ctVar.f158330d;
            String str3 = ctVar.f158329c;
            dt dtVar2 = ctVar.f158330d;
            SnsTransparentUI snsTransparentUI = dtVar.f158434p;
            int i16 = SnsTransparentUI.f157754f;
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI");
            Map map = snsTransparentUI.f157755e;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI");
            ((HashMap) map).put(dtVar2.f158427f, bitmapF);
            WXMediaMessage wXMediaMessage = this.f158240a;
            if (bitmapF != null && !bitmapF.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("SnsTransparentUI", "thumb image is not null", null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapF.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
            }
            SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
            dl.jt jtVar = sendAppMsgEvent.f52091g;
            jtVar.f213309a = wXMediaMessage;
            jtVar.f213312d = str3;
            jtVar.f213313e = 49;
            jtVar.f213314f = "";
            jtVar.f213315g = "";
            jtVar.f213326r = dtVar2.f158430i;
            sendAppMsgEvent.e();
            if (!TextUtils.isEmpty(str2)) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                dl.mt mtVar = sendMsgEvent.f52094g;
                mtVar.f213611a = str3;
                mtVar.f213612b = str2;
                mtVar.f213613c = nt0.b2.A(str3);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsAdNativeLandingPagesUI.uxInfo", "openAdCanvasPage doTransmit confirm dialog download ad img callback in SnsTransparentUI, uxInfo is " + dtVar2.f158431m + ", selfUserName is " + dtVar2.f158432n + ", sendUserName is " + str3, null);
            bw3.a.b(str3, dtVar2.f158431m, dtVar2.f158433o);
            Context context = ctVar.f158328b;
            tw4.e1.S(context, context.getString(R.string.f46532yi));
            dtVar2.f158434p.finish();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsTransparentUI", "this has a error : " + e16.toString(), null);
            ctVar.f158330d.f158434p.finish();
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1$1");
        ct ctVar = this.f158242c;
        Context context = ctVar.f158328b;
        tw4.e1.S(context, context.getString(R.string.j3u));
        ctVar.f158330d.f158434p.finish();
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.SnsTransparentUI$1$1$1");
    }
}
