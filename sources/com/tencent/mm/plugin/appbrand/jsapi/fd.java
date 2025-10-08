package com.tencent.mm.plugin.appbrand.jsapi;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class fd implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f76234d;

    public fd(wc wcVar) {
        this.f76234d = wcVar;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        Bitmap bitmapCreateBitmap;
        wc wcVar = this.f76234d;
        wcVar.f78793b.o(null);
        g4Var.clear();
        g4Var.a(1, R.string.f48634i24);
        g4Var.a(2, R.string.i89);
        g4Var.a(3, R.string.hjg);
        JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult = wcVar.f78792a;
        if (jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult != null && !com.tencent.mm.sdk.platformtools.x8.K0(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult.f74219d)) {
            AppBrandInitConfigWC appBrandInitConfigWCA0 = wcVar.f78794c.T1().a0();
            boolean zN = ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(wcVar.f78794c.f1());
            w80.c2 c2Var = (w80.c2) bv4.n0.c(w80.c2.class);
            JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2 = wcVar.f78792a;
            int i16 = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2.f74221f;
            String str = jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult2.f74219d;
            boolean zK = appBrandInitConfigWCA0.k();
            ((v80.z1) c2Var).getClass();
            if (!com.tencent.mm.plugin.scanner.y0.c(i16, str, zN, zK)) {
                JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult3 = wcVar.f78792a;
                wcVar.c(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult3.f74221f, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult3.f74219d, false, false);
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShowImageOperateSheet", "showBottomSheet code is not AppBrand Enable,  codeType:%d result:%s", Integer.valueOf(wcVar.f78792a.f74221f), wcVar.f78792a.f74219d);
                return;
            }
            com.tencent.mm.ui.widget.dialog.i1 i1Var = wcVar.f78793b;
            JsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult4 = wcVar.f78792a;
            wcVar.getClass();
            id idVar = new id(wcVar);
            wcVar.c(jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult4.f74221f, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult4.f74219d, true, false);
            i1Var.o(((ScanCodeSheetItemLogic) wcVar.f78798g).b(idVar, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult4.f74221f, jsApiShowImageOperateSheet$BottomSheetLogicHelper$IPCQRCodeRecognizeResult4.f74219d, 11));
            return;
        }
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = wcVar.f78794c;
        wcVar.getClass();
        com.tencent.mm.vfs.r6 r6VarAllocTempFile = h7Var.getFileSystem().allocTempFile("showSheet_" + System.currentTimeMillis());
        if (r6VarAllocTempFile == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "processRecognizeQRCodeLogic failed for allocTempFile", null);
            return;
        }
        Bitmap bitmapZ0 = h7Var.Z0();
        if (bitmapZ0 == null || bitmapZ0.isRecycled() || bitmapZ0.getWidth() <= 0 || bitmapZ0.getHeight() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "processRecognizeQRCodeLogic bitmap not valid", null);
            return;
        }
        int width = bitmapZ0.getWidth();
        int height = bitmapZ0.getHeight();
        Rect rect = wcVar.f78797f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "constructValidElementRect from left:%d top:%d width:%d height:%d", Integer.valueOf(rect.left), Integer.valueOf(rect.top), Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
        Rect rect2 = new Rect(Math.min(width, Math.max(0, rect.left)), Math.min(height, Math.max(0, rect.top)), Math.min(width, Math.max(0, rect.right)), Math.min(height, Math.max(0, rect.bottom)));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "constructValidElementRect final left:%d top:%d width:%d height:%d", Integer.valueOf(rect2.left), Integer.valueOf(rect2.top), Integer.valueOf(rect2.width()), Integer.valueOf(rect2.height()));
        if (rect2.width() <= 0 || rect2.height() <= 0) {
            bitmapCreateBitmap = null;
        } else {
            int i17 = rect2.left;
            int i18 = rect2.top;
            int iWidth = rect2.width();
            int iHeight = rect2.height();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iHeight));
            arrayList.add(Integer.valueOf(iWidth));
            arrayList.add(Integer.valueOf(i18));
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(bitmapZ0);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/JsApiShowImageOperateSheet$BottomSheetLogicHelper", "processRecognizeQRCodeLogic", "(Lcom/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/jsapi/JsApiShowImageOperateSheet$BottomSheetLogicHelper", "processRecognizeQRCodeLogic", "(Lcom/tencent/mm/plugin/appbrand/page/AppBrandPageViewWC;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        }
        iv4.a.a(new bd(wcVar, r6VarAllocTempFile, bitmapZ0, bitmapCreateBitmap));
    }
}
