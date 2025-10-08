package xh4;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import bv4.n0;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.feature.lite.w0;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import io.flutter.embedding.android.FlutterSurfaceView;
import io.flutter.embedding.android.FlutterTextureView;
import io.flutter.embedding.engine.renderer.RenderSurface;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/b;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class b extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        m2.j("LiteAppJsApiAddMinimizeTask", "addToStar: liteapp: handleMsg: %s", String.valueOf(jSONObject));
        Context context = c();
        if (!(context instanceof Activity)) {
            throw new IllegalStateException("LiteAppJsApiAddMinimizeTask addToStar need Activity Context");
        }
        if (!(LiteAppCenter.getUICallback(this.f134946e.f335423a) instanceof View)) {
            throw new IllegalStateException("LiteAppJsApiAddMinimizeTask addToStar uiCallback is not View");
        }
        kotlin.jvm.internal.o.d(jSONObject);
        Object uICallback = LiteAppCenter.getUICallback(this.f134946e.f335423a);
        kotlin.jvm.internal.o.e(uICallback, "null cannot be cast to non-null type android.view.View");
        View view = (View) uICallback;
        si4.c cVar = si4.d.f356659a;
        RectF rectFE = cVar.e(jSONObject);
        Rect rectC = cVar.c(rectFE, view);
        if (!jSONObject.optBoolean("coverImgSnapshot", false)) {
            cVar.a((Activity) context, jSONObject, rectC, null);
            return;
        }
        g0 g0Var = (g0) n0.c(g0.class);
        rectFE.roundOut(new Rect());
        a aVar = new a(context, jSONObject, rectC);
        com.tencent.mm.feature.lite.i iVar = (com.tencent.mm.feature.lite.i) g0Var;
        iVar.getClass();
        if (!(view instanceof WxaLiteAppBaseView)) {
            m2.s("MicroMsg.LiteAppFeatureService", "capture view is not WxaLiteAppBaseView", null);
            m2.j("LiteAppJsApiAddMinimizeTask", "dl: onScreenshotFailed, bitmap is null", null);
            kotlin.jvm.internal.o.f(context, "$context");
            cVar.a((Activity) context, jSONObject, rectC, null);
            return;
        }
        WxaLiteAppBaseView wxaLiteAppBaseView = (WxaLiteAppBaseView) view;
        final w0 w0Var = new w0(iVar, aVar);
        RenderSurface attachedRenderSurface = wxaLiteAppBaseView.f27565f.f372719d.getAttachedRenderSurface();
        float f16 = wxaLiteAppBaseView.getContext().getResources().getDisplayMetrics().density;
        Rect rect = new Rect();
        rect.left = (int) (r11.left * f16);
        rect.top = (int) (r11.top * f16);
        rect.right = (int) (r11.right * f16);
        rect.bottom = (int) (r11.bottom * f16);
        if (attachedRenderSurface instanceof FlutterTextureView) {
            TextureView textureView = (TextureView) wxaLiteAppBaseView.f27565f.f372719d.getChildAt(0);
            Bitmap bitmap = textureView.getBitmap();
            if (bitmap == null) {
                rc.c.e("WxaLiteApp.WxaLiteAppBaseView", "captureScreenshotInRect failed. render Surface is textureView", new Object[0]);
                m2.j("LiteAppJsApiAddMinimizeTask", "dl: onScreenshotFailed, bitmap is null", null);
                Context context2 = aVar.f423906a;
                kotlin.jvm.internal.o.f(context2, "$context");
                cVar.a((Activity) context2, aVar.f423907b, aVar.f423908c, null);
                return;
            }
            Rect rect2 = new Rect(0, 0, bitmap.getWidth(), textureView.getHeight());
            if (!Boolean.valueOf(rect2.intersect(rect)).booleanValue()) {
                rc.c.e("WxaLiteApp.WxaLiteAppBaseView", "The given captureRegion is out of range. render Surface is textureView", new Object[0]);
            }
            int i16 = rect2.left;
            int i17 = rect2.top;
            int iWidth = rect2.width();
            int iHeight = rect2.height();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iHeight));
            arrayList.add(Integer.valueOf(iWidth));
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(bitmap);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/liteapp/ui/WxaLiteAppBaseView", "captureScreenshotInRect", "(Landroid/graphics/Rect;Lcom/tencent/liteapp/ui/WxaLiteAppBaseView$ScreenshotCallback;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/liteapp/ui/WxaLiteAppBaseView", "captureScreenshotInRect", "(Landroid/graphics/Rect;Lcom/tencent/liteapp/ui/WxaLiteAppBaseView$ScreenshotCallback;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            w0Var.a(bitmapCreateBitmap);
            return;
        }
        if (!(attachedRenderSurface instanceof FlutterSurfaceView)) {
            rc.c.e("WxaLiteApp.WxaLiteAppBaseView", "captureScreenshotInRect failed. SurfaceView CopyPixel min API 26", new Object[0]);
            m2.j("LiteAppJsApiAddMinimizeTask", "dl: onScreenshotFailed, bitmap is null", null);
            Context context3 = aVar.f423906a;
            kotlin.jvm.internal.o.f(context3, "$context");
            cVar.a((Activity) context3, aVar.f423907b, aVar.f423908c, null);
            return;
        }
        SurfaceView surfaceView = (SurfaceView) wxaLiteAppBaseView.f27565f.f372719d.getChildAt(0);
        if (Build.VERSION.SDK_INT < 26) {
            rc.c.e("WxaLiteApp.WxaLiteAppBaseView", "captureScreenshotInRect failed. SurfaceView CopyPixel min API 26", new Object[0]);
            m2.j("LiteAppJsApiAddMinimizeTask", "dl: onScreenshotFailed, bitmap is null", null);
            Context context4 = aVar.f423906a;
            kotlin.jvm.internal.o.f(context4, "$context");
            cVar.a((Activity) context4, aVar.f423907b, aVar.f423908c, null);
            return;
        }
        Rect rect3 = new Rect(0, 0, surfaceView.getWidth(), surfaceView.getHeight());
        if (!Boolean.valueOf(rect3.intersect(rect)).booleanValue()) {
            rc.c.e("WxaLiteApp.WxaLiteAppBaseView", "The given captureRegion is out of range. render Surface is surfaceView", new Object[0]);
        }
        int iWidth2 = rect3.width();
        int iHeight2 = rect3.height();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(config);
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(iHeight2));
        arrayList2.add(Integer.valueOf(iWidth2));
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/liteapp/ui/WxaLiteAppBaseView", "captureScreenshotInRect", "(Landroid/graphics/Rect;Lcom/tencent/liteapp/ui/WxaLiteAppBaseView$ScreenshotCallback;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        final Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/liteapp/ui/WxaLiteAppBaseView", "captureScreenshotInRect", "(Landroid/graphics/Rect;Lcom/tencent/liteapp/ui/WxaLiteAppBaseView$ScreenshotCallback;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        PixelCopy.request(surfaceView, rect3, bitmapCreateBitmap2, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.tencent.liteapp.ui.WxaLiteAppBaseView$$a
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i18) {
                int i19 = WxaLiteAppBaseView.V;
                s sVar = w0Var;
                if (i18 == 0) {
                    ((com.tencent.mm.feature.lite.w0) sVar).a(bitmapCreateBitmap2);
                    return;
                }
                rc.c.e("WxaLiteApp.WxaLiteAppBaseView", "captureScreenshotInRect failed. render Surface is surfaceView", new Object[0]);
                xh4.a aVar2 = (xh4.a) ((com.tencent.mm.feature.lite.w0) sVar).f63349a;
                aVar2.getClass();
                m2.j("LiteAppJsApiAddMinimizeTask", "dl: onScreenshotFailed, bitmap is null", null);
                si4.c cVar2 = si4.d.f356659a;
                Context context5 = aVar2.f423906a;
                kotlin.jvm.internal.o.f(context5, "$context");
                cVar2.a((Activity) context5, aVar2.f423907b, aVar2.f423908c, null);
            }
        }, new Handler(Looper.getMainLooper()));
    }
}
