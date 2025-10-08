package fv4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.svg.WeChatSVG;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.util.EncodingUtils;
import vn.w0;

/* loaded from: classes11.dex */
public class a {

    /* renamed from: c */
    public static String f233845c = "";

    /* renamed from: g */
    public static volatile Float f233849g;

    /* renamed from: h */
    public static volatile Float f233850h;

    /* renamed from: a */
    public TypedValue f233852a = new TypedValue();

    /* renamed from: b */
    public final byte[] f233853b = new byte[0];

    /* renamed from: d */
    public static final Map f233846d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final Map f233847e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final Map f233848f = new ConcurrentHashMap();

    /* renamed from: i */
    public static Boolean f233851i = null;

    public static Bitmap a(Resources resources, int i16, float f16) {
        Drawable drawableE = e(a3.f181964e, i16, f16);
        if (drawableE == null) {
            return null;
        }
        b bVar = (b) drawableE;
        int i17 = bVar.f233860g;
        int i18 = bVar.f233861h;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        arrayList.add(Integer.valueOf(i17));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/svg/graphics/SVGCompat", "decodeSVGBitmap", "(Landroid/content/res/Resources;IF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/svg/graphics/SVGCompat", "decodeSVGBitmap", "(Landroid/content/res/Resources;IF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        drawableE.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public static View b(Drawable drawable) {
        Object callback = drawable.getCallback();
        if (callback == null) {
            return null;
        }
        if (callback instanceof View) {
            return (View) callback;
        }
        if (callback instanceof Drawable) {
            return b((Drawable) callback);
        }
        return null;
    }

    public static Picture c(float f16, ev4.c cVar, float f17) {
        Picture picture = new Picture();
        if (cVar == null) {
            gv4.d.a("MicroMsg.SVGCompat", "fromCodeToPicture code is null!", new Object[0]);
            return picture;
        }
        Canvas canvasBeginRecording = picture.beginRecording((int) (ev4.c.getWidth(cVar) * f17), (int) (ev4.c.getHeight(cVar) * f17));
        canvasBeginRecording.save();
        canvasBeginRecording.scale(f17, f17);
        ev4.c.render(cVar, canvasBeginRecording, Looper.myLooper());
        canvasBeginRecording.restore();
        picture.endRecording();
        return picture;
    }

    public static ev4.c d(Resources resources, int i16, String str) throws Resources.NotFoundException {
        String str2;
        String str3;
        String str4;
        String str5;
        try {
            Map map = f233846d;
            if (((ConcurrentHashMap) map).containsKey(Integer.valueOf(i16))) {
                return (ev4.c) ((ConcurrentHashMap) map).get(Integer.valueOf(i16));
            }
            String resourceName = resources.getResourceName(i16);
            if (resourceName == null) {
                gv4.d.a("MicroMsg.SVGCompat", "Get SVGCodeDrawable failed. Reason : resource not found", new Object[0]);
                return null;
            }
            int iIndexOf = resourceName.indexOf("/");
            if (iIndexOf > 0) {
                str5 = str + "." + resourceName.substring(iIndexOf + 1);
            } else {
                str5 = str + "." + resourceName;
            }
            try {
                ev4.c cVar = (ev4.c) Class.forName(str5).newInstance();
                ((ConcurrentHashMap) map).put(Integer.valueOf(i16), cVar);
                return cVar;
            } catch (ClassNotFoundException e16) {
                str4 = str5;
                e = e16;
                m2.n("MicroMsg.SVGCompat", e, "", new Object[0]);
                gv4.d.a("MicroMsg.SVGCompat", "Get SVGCodeDrawable failed. Reason : ClassNotFoundException %s", str4);
                return null;
            } catch (IllegalAccessException e17) {
                str3 = str5;
                e = e17;
                gv4.d.a("MicroMsg.SVGCompat", "Get SVGCodeDrawable failed. Reason : IllegalAccessException %s", str3);
                m2.n("MicroMsg.SVGCompat", e, "", new Object[0]);
                return null;
            } catch (InstantiationException e18) {
                str2 = str5;
                e = e18;
                gv4.d.a("MicroMsg.SVGCompat", "Get SVGCodeDrawable failed. Reason : InstantiationException %s", str2);
                m2.n("MicroMsg.SVGCompat", e, "", new Object[0]);
                return null;
            }
        } catch (ClassNotFoundException e19) {
            e = e19;
            str4 = "";
        } catch (IllegalAccessException e26) {
            e = e26;
            str3 = "";
        } catch (InstantiationException e27) {
            e = e27;
            str2 = "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v7, types: [float] */
    public static Drawable e(Resources resources, int i16, float f16) throws Resources.NotFoundException, IOException {
        float fFloatValue;
        InputStream inputStream;
        String str = "";
        int i17 = 0;
        if (i16 == 0) {
            gv4.d.a("MicroMsg.SVGCompat", "getSVGDrawable a invalid resource!!! %s", Integer.valueOf(i16));
            gv4.d.a("MicroMsg.SVGCompat", "Why no log??", new Object[0]);
            Object[] objArr = new Object[1];
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            String string = str;
            if (stackTrace != null) {
                string = str;
                if (stackTrace.length >= 4) {
                    StringBuilder sb6 = new StringBuilder();
                    while (i < stackTrace.length) {
                        if (stackTrace[i].getClassName().contains("com.tencent.mm") && !stackTrace[i].getClassName().contains("sdk.platformtools.Log")) {
                            sb6.append("[");
                            sb6.append(stackTrace[i].getClassName().substring(15));
                            sb6.append(":");
                            sb6.append(stackTrace[i].getMethodName());
                            sb6.append("(" + stackTrace[i].getLineNumber() + ")]");
                        }
                        i++;
                    }
                    string = sb6.toString();
                }
            }
            objArr[0] = string;
            gv4.d.a("MicroMsg.SVGCompat", "The stack : %s", objArr);
            return new d(new Picture(), i16);
        }
        if (!gv4.b.b()) {
            String str2 = f233845c + ".svg.code.drawable";
            float f17 = resources.getDisplayMetrics().density;
            float f18 = f16 > 0.0f ? f16 : 1.0f;
            if (f(resources, i16)) {
                if (f233850h == null) {
                    f233850h = Float.valueOf(f17 / 1.0f);
                }
                fFloatValue = f233850h.floatValue();
            } else {
                if (f233849g == null) {
                    f233849g = Float.valueOf(f17 / 3.0f);
                }
                fFloatValue = f233849g.floatValue();
            }
            float f19 = fFloatValue * f18;
            if (f16 <= 0.0f) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) f233847e;
                Picture pictureC = (Picture) concurrentHashMap.get(Integer.valueOf(i16));
                if (pictureC == null) {
                    pictureC = c(f17, d(resources, i16, str2), f19);
                    concurrentHashMap.put(Integer.valueOf(i16), pictureC);
                }
                return new d(pictureC, i16);
            }
            String str3 = i16 + "_scale_" + f16;
            ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) f233848f;
            Picture pictureC2 = (Picture) concurrentHashMap2.get(str3);
            if (pictureC2 == null) {
                pictureC2 = c(f17, d(resources, i16, str2), f19);
                concurrentHashMap2.put(str3, pictureC2);
            }
            return new d(pictureC2, i16);
        }
        InputStream inputStreamOpenRawResource = resources.openRawResource(i16);
        try {
            try {
                byte[] bArr = new byte[inputStreamOpenRawResource.available()];
                inputStreamOpenRawResource.read(bArr);
                try {
                    inputStreamOpenRawResource.close();
                    inputStream = inputStreamOpenRawResource;
                } catch (IOException e16) {
                    m2.n("MicroMsg.SVGCompat", e16, "", new Object[0]);
                    inputStream = e16;
                }
                long j16 = WeChatSVG.parse(EncodingUtils.getString(bArr, rv.f32703b).toString());
                ?? r16 = (j16 > 0L ? 1 : (j16 == 0L ? 0 : -1));
                if (r16 == 0) {
                    gv4.d.a("MicroMsg.SVGCompat", "Parse SVG failed.", new Object[0]);
                    str = r16;
                    inputStreamOpenRawResource = inputStream;
                } else {
                    float[] viewPort = WeChatSVG.getViewPort(j16);
                    ?? r56 = resources.getDisplayMetrics().density;
                    float f26 = f(resources, i16) ? 1 : 3;
                    i17 = (f16 > 0.0f ? 1 : (f16 == 0.0f ? 0 : -1));
                    float f27 = (viewPort[0] / f26) * r56 * (i17 > 0 ? f16 : 1.0f);
                    float f28 = (viewPort[1] / f26) * r56;
                    if (i17 <= 0) {
                        f16 = 1.0f;
                    }
                    float f29 = f28 * f16;
                    Picture picture = new Picture();
                    int i18 = (int) f27;
                    int i19 = (int) f29;
                    ?? BeginRecording = picture.beginRecording(i18, i19);
                    int iRenderViewPort = WeChatSVG.renderViewPort(j16, BeginRecording, i18, i19);
                    picture.endRecording();
                    WeChatSVG.release(j16);
                    d dVar = new d(picture, i16);
                    if (iRenderViewPort >= 0) {
                        return dVar;
                    }
                    gv4.d.a("MicroMsg.SVGCompat", "Render SVG failed. Reason : %s", Integer.valueOf(iRenderViewPort));
                    str = BeginRecording;
                    inputStreamOpenRawResource = r56;
                }
            } catch (IOException e17) {
                m2.n("MicroMsg.SVGCompat", e17, "", new Object[0]);
                gv4.d.a("MicroMsg.SVGCompat", "Get SVGPictureDrawable failed. Reason : IOException", new Object[0]);
                str = str;
                inputStreamOpenRawResource = inputStreamOpenRawResource;
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                        str = str;
                        inputStreamOpenRawResource = inputStreamOpenRawResource;
                    } catch (IOException e18) {
                        m2.n("MicroMsg.SVGCompat", e18, "", new Object[0]);
                        str = str;
                        inputStreamOpenRawResource = inputStreamOpenRawResource;
                    }
                }
            }
            return null;
        } catch (Throwable th6) {
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException e19) {
                    m2.n("MicroMsg.SVGCompat", e19, str, new Object[i17]);
                }
            }
            throw th6;
        }
    }

    public static boolean f(Resources resources, int i16) throws Resources.NotFoundException {
        String resourceName = resources.getResourceName(i16);
        if (x8.K0(resourceName)) {
            return false;
        }
        return resourceName.endsWith("_light") || resourceName.endsWith("_regular") || resourceName.endsWith("_medium") || resourceName.endsWith("_bold") || resourceName.endsWith("_heavy") || resourceName.endsWith("_filled") || resourceName.endsWith("_light_colorful") || resourceName.endsWith("_regular_colorful") || resourceName.endsWith("_medium_colorful") || resourceName.endsWith("_bold_colorful") || resourceName.endsWith("_heavy_colorful") || resourceName.endsWith("_filled_colorful");
    }

    public static boolean h(View view, Paint paint) {
        if (view == null) {
            return false;
        }
        try {
            if (eo.h.c(30) && w0.q() && i()) {
                view.setLayerType(2, paint);
            } else if (view.getLayerType() != 1) {
                view.setLayerType(1, paint);
            }
        } catch (NullPointerException e16) {
            m2.n("MicroMsg.SVGCompat", e16, "", new Object[0]);
        }
        if (view.willNotCacheDrawing()) {
            view.setWillNotCacheDrawing(false);
            if (view.getWindowToken() != null) {
                view.buildLayer();
            }
        }
        return true;
    }

    public static boolean i() {
        if (f233851i == null) {
            try {
                if (x8.O(qy1.d.g().j("clicfg_svg_hardware", "1", false, true), 1) > 0) {
                    m2.j("MicroMsg.SVGCompat", "svg openHardWare!!", null);
                    f233851i = Boolean.TRUE;
                } else {
                    f233851i = Boolean.FALSE;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.SVGCompat", e16, "svg openHardWare", new Object[0]);
                f233851i = Boolean.FALSE;
            }
        }
        return f233851i.booleanValue();
    }

    public boolean g(Resources resources, int i16) {
        String string;
        try {
            if (resources.getResourceTypeName(i16).equals(ShareConstants.DEXMODE_RAW)) {
                synchronized (this.f233853b) {
                    TypedValue typedValue = this.f233852a;
                    if (typedValue == null) {
                        typedValue = new TypedValue();
                        this.f233852a = typedValue;
                    }
                    resources.getValue(i16, typedValue, true);
                    string = typedValue.string.toString();
                }
                if (string.endsWith(".svg")) {
                    return true;
                }
            }
            return false;
        } catch (Resources.NotFoundException e16) {
            gv4.d.c("MicroMsg.SVGCompat", e16, "resource not found", new Object[0]);
            return false;
        }
    }
}
