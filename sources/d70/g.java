package d70;

import android.graphics.Bitmap;
import android.util.Log;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.l;
import ph5.b0;
import ph5.c0;
import ph5.c1;
import rd5.t0;
import wk5.n0;

/* loaded from: classes11.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static long f208493e;

    /* renamed from: a, reason: collision with root package name */
    public static final g f208489a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f208490b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f208491c = h.a(f.f208488d);

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicLong f208492d = new AtomicLong(0);

    /* renamed from: f, reason: collision with root package name */
    public static final d f208494f = new d();

    public static final void a(g gVar, Bitmap bitmap, int i16, String str, Throwable th6) {
        String strSubstring;
        Object objPutIfAbsent;
        gVar.getClass();
        Objects.toString(bitmap);
        bitmap.getWidth();
        bitmap.getHeight();
        String stackTraceString = Log.getStackTraceString(th6);
        o.d(stackTraceString);
        if (n0.K(stackTraceString)) {
            strSubstring = "skipped";
        } else {
            strSubstring = stackTraceString.substring(0, Math.min(2048, stackTraceString.length()));
            o.f(strSubstring, "substring(...)");
        }
        ConcurrentHashMap concurrentHashMap = f208490b;
        Object aVar = concurrentHashMap.get(strSubstring);
        if (aVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(strSubstring, (aVar = new a()))) != null) {
            aVar = objPutIfAbsent;
        }
        a aVar2 = (a) aVar;
        synchronized (aVar2) {
            aVar2.put(bitmap, Integer.valueOf(i16));
        }
        AtomicLong atomicLong = f208492d;
        if (atomicLong.getAndIncrement() >= 50) {
            synchronized (atomicLong) {
                if (atomicLong.get() >= 50) {
                    atomicLong.set(0L);
                    ((t0) t0.f344539d).h(c.f208485d, "MicroMsg.HellBitmapTracer");
                }
            }
        }
    }

    public static final void b(p action) {
        o.g(action, "action");
        f208489a.c();
        Set setEntrySet = f208490b.entrySet();
        o.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : ph5.n0.D0(setEntrySet, new b())) {
            synchronized (entry.getValue()) {
                action.invoke(entry.getKey(), entry.getValue());
            }
        }
    }

    public static final Pair d() {
        f208489a.c();
        Set setEntrySet = f208490b.entrySet();
        o.f(setEntrySet, "<get-entries>(...)");
        int size = 0;
        long jA = 0;
        for (Map.Entry entry : ph5.n0.D0(setEntrySet, new b())) {
            synchronized (entry.getValue()) {
                size += ((a) entry.getValue()).size();
                jA += ((a) entry.getValue()).a();
                if (System.currentTimeMillis() - f208493e < TimeUnit.SECONDS.toMillis(60L)) {
                    m2.j("DUMP_BITMAP", "count: " + ((a) entry.getValue()).size() + ", sum byte count: " + ((a) entry.getValue()).a() + ", " + entry.getValue() + "\n trace: " + ((String) entry.getKey()), null);
                    f208493e = System.currentTimeMillis();
                }
            }
        }
        Pair pairCreate = Pair.create(Integer.valueOf(size), Long.valueOf(jA));
        o.f(pairCreate, "create(...)");
        return pairCreate;
    }

    public static final void e() {
        Map mapJ = c1.j(new l("android/graphics/BitmapFactory", c0.i(new Pair("decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"), new Pair("decodeByteArray", "([BII)Landroid/graphics/Bitmap;"), new Pair("decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;"), new Pair("decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"), new Pair("decodeFileDescriptor", "(Ljava/io/FileDescriptor;)Landroid/graphics/Bitmap;"), new Pair("decodeFileDescriptor", "(Ljava/io/FileDescriptor;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"), new Pair("decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"), new Pair("decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;"), new Pair("decodeResourceStream", "(Landroid/content/res/Resources;Landroid/util/TypedValue;Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"), new Pair("decodeStream", "(Ljava/io/InputStream;)Landroid/graphics/Bitmap;"), new Pair("decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"))), new l("android/graphics/BitmapRegionDecoder", b0.c(new Pair("decodeRegion", "(Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"))), new l("android/graphics/Bitmap", c0.i(new Pair("createBitmap", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(Landroid/util/DisplayMetrics;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(Landroid/util/DisplayMetrics;IILandroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(Landroid/util/DisplayMetrics;IILandroid/graphics/Bitmap$Config;ZLandroid/graphics/ColorSpace;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(Landroid/util/DisplayMetrics;[IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(IILandroid/graphics/Bitmap$Config;ZLandroid/graphics/ColorSpace;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(IILandroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "([IIIIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(Landroid/graphics/Picture;)Landroid/graphics/Bitmap;"), new Pair("createBitmap", "(Landroid/graphics/Picture;IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"), new Pair("copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;"))), new l("android/content/ContentResolver", b0.c(new Pair("loadThumbnail", "(Landroid/net/Uri;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;"))), new l("android/provider/MediaStore$Images$Thumbnails", c0.i(new Pair("getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"), new Pair("getThumbnail", "(Landroid/content/ContentResolver;JJILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"))), new l("android/provider/MediaStore$Video$Thumbnails", c0.i(new Pair("getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"), new Pair("getThumbnail", "(Landroid/content/ContentResolver;JJILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;"))));
        List listI = c0.i(new Pair("getFrameAtTime", "(J)Landroid/graphics/Bitmap;"), new Pair("getFrameAtTime", "(JI)Landroid/graphics/Bitmap;"), new Pair("getFrameAtTime", "(JILandroid/media/MediaMetadataRetriever$BitmapParams;)Landroid/graphics/Bitmap;"), new Pair("getScaledFrameAtTime", "(JIII)Landroid/graphics/Bitmap;"), new Pair("getScaledFrameAtTime", "(JIIILandroid/media/MediaMetadataRetriever$BitmapParams;)Landroid/graphics/Bitmap;"), new Pair("getFrameAtIndex", "(I)Landroid/graphics/Bitmap;"), new Pair("getFrameAtIndex", "(ILandroid/media/MediaMetadataRetriever$BitmapParams;)Landroid/graphics/Bitmap;"), new Pair("getFramesAtIndex", "(II)Ljava/util/List;"), new Pair("getFramesAtIndex", "(IILandroid/media/MediaMetadataRetriever$BitmapParams;)Ljava/util/List;"), new Pair("getPrimaryImage", "()Landroid/graphics/Bitmap;"), new Pair("getPrimaryImage", "(Landroid/media/MediaMetadataRetriever$BitmapParams;)Landroid/graphics/Bitmap;"), new Pair("getImageAtIndex", "(I)Landroid/graphics/Bitmap;"), new Pair("getImageAtIndex", "(ILandroid/media/MediaMetadataRetriever$BitmapParams;)Landroid/graphics/Bitmap;"));
        he0.a aVarH = he0.a.h();
        d dVar = f208494f;
        aVarH.j(mapJ, dVar);
        he0.a.h().i(listI, dVar);
        com.tencent.mm.graphics.e.j(e.f208487a);
    }

    public final void c() {
        Iterator it = f208490b.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            o.f(next, "next(...)");
            a it5 = (a) ((Map.Entry) next).getValue();
            o.g(it5, "it");
            if (Boolean.valueOf(it5.isEmpty()).booleanValue()) {
                it.remove();
            }
        }
    }
}
