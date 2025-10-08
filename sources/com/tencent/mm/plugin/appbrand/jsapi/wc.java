package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.util.Base64;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public class wc {

    /* renamed from: j */
    public static final Set f78791j;

    /* renamed from: a */
    public JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult f78792a;

    /* renamed from: b */
    public com.tencent.mm.ui.widget.dialog.i1 f78793b;

    /* renamed from: c */
    public final com.tencent.mm.plugin.appbrand.page.h7 f78794c;

    /* renamed from: d */
    public final String f78795d;

    /* renamed from: e */
    public final String f78796e;

    /* renamed from: f */
    public final Rect f78797f;

    /* renamed from: g */
    public w80.g2 f78798g;

    /* renamed from: h */
    public final c65.a f78799h = new wc$$a(this);

    /* renamed from: i */
    public final r11.f f78800i = new cd(this);

    static {
        HashSet hashSet = new HashSet();
        f78791j = hashSet;
        hashSet.add(3);
    }

    public wc(com.tencent.mm.plugin.appbrand.page.h7 h7Var, String str, String str2, Rect rect) {
        this.f78794c = h7Var;
        this.f78795d = str;
        this.f78796e = str2;
        this.f78797f = rect;
        w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
        Context f139119d = h7Var.getF139119d();
        dd ddVar = new dd(this);
        ((v80.q2) n2Var).getClass();
        this.f78798g = new ScanCodeSheetItemLogic(f139119d, ddVar);
    }

    public static void a(wc wcVar) {
        wcVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "processQRCodeResultLogic", null);
        JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult = wcVar.f78792a;
        if (jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult == null || com.tencent.mm.sdk.platformtools.x8.K0(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult.f74219d)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "processQRCodeResultLogic result nil", null);
            return;
        }
        JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest = new JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest();
        jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74195d = wcVar.f78792a;
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = wcVar.f78794c;
        jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74196e = h7Var.getAppId();
        jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74197f = h7Var.e1();
        jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74198g = h7Var.T1().D1();
        if (h7Var.T1() != null && h7Var.T1().a0() != null && h7Var.T1().a0().R1 != null) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = h7Var.T1().a0();
            jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74201m = appBrandInitConfigWCA0.R1.f82726v;
            jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74199h = appBrandInitConfigWCA0.R1.f82724t;
            jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74200i = appBrandInitConfigWCA0.R1.f82725u;
            jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74202n = appBrandInitConfigWCA0.R1.f82723s;
            jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74203o = appBrandInitConfigWCA0.R1.f82713f;
            jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74204p = appBrandInitConfigWCA0.R1.f82714g;
            jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest.f74205q = appBrandInitConfigWCA0.f28810x;
        }
        Context f139119d = h7Var.getF139119d();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCProcessQRCodeResultRequest, null, null);
        JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2 = wcVar.f78792a;
        wcVar.c(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2.f74221f, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2.f74219d, true, true);
    }

    public final void b(com.tencent.mm.plugin.appbrand.utils.c0 c0Var) {
        String str = this.f78796e;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = this.f78794c;
        if (zK0) {
            com.tencent.mm.plugin.appbrand.utils.d0.c(h7Var, this.f78795d, null, c0Var);
            return;
        }
        com.tencent.mm.vfs.r6 r6VarAllocTempFile = h7Var.getFileSystem().allocTempFile("showSheet_base64_" + System.currentTimeMillis());
        if (r6VarAllocTempFile == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "loadImage failed for allocTempFile", null);
            return;
        }
        String strO = r6VarAllocTempFile.o();
        byte[] bArrDecode = Base64.decode(str, 0);
        com.tencent.mm.vfs.w6.T(strO, bArrDecode, 0, bArrDecode.length);
        c0Var.a(strO);
    }

    public final void c(int i16, String str, boolean z16, boolean z17) {
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = this.f78794c;
        if (h7Var == null || h7Var.T1() == null || (appBrandInitConfigWCA0 = h7Var.T1().a0()) == null) {
            return;
        }
        String str2 = appBrandInitConfigWCA0.f28806v;
        String appId = h7Var.getAppId();
        AppBrandStatObject appBrandStatObject = appBrandInitConfigWCA0.R1;
        int i17 = appBrandStatObject != null ? appBrandStatObject.f82713f : 0;
        w80.v1 v1Var = (w80.v1) bv4.n0.c(w80.v1.class);
        String strF1 = h7Var.f1();
        String strE1 = h7Var.e1();
        ((v80.a) v1Var).getClass();
        com.tencent.mm.plugin.scanner.a.f149319a.b(str2, i17, appId, false, strF1, i16, str, z16, z17, strE1);
    }

    public void d() {
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = this.f78794c;
        h7Var.k(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.wc$$b
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                wc wcVar = this.f78802d;
                boolean z16 = wcVar.f78794c.T1().R;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "showBottomSheet appId:%s, destroyed:%b, imageUrl:%s", wcVar.f78794c.getAppId(), Boolean.valueOf(z16), wcVar.f78795d);
                if (z16) {
                    wcVar.f78793b = null;
                    return;
                }
                Context f139119d = wcVar.f78794c.getF139119d();
                if (wcVar.f78793b == null) {
                    com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(f139119d, 1, false);
                    wcVar.f78793b = i1Var;
                    i1Var.d().getDecorView().addOnAttachStateChangeListener(new ed(wcVar));
                    if (f139119d instanceof c65.b) {
                        ((c65.b) f139119d).keep(wcVar.f78799h);
                    }
                }
                com.tencent.mm.ui.widget.dialog.i1 i1Var2 = wcVar.f78793b;
                i1Var2.f198461i = new fd(wcVar);
                i1Var2.f198469q = new gd(wcVar);
                i1Var2.p(new hd(wcVar));
                if ((f139119d instanceof Activity) && ((Activity) f139119d).isFinishing()) {
                    return;
                }
                wcVar.f78793b.u();
            }
        }, ue.p.a(h7Var.getF139119d()) ? 100 : 0);
    }
}
