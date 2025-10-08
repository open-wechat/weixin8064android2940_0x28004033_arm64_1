package s63;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.hardware.Camera;
import android.os.Build;
import android.util.Size;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.mmsight.segment.MP4MuxerJNI;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.d9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import v63.u;
import vn.g1;
import vn.v1;

/* loaded from: classes13.dex */
public abstract class d {

    /* renamed from: a */
    public static boolean f352260a;

    /* renamed from: b */
    public static int f352261b;

    /* renamed from: c */
    public static int f352262c;

    /* renamed from: d */
    public static final ConcurrentHashMap f352263d = new ConcurrentHashMap();

    public static int a(int i16) {
        if (i16 % 16 == 0) {
            return i16;
        }
        while (i16 % 16 != 0) {
            i16++;
        }
        return i16;
    }

    public static int b(int i16, int i17) {
        int i18 = i16 % 32;
        if (i18 == 0) {
            return i16;
        }
        int iMin = i16 - Math.min(32, i18);
        return iMin < i17 ? iMin : i16 - i18;
    }

    public static boolean c(Context context, Point point, boolean z16) {
        float f16;
        int i16;
        Point pointF = f(context);
        float f17 = pointF.y / pointF.x;
        if (z16) {
            f16 = point.x;
            i16 = point.y;
        } else {
            f16 = point.y;
            i16 = point.x;
        }
        float f18 = f16 / i16;
        float fAbs = Math.abs(f17 - f18);
        m2.j("MicroMsg.MMSightUtil", "checkIfNeedUsePreviewLarge: previewSize: %s, displaySize: %s, displayRatio: %s, previewRatio: %s, diff: %s", point, pointF, Float.valueOf(f17), Float.valueOf(f18), Float.valueOf(fAbs));
        return fAbs > 0.01f;
    }

    public static Point d(Point point, Point point2, boolean z16, boolean z17) {
        int i16 = point2.x;
        int i17 = point2.y;
        int iS = (int) (i17 * ((z16 ? point.y : point.x) / (z16 ? point.x : point.y)));
        if (iS % 2 != 0) {
            iS++;
        }
        if (z17) {
            iS = s(iS, i17);
        }
        m2.j("MicroMsg.MMSightUtil", "getCropPreviewSizeWithHeight, previewSize: %s, displaySize: %s, width: %s, newWidth: %s, makeMediaCodecHappy %s, , isRoate: %s", point2, point, Integer.valueOf(i16), Integer.valueOf(iS), Boolean.valueOf(z17), Boolean.valueOf(z16));
        if (iS <= point2.x) {
            return new Point(iS, i17);
        }
        m2.j("MicroMsg.MMSightUtil", "can not adapt to screen", null);
        return null;
    }

    public static Point e(Point point, Point point2, boolean z16, boolean z17) {
        int i16 = point2.x;
        int i17 = point2.y;
        int i18 = z16 ? point.y : point.x;
        float f16 = z16 ? point.x : point.y;
        float f17 = i18;
        int iS = (int) (i16 * (f16 / f17));
        if (iS % 2 != 0) {
            iS--;
        }
        int i19 = (int) (i17 * (f17 / f16));
        if (z17) {
            iS = s(iS, i17);
        }
        m2.j("MicroMsg.MMSightUtil", "getCropPreviewSizeWithHeight, previewSize: %s, displaySize: %s, width: %s, newHeight: %s makeMediaCodecHappy %s, newWidth: %s, isRoate: %s", point2, point, Integer.valueOf(i16), Integer.valueOf(iS), Boolean.valueOf(z17), Integer.valueOf(i19), Boolean.valueOf(z16));
        if (iS <= point2.y && i16 <= point2.x) {
            return new Point(i16, iS);
        }
        m2.j("MicroMsg.MMSightUtil", "can not adapt to screen", null);
        return null;
    }

    public static Point f(Context context) {
        Point pointH = oj.h(context);
        if (!f352260a && oj.k(context)) {
            pointH.y -= oj.j(context);
        }
        return pointH;
    }

    public static String g(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(mt4.c.d());
        Object[] objArr = new Object[3];
        String str2 = d9.f182035a;
        objArr[0] = ga5.a.f236988a.a() ? "wx_camera_" : "w_camera_";
        objArr[1] = Long.valueOf(System.currentTimeMillis());
        objArr[2] = str;
        sb6.append(String.format("%s%d.%s", objArr));
        return sb6.toString();
    }

    public static String h(String str) {
        if (Build.VERSION.SDK_INT > 29) {
            return g(str);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.r());
        Object[] objArr = new Object[3];
        String str2 = d9.f182035a;
        objArr[0] = ga5.a.f236988a.a() ? "wx_camera_" : "w_camera_";
        objArr[1] = Long.valueOf(System.currentTimeMillis());
        objArr[2] = str;
        sb6.append(String.format("%s%d.%s", objArr));
        return sb6.toString();
    }

    public static String i(String str) {
        try {
            return com.tencent.mm.plugin.sight.base.e.d(str);
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightUtil", "getMediaInfo error: %s", e16.getMessage());
            return null;
        }
    }

    public static Point j() {
        return oj.h(a3.f181960a);
    }

    public static String k(String str) {
        int i16 = f352261b;
        f352261b = i16 + 1;
        r6 r6Var = new r6(String.format("%s/tempvideo%s.mp4", str, Integer.valueOf(i16)));
        if (r6Var.m()) {
            r6Var.l();
        }
        r6 r6Var2 = new r6(r6Var.o() + ".remux");
        if (r6Var2.m()) {
            r6Var2.l();
        }
        r6 r6Var3 = new r6(r6Var.n() + ".thumb");
        if (r6Var3.m()) {
            r6Var3.l();
        }
        r6 r6Var4 = new r6(r6Var.n() + ".soundmp4");
        if (r6Var4.m()) {
            r6Var4.l();
        }
        u.f379432a.postToWorker(new b(f352261b - 3, str));
        return r6Var.o();
    }

    public static String l(String str) {
        r6 r6Var = new r6(String.format("%s/%s.mp4", str, Long.valueOf(System.currentTimeMillis())));
        if (r6Var.m()) {
            r6Var.l();
        }
        return r6Var.o();
    }

    public static String m(String str) {
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.concat(".thumb");
    }

    public static long n(String str) {
        ConcurrentHashMap concurrentHashMap = f352263d;
        if (!concurrentHashMap.containsKey(str)) {
            return 0L;
        }
        return System.currentTimeMillis() - ((Long) concurrentHashMap.get(str)).longValue();
    }

    public static int o(Context context) {
        ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(new ActivityManager.MemoryInfo());
        return (int) (r0.totalMem / 1024.0d);
    }

    public static Bitmap p(String str) {
        return q(str, 0L);
    }

    public static Bitmap q(String str, long j16) throws JSONException, IOException {
        int iO;
        int iO2;
        if (x8.K0(str) || !w6.k(str)) {
            m2.e("MicroMsg.MMSightUtil", "getVideoThumb, %s not exist!!", str);
            return null;
        }
        m2.j("MicroMsg.MMSightUtil", "getVideoThumb, %s", str);
        g1 g1Var = v1.f384941i;
        boolean z16 = g1Var == null || g1Var.C != 1;
        try {
            int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(str);
            if (z16) {
                fo.d dVar = new fo.d();
                dVar.setDataSource(w6.i(str, false));
                iO = x8.O(dVar.extractMetadata(18), -1);
                iO2 = x8.O(dVar.extractMetadata(19), -1);
                m2.j("MicroMsg.MMSightUtil", "getVideoThumb, width: %s, height: %s, rotate: %s", Integer.valueOf(iO), Integer.valueOf(iO2), Integer.valueOf(mp4RotateVFS));
                je0.a aVar = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(2);
                aVar.c(Long.valueOf(j16));
                ie0.a.d(dVar, aVar.b(), "com/tencent/mm/plugin/mmsight/MMSightUtil", "getVideoThumb", "(Ljava/lang/String;J)Landroid/graphics/Bitmap;", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                je0.c.f279565a.set(aVar);
                Bitmap frameAtTime = dVar.getFrameAtTime(((Long) aVar.a(0)).longValue(), ((Integer) je0.c.a().a(1)).intValue());
                ie0.a.e(dVar, frameAtTime, "com/tencent/mm/plugin/mmsight/MMSightUtil", "getVideoThumb", "(Ljava/lang/String;J)Landroid/graphics/Bitmap;", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                m2.j("MicroMsg.MMSightUtil", "retriever.getFrameAtTime finish", null);
                dVar.release();
                if (frameAtTime != null) {
                    m2.j("MicroMsg.MMSightUtil", "use MediaMetadataRetriever, success! ", null);
                    return frameAtTime;
                }
            } else {
                iO = 0;
                iO2 = 0;
            }
            m2.j("MicroMsg.MMSightUtil", "use MediaMetadataRetriever failed, try ffmpeg", null);
            if (iO <= 0 || iO2 <= 0) {
                String simpleMp4InfoVFS = SightVideoJNI.getSimpleMp4InfoVFS(str);
                m2.j("MicroMsg.MMSightUtil", "getSimpleMp4Info: %s", simpleMp4InfoVFS);
                JSONObject jSONObject = new JSONObject(simpleMp4InfoVFS);
                iO = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH);
                iO2 = jSONObject.getInt(V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT);
            }
            int i16 = iO;
            int i17 = iO2;
            byte[] videoThumbVFS = MP4MuxerJNI.getVideoThumbVFS(str, i16, i17);
            if (videoThumbVFS == null) {
                m2.e("MicroMsg.MMSightUtil", "getVideoThumb, error, can not get rgb byte!!", null);
                return null;
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(videoThumbVFS);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/MMSightUtil", "getVideoThumb", "(Ljava/lang/String;J)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/mmsight/MMSightUtil", "getVideoThumb", "(Ljava/lang/String;J)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
            return mp4RotateVFS > 0 ? x.s0(bitmapCreateBitmap, mp4RotateVFS) : bitmapCreateBitmap;
        } catch (Exception e16) {
            m2.e("MicroMsg.MMSightUtil", "get video thumb error!", null);
            m2.n("MicroMsg.MMSightUtil", e16, "get video thumb error! %s", e16.getMessage());
            return null;
        }
    }

    public static int r(int i16) {
        return s(i16, Integer.MAX_VALUE);
    }

    public static int s(int i16, int i17) {
        int i18 = i16 % 16;
        if (i18 == 0) {
            return i16;
        }
        int i19 = (16 - i18) + i16;
        return i19 < i17 ? i19 : i16 - i18;
    }

    public static String t(Size[] sizeArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Size size : sizeArr) {
            stringBuffer.append("size: " + size.getHeight() + "," + size.getWidth() + " " + ((size.getHeight() * 1.0d) / size.getWidth()) + "||");
        }
        return stringBuffer.toString();
    }

    public static String u(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Camera.Size size = (Camera.Size) it.next();
            stringBuffer.append("size: " + size.height + "," + size.width + " " + ((size.height * 1.0d) / size.width) + "||");
        }
        return stringBuffer.toString();
    }

    public static String v(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Camera.Size size = (Camera.Size) it.next();
            stringBuffer.append("size: " + size.height + "," + size.width + ";");
        }
        return stringBuffer.toString();
    }

    public static byte[] w(byte[] bArr, int i16, int i17, int i18) {
        if (i18 == 0) {
            return bArr;
        }
        byte[] bArrM = w63.x.f389385d.m(Integer.valueOf(bArr.length));
        int i19 = i16 * i17;
        boolean z16 = i18 % 180 != 0;
        boolean z17 = i18 % 270 != 0;
        boolean z18 = i18 >= 180;
        for (int i26 = 0; i26 < i17; i26++) {
            for (int i27 = 0; i27 < i16; i27++) {
                int i28 = (i26 * i16) + i27;
                int i29 = ((i26 >> 1) * i16) + i19 + (i27 & (-2));
                int i36 = i29 + 1;
                int i37 = z16 ? i17 : i16;
                int i38 = z16 ? i16 : i17;
                int i39 = z16 ? i26 : i27;
                int i46 = z16 ? i27 : i26;
                if (z17) {
                    i39 = (i37 - i39) - 1;
                }
                if (z18) {
                    i46 = (i38 - i46) - 1;
                }
                int i47 = (i46 * i37) + i39;
                int i48 = i19 + ((i46 >> 1) * i37) + (i39 & (-2));
                bArrM[i47] = (byte) (bArr[i28] & 255);
                bArrM[i48] = (byte) (bArr[i29] & 255);
                bArrM[i48 + 1] = (byte) (bArr[i36] & 255);
            }
        }
        w63.x.f389385d.o(bArr);
        return bArrM;
    }

    public static void x(String str) {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.MMSightUtil", "setTime key %s %s", str, c4.b(true));
        f352263d.put(str, Long.valueOf(System.currentTimeMillis()));
    }
}
