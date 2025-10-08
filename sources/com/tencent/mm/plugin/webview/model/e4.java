package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import wq4.s34;

/* loaded from: classes9.dex */
public class e4 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ d4 f172816d;

    public e4(d4 d4Var) {
        this.f172816d = d4Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "getCdnAuthInfo, mediaId = %s", str);
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = fVar == null ? "null" : fVar.toString();
        objArr[3] = gVar != null ? gVar.toString() : "null";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "on cdn callback mediaId = %s, startRet = %d, keep_ProgressInfo = %s, keep_SceneResult = %s", objArr);
        g4 g4VarCa = com.tencent.mm.plugin.webview.modeltools.z.Ca();
        g4VarCa.getClass();
        WebViewJSSDKFileItem webViewJSSDKFileItem = null;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewJSSDKFileItemManager", "getItemByMediaID error, media id is null or nil", null);
        } else {
            Iterator it = g4VarCa.f172863a.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WebViewJSSDKFileItem webViewJSSDKFileItem2 = (WebViewJSSDKFileItem) it.next();
                String str2 = webViewJSSDKFileItem2.f172708i;
                if (str2 == null) {
                    str2 = "";
                }
                if (str2.equals(str)) {
                    webViewJSSDKFileItem = webViewJSSDKFileItem2;
                    break;
                }
            }
        }
        if (webViewJSSDKFileItem == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewFileChooserCdnService", "get item by media id failed, media is : %s", str);
            return 0;
        }
        if (i16 == -21005) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "duplicate request, ignore this request, media id is %s", str);
            return 0;
        }
        if (i16 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewFileChooserCdnService", "start failed : %d, media id is :%s", Integer.valueOf(i16), str);
            this.f172816d.g(false, i16, webViewJSSDKFileItem.f172704e, webViewJSSDKFileItem.f172708i, null, null);
            return 0;
        }
        if (fVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "progressInfo : %s", fVar.toString());
            long j16 = fVar.field_toltalLength > 0 ? (int) ((fVar.field_finishedLength * 100) / r3) : 0L;
            this.f172816d.f(webViewJSSDKFileItem.f172715s, webViewJSSDKFileItem.f172710n, (int) (j16 >= 0 ? j16 > 100 ? 100L : j16 : 0L), webViewJSSDKFileItem.f172704e, webViewJSSDKFileItem.f172708i);
            return 0;
        }
        if (gVar != null) {
            int i17 = gVar.field_retCode;
            if (i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewFileChooserCdnService", "cdntra clientid:%s sceneResult.retCode:%d sceneResult[%s]", str, Integer.valueOf(i17), gVar);
                this.f172816d.g(false, gVar.field_retCode, webViewJSSDKFileItem.f172704e, webViewJSSDKFileItem.f172708i, null, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "cdn trans suceess, media id : %s, item.mediaId : %s, item.localId: %s", str, webViewJSSDKFileItem.f172708i, webViewJSSDKFileItem.f172704e);
                webViewJSSDKFileItem.e(gVar);
                if (webViewJSSDKFileItem.f172715s && webViewJSSDKFileItem.f172717u) {
                    d4 d4Var = this.f172816d;
                    d4Var.getClass();
                    s34 s34Var = new s34();
                    f4 f4Var = webViewJSSDKFileItem.f172714r;
                    s34Var.f409566e = f4Var.field_aesKey;
                    s34Var.f409568g = f4Var.field_fileLength;
                    s34Var.f409565d = f4Var.field_fileId;
                    s34Var.f409567f = webViewJSSDKFileItem.c();
                    s34Var.f409569h = webViewJSSDKFileItem.b();
                    rg0.j1.d().a(1034, d4Var);
                    rg0.j1.d().g(new p1(webViewJSSDKFileItem.f172703d, webViewJSSDKFileItem.f172704e, s34Var));
                } else {
                    this.f172816d.g(true, 0, webViewJSSDKFileItem.f172704e, webViewJSSDKFileItem.f172707h, webViewJSSDKFileItem.f172714r.field_fileUrl, gVar.field_thumbUrl);
                }
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewFileChooserCdnService", "decodePrepareResponse, mediaId = %s", str);
        return null;
    }
}
