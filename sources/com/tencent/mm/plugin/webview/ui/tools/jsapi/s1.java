package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class s1 implements com.tencent.mm.plugin.webview.modeltools.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y0 f175264b;

    public s1(y0 y0Var, gj4.y2 y2Var) {
        this.f175264b = y0Var;
        this.f175263a = y2Var;
    }

    @Override // com.tencent.mm.plugin.webview.modeltools.s
    public void a(String str) {
        int i16 = y0.E1;
        int i17 = y0.G1;
        y0 y0Var = this.f175264b;
        y0Var.l5(i16, i17);
        y0Var.j5(this.f175263a, "chooseIdCard:fail", null);
    }

    @Override // com.tencent.mm.plugin.webview.modeltools.s
    public void b(String str) {
        int i16 = y0.E1;
        int i17 = y0.G1;
        y0 y0Var = this.f175264b;
        y0Var.l5(i16, i17);
        y0Var.j5(this.f175263a, "chooseIdCard:cancel", null);
    }

    @Override // com.tencent.mm.plugin.webview.modeltools.s
    public void c(String str, JSONObject jSONObject, Bitmap bitmap) {
        gj4.y2 y2Var = this.f175263a;
        y0 y0Var = this.f175264b;
        if (bitmap == null) {
            y0Var.j5(y2Var, "chooseIdCard:fail", null);
            return;
        }
        try {
            String str2 = vj0.b.e() + "tmpScanLicense/";
            if (com.tencent.mm.vfs.w6.k(str2)) {
                com.tencent.mm.vfs.w6.f(str2);
            }
            com.tencent.mm.vfs.w6.v(str2);
            com.tencent.mm.vfs.w6.u(str2);
            String str3 = str2 + System.currentTimeMillis() + ResourcesUtils.JPG;
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str3, true);
            WebViewJSSDKFileItem webViewJSSDKFileItemD = com.tencent.mm.plugin.webview.model.h4.d(str3);
            com.tencent.mm.plugin.webview.modeltools.z.Ca().a(webViewJSSDKFileItemD);
            HashMap map = new HashMap();
            map.put("sourceType", "scan");
            map.put(gl.d4.COL_LOCALID, webViewJSSDKFileItemD.f172704e);
            int i16 = y0.E1;
            y0Var.l5(i16, y0.I1);
            y0Var.l5(i16, y0.H1);
            y0Var.j5(y2Var, "chooseIdCard:ok", map);
        } catch (Exception e16) {
            y0Var.l5(y0.E1, y0.G1);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "save scan license error: %s", e16.getMessage());
            y0Var.j5(y2Var, "chooseIdCard:fail", null);
        }
    }
}
