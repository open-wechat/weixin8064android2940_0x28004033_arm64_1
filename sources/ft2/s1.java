package ft2;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.provider.MediaStore;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.repairer.config.albumpicker.RepairerConfigAlbumThumbnailResolver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public abstract class s1 {

    /* renamed from: a, reason: collision with root package name */
    public static int f233518a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f233519b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f233520c;

    static {
        Display defaultDisplay = ((WindowManager) a3.f181960a.getSystemService("window")).getDefaultDisplay();
        int[] iArr = {defaultDisplay.getWidth(), defaultDisplay.getHeight()};
        f233519b = Math.max(iArr[0], TAVPlayer.VIDEO_PLAYER_HEIGHT);
        f233520c = Math.max(iArr[1], TAVPlayer.VIDEO_PLAYER_HEIGHT);
    }

    public static Bitmap a(String str, String str2, long j16, int i16) {
        if (i16 == 4096) {
            return c(str, str2, j16, 3);
        }
        if (i16 == 8192) {
            return c(str, str2, j16, 1);
        }
        if (i16 != 12288) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MediaManager", "get image thumb, unknown type %d", Integer.valueOf(i16));
            return null;
        }
        if (qy1.d.g().d(new RepairerConfigAlbumThumbnailResolver(), false, false) != 0) {
            Bitmap bitmapC = c(str, str2, j16, 1);
            return (bitmapC == null || bitmapC.isRecycled()) ? g(str, st2.k.a(str, e())) : bitmapC;
        }
        Bitmap bitmapG = g(str, st2.k.a(str, e()));
        return (bitmapG == null || bitmapG.isRecycled()) ? c(str, str2, j16, 1) : bitmapG;
    }

    public static Bitmap b(long j16, int i16) throws IOException {
        try {
        } catch (IOException e16) {
            e = e16;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                if (qy1.d.g().d(new RepairerConfigAlbumThumbnailResolver(), false, false) != 0) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j16);
                    Size size = new Size(e(), e());
                    ContentResolver contentResolver = a3.f181960a.getContentResolver();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(null);
                    arrayList.add(size);
                    arrayList.add(uriWithAppendedId);
                    Collections.reverse(arrayList);
                    ie0.a.d(contentResolver, arrayList.toArray(), "com/tencent/mm/plugin/gallery/model/MediaManager", "getImageThumbFromContentResolver", "(JI)Landroid/graphics/Bitmap;", "android/content/ContentResolver_EXEC_", "loadThumbnail", "(Landroid/net/Uri;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapLoadThumbnail = contentResolver.loadThumbnail((Uri) arrayList.get(0), (Size) arrayList.get(1), (CancellationSignal) arrayList.get(2));
                    ie0.a.e(contentResolver, bitmapLoadThumbnail, "com/tencent/mm/plugin/gallery/model/MediaManager", "getImageThumbFromContentResolver", "(JI)Landroid/graphics/Bitmap;", "android/content/ContentResolver_EXEC_", "loadThumbnail", "(Landroid/net/Uri;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;");
                    return bitmapLoadThumbnail;
                }
            }
            ContentResolver contentResolver2 = a3.f181960a.getContentResolver();
            je0.a aVar = new je0.a();
            aVar.c(null);
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(Integer.valueOf(i16));
            aVar.c(Long.valueOf(j16));
            aVar.c(contentResolver2);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/gallery/model/MediaManager", "getImageThumbFromContentResolver", "(JI)Landroid/graphics/Bitmap;", "android/provider/MediaStore$Images$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            ContentResolver contentResolver3 = (ContentResolver) aVar.a(0);
            je0.c.f279565a.set(aVar);
            long jLongValue = ((Long) aVar.a(1)).longValue();
            je0.a aVarA = je0.c.a();
            Bitmap thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver3, jLongValue, ((Integer) aVarA.a(2)).intValue(), (BitmapFactory.Options) aVarA.a(3));
            ie0.a.e(obj, thumbnail, "com/tencent/mm/plugin/gallery/model/MediaManager", "getImageThumbFromContentResolver", "(JI)Landroid/graphics/Bitmap;", "android/provider/MediaStore$Images$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            return thumbnail;
        } catch (IOException e17) {
            e = e17;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MediaManager", e, null, new Object[0]);
            ContentResolver contentResolver4 = a3.f181960a.getContentResolver();
            je0.a aVar2 = new je0.a();
            aVar2.c(null);
            ThreadLocal threadLocal2 = je0.c.f279565a;
            aVar2.c(Integer.valueOf(i16));
            aVar2.c(Long.valueOf(j16));
            aVar2.c(contentResolver4);
            Object obj2 = new Object();
            ie0.a.d(obj2, aVar2.b(), "com/tencent/mm/plugin/gallery/model/MediaManager", "getImageThumbFromContentResolver", "(JI)Landroid/graphics/Bitmap;", "android/provider/MediaStore$Images$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            ContentResolver contentResolver5 = (ContentResolver) aVar2.a(0);
            je0.c.f279565a.set(aVar2);
            long jLongValue2 = ((Long) aVar2.a(1)).longValue();
            je0.a aVarA2 = je0.c.a();
            Bitmap thumbnail2 = MediaStore.Images.Thumbnails.getThumbnail(contentResolver5, jLongValue2, ((Integer) aVarA2.a(2)).intValue(), (BitmapFactory.Options) aVarA2.a(3));
            ie0.a.e(obj2, thumbnail2, "com/tencent/mm/plugin/gallery/model/MediaManager", "getImageThumbFromContentResolver", "(JI)Landroid/graphics/Bitmap;", "android/provider/MediaStore$Images$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            return thumbnail2;
        }
    }

    public static Bitmap c(String str, String str2, long j16, int i16) {
        Bitmap bitmapB = null;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "filePath is null or nil", null);
            return null;
        }
        try {
            System.currentTimeMillis();
            bitmapB = b(j16, i16);
            if (bitmapB != null) {
                bitmapB.getWidth();
            }
            if (bitmapB != null) {
                bitmapB.getHeight();
            }
            System.currentTimeMillis();
        } catch (Exception | OutOfMemoryError e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "get thumb from content resolver failed: [%s]", e16.toString());
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MediaManager", e16, "", new Object[0]);
        }
        return bitmapB;
    }

    public static Bitmap d(String str) {
        int i16;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "filepath is null or nil", null);
            return null;
        }
        try {
            if (!w6.k(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "getSuitableBmp fail, file does not exist, filePath = " + str, null);
                return null;
            }
            int i17 = f233519b;
            int i18 = f233520c;
            BitmapFactory.Options options = new BitmapFactory.Options();
            boolean z16 = true;
            options.inJustDecodeBounds = true;
            Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, options);
            if (bitmapD != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaManager", "bitmap recycle %s", bitmapD.toString());
                bitmapD.recycle();
            }
            int i19 = options.outWidth;
            if (i19 > 0 && (i16 = options.outHeight) > 0) {
                boolean z17 = t2.c(i19, i16) && options.outWidth > 480;
                if (!t2.e(options.outWidth, options.outHeight) || options.outHeight <= 480) {
                    z16 = false;
                }
                if (z17 || z16) {
                    i18 = options.outHeight;
                    i17 = options.outWidth;
                }
                int iA = com.tencent.mm.sdk.platformtools.l.a(str);
                if (iA != 90 && iA != 270) {
                    int i26 = i18;
                    i18 = i17;
                    i17 = i26;
                }
                Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(str, i17, i18, false);
                if (bitmapO == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "getSuitableBmp fail, temBmp is null, filePath = " + str, null);
                    return null;
                }
                Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapO, iA);
                bitmapS0.getHeight();
                bitmapS0.getWidth();
                return bitmapS0;
            }
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "decode bitmap err: " + e16.getMessage(), null);
            return null;
        }
    }

    public static int e() {
        int i16 = f233518a;
        if (i16 > 0) {
            return i16;
        }
        int iA = lk.a(a3.f181960a, 100);
        f233518a = iA;
        return iA;
    }

    public static Bitmap f(long j16, int i16, String str, String str2, int i17) {
        Bitmap bitmap = null;
        if (p0.j() == null) {
            return null;
        }
        if (i16 == 1) {
            Bitmap bitmapA = a(str, str2, j16, i17);
            if (bitmapA != null) {
                return bitmapA;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "get thumb from content resolver failed: [%s], [%s]", str, str2);
            return bitmapA;
        }
        if (i16 != 2) {
            if (i16 != 6) {
                return null;
            }
            return a(str, str2, j16, i17);
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                if (qy1.d.g().d(new RepairerConfigAlbumThumbnailResolver(), false, false) == 1) {
                    Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, j16);
                    Size size = new Size(e(), e());
                    ContentResolver contentResolver = a3.f181960a.getContentResolver();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(null);
                    arrayList.add(size);
                    arrayList.add(uriWithAppendedId);
                    Collections.reverse(arrayList);
                    ie0.a.d(contentResolver, arrayList.toArray(), "com/tencent/mm/plugin/gallery/model/MediaManager", "getVideoThumb", "(JLjava/lang/String;)Landroid/graphics/Bitmap;", "android/content/ContentResolver_EXEC_", "loadThumbnail", "(Landroid/net/Uri;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapLoadThumbnail = contentResolver.loadThumbnail((Uri) arrayList.get(0), (Size) arrayList.get(1), (CancellationSignal) arrayList.get(2));
                    ie0.a.e(contentResolver, bitmapLoadThumbnail, "com/tencent/mm/plugin/gallery/model/MediaManager", "getVideoThumb", "(JLjava/lang/String;)Landroid/graphics/Bitmap;", "android/content/ContentResolver_EXEC_", "loadThumbnail", "(Landroid/net/Uri;Landroid/util/Size;Landroid/os/CancellationSignal;)Landroid/graphics/Bitmap;");
                    return bitmapLoadThumbnail;
                }
            }
            ContentResolver contentResolver2 = a3.f181960a.getContentResolver();
            je0.a aVar = new je0.a();
            aVar.c(null);
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar.c(1);
            aVar.c(Long.valueOf(j16));
            aVar.c(contentResolver2);
            Object obj = new Object();
            ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/gallery/model/MediaManager", "getVideoThumb", "(JLjava/lang/String;)Landroid/graphics/Bitmap;", "android/provider/MediaStore$Video$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            ContentResolver contentResolver3 = (ContentResolver) aVar.a(0);
            je0.c.f279565a.set(aVar);
            long jLongValue = ((Long) aVar.a(1)).longValue();
            je0.a aVarA = je0.c.a();
            Bitmap thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver3, jLongValue, ((Integer) aVarA.a(2)).intValue(), (BitmapFactory.Options) aVarA.a(3));
            ie0.a.e(obj, thumbnail, "com/tencent/mm/plugin/gallery/model/MediaManager", "getVideoThumb", "(JLjava/lang/String;)Landroid/graphics/Bitmap;", "android/provider/MediaStore$Video$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            bitmap = thumbnail;
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "exception: %s", c4.c(e16));
        }
        if (bitmap != null) {
            return bitmap;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "get video thumb failed : [%d] [%s]", Long.valueOf(j16), str2);
        Bitmap bitmapZ = com.tencent.mm.sdk.platformtools.x.z(str2, 1, -1);
        if (bitmapZ != null || x8.K0(str2)) {
            return bitmapZ;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaManager", "get video thumb failed : [%d], call media scanner : [%s]", Long.valueOf(j16), str2);
        mt4.c.f(str2, a3.f181960a);
        return bitmapZ;
    }

    public static Bitmap g(String str, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        System.currentTimeMillis();
        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmap, com.tencent.mm.sdk.platformtools.l.a(str));
        bitmap.getWidth();
        bitmap.getHeight();
        System.currentTimeMillis();
        if (bitmapS0 != null) {
            return bitmapS0;
        }
        return null;
    }
}
