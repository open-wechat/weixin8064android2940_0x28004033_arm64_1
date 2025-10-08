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
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes7.dex */
public class tc implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f160646a;

    /* renamed from: b */
    public final /* synthetic */ Context f160647b;

    public tc(uc ucVar, String str, Context context) {
        this.f160646a = str;
        this.f160647b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmapA;
        SnsMethodCalculate.markStartTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$1$1$1");
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$1$1$1");
            return;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        wXMediaMessage.title = "test title";
        wXMediaMessage.description = "test desc";
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.canvasPageXml = "<xml></xml>";
        wXWebpageObject.webpageUrl = "http://www.baidu.com/";
        wXMediaMessage.mediaObject = wXWebpageObject;
        SnsMethodCalculate.markStartTimeMs("getBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        String str2 = vj0.b.D() + "/sns_ad_landingpages";
        StringBuilder sb6 = new StringBuilder("adId_image_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b("http://mmsns.qpic.cn/mmsns/pUBe8EmICSCsszwvTNz7XO46mx3SDurmV95hHIeQvib0AEVBGYU02Mg/150".getBytes()));
        String str3 = str2 + "/" + sb6.toString();
        if (com.tencent.mm.vfs.w6.k(str3)) {
            bitmapA = com.tencent.mm.sdk.platformtools.j.a(str3, 1.0f);
            SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        } else {
            SnsMethodCalculate.markEndTimeMs("getBitmap", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
            bitmapA = null;
        }
        if (bitmapA != null && !bitmapA.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SnsAdNativieLandingTestUI", "thumb image is not null", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapA.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
        }
        SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
        dl.jt jtVar = sendAppMsgEvent.f52091g;
        jtVar.f213309a = wXMediaMessage;
        String str4 = this.f160646a;
        jtVar.f213312d = str4;
        jtVar.f213313e = 49;
        jtVar.f213314f = "";
        jtVar.f213315g = "";
        sendAppMsgEvent.e();
        if (!TextUtils.isEmpty(str)) {
            SendMsgEvent sendMsgEvent = new SendMsgEvent();
            dl.mt mtVar = sendMsgEvent.f52094g;
            mtVar.f213611a = str4;
            mtVar.f213612b = str;
            mtVar.f213613c = nt0.b2.A(str4);
            mtVar.f213614d = 0;
            sendMsgEvent.e();
        }
        Context context = this.f160647b;
        tw4.e1.S(context, context.getString(R.string.yi));
        SnsMethodCalculate.markEndTimeMs("onDialogClick", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingTestUI$1$1$1");
    }
}
