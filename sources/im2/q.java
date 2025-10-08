package im2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.feature.sight.api.ISightJNIService;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.e30;
import com.tencent.mm.plugin.finder.video.LocalVideoCropInfoParcelable;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import f12.o2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import wq4.c40;
import wq4.q04;
import wq4.rm6;
import wq4.wa6;

/* loaded from: classes13.dex */
public final class q {

    /* renamed from: a */
    public static final q f271016a = new q();

    /* renamed from: b */
    public static final Object f271017b = new Object();

    /* renamed from: c */
    public static long f271018c;

    /* renamed from: d */
    public static final List f271019d;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o());
        arrayList.add(new p());
        f271019d = arrayList;
    }

    public static final void b(q qVar, FinderItem finderItem, ArrayList arrayList) {
        LinkedList linkedList;
        LinkedList linkedList2;
        qVar.getClass();
        for (q04 q04Var : finderItem.getMediaList()) {
            arrayList.add(q04Var.getString(0));
            arrayList.add(q04Var.getString(1));
            arrayList.add(q04Var.getString(16));
            arrayList.add(q04Var.getString(25));
            c40 c40Var = (c40) q04Var.getCustom(21);
            if (c40Var != null && (linkedList2 = c40Var.f396126d) != null) {
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((wa6) it.next()).f413244d);
                }
            }
        }
        Iterator<T> it5 = finderItem.getClipListExt().iterator();
        while (it5.hasNext()) {
            for (q04 q04Var2 : ((FinderItem) it5.next()).getMediaList()) {
                arrayList.add(q04Var2.getString(0));
                arrayList.add(q04Var2.getString(1));
                arrayList.add(q04Var2.getString(16));
                arrayList.add(q04Var2.getString(25));
                c40 c40Var2 = (c40) q04Var2.getCustom(21);
                if (c40Var2 != null && (linkedList = c40Var2.f396126d) != null) {
                    Iterator it6 = linkedList.iterator();
                    while (it6.hasNext()) {
                        arrayList.add(((wa6) it6.next()).f413244d);
                    }
                }
            }
        }
    }

    public static final void c(q qVar, String str, ArrayList arrayList) {
        qVar.getClass();
        if (x8.K0(str)) {
            return;
        }
        try {
            byte[] bArrC = vc5.e.c(str);
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
            parcelObtain.unmarshall(bArrC, 0, bArrC.length);
            parcelObtain.setDataPosition(0);
            Intent intent = (Intent) Intent.CREATOR.createFromParcel(parcelObtain);
            intent.setExtrasClassLoader(LocalVideoCropInfoParcelable.CREATOR.getClass().getClassLoader());
            arrayList.add(intent.getStringExtra("VIDEO_COVER_URL"));
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("postMediaList");
            if (stringArrayListExtra == null) {
                stringArrayListExtra = new ArrayList<>();
            }
            arrayList.addAll(stringArrayListExtra);
        } catch (Exception e16) {
            m2.e("LogPost.FinderPostFileManager", String.valueOf(e16), null);
        }
    }

    public final String a(String str, String str2, rm6 rm6Var) throws Throwable {
        if (d(str2) && rm6Var == null) {
            return str2;
        }
        Point pointK = k(str, 2);
        int i16 = pointK.x;
        int i17 = pointK.y;
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
        Bitmap bitmapN = bitmapF == null ? null : com.tencent.mm.sdk.platformtools.x.N(com.tencent.mm.sdk.platformtools.x.s0(bitmapF, Exif.fromFile(str).getOrientationInDegree()), i17, i16, true, true);
        m2.j("LogPost.FinderPostFileManager", "_genImageThumbFile, file %s rotate %d. originThumbWidth:%s, originThumbHeight:%s", str, Integer.valueOf(Exif.fromFile(str).getOrientationInDegree()), Integer.valueOf(pointK.x), Integer.valueOf(pointK.y));
        if (bitmapN != null) {
            m2.j("LogPost.FinderPostFileManager", "_genImageThumbFile, file %s cropThumbWidth:%s, cropThumbHeight:%s", str, Integer.valueOf(bitmapN.getWidth()), Integer.valueOf(bitmapN.getHeight()));
            if (rm6Var != null) {
                m2.j("LogPost.FinderPostFileManager", "thumbRect:[" + rm6Var.getInteger(0) + ", " + rm6Var.getInteger(1) + ", " + rm6Var.getInteger(2) + ", " + rm6Var.getInteger(3) + "], bitmap:[" + bitmapN.getWidth() + ", " + bitmapN.getHeight() + ']', null);
                int width = bitmapN.getWidth();
                float f16 = (float) width;
                int integer = (int) ((((float) (rm6Var.getInteger(1) - rm6Var.getInteger(3))) / ((float) (rm6Var.getInteger(2) - rm6Var.getInteger(0)))) * f16);
                Bitmap.Config config = bitmapN.getConfig();
                kotlin.jvm.internal.o.d(config);
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(integer));
                arrayList.add(Integer.valueOf(width));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/upload/FinderPostFileManager", "_genImageThumbFile", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/ViewRect;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/upload/FinderPostFileManager", "_genImageThumbFile", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/ViewRect;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                float integer2 = f16 / (rm6Var.getInteger(2) - rm6Var.getInteger(0));
                float integer3 = integer / (rm6Var.getInteger(1) - rm6Var.getInteger(3));
                m2.j("LogPost.FinderPostFileManager", "widthRatio:" + integer2 + ", heightRatio:" + integer3, null);
                int integer4 = (int) (((float) rm6Var.getInteger(0)) * integer2);
                int integer5 = (int) (((float) rm6Var.getInteger(3)) * integer3);
                Rect rect = new Rect(integer4, integer5, width + integer4, integer + integer5);
                m2.j("LogPost.FinderPostFileManager", "genImageThumbFile crop by rect, newThumbRect:" + rect, null);
                canvas.drawBitmap(bitmapN, new Rect(rect.left, rect.top, rect.right, rect.bottom), new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), new Paint());
                com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateBitmap, 70, Bitmap.CompressFormat.JPEG, str2, false);
            } else {
                com.tencent.mm.sdk.platformtools.x.z0(bitmapN, 70, Bitmap.CompressFormat.JPEG, str2, false);
            }
        }
        return str2;
    }

    public final boolean d(String thumbFile) throws Throwable {
        kotlin.jvm.internal.o.g(thumbFile, "thumbFile");
        if (!w6.k(thumbFile)) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.sdk.platformtools.x.F(thumbFile, options);
        return options.outWidth > 0 && options.outHeight > 0;
    }

    public final String e(String originFilePath, rm6 rm6Var) {
        kotlin.jvm.internal.o.g(originFilePath, "originFilePath");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j9.f96812m);
        sb6.append("image_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(originFilePath.getBytes()));
        sb6.append('_');
        sb6.append(w6.m(originFilePath));
        sb6.append("_thumb");
        String string = sb6.toString();
        m2.j("LogPost.FinderPostFileManager", "genImageThumbFileTmp " + originFilePath + ", " + string + ", " + rm6Var, null);
        a(originFilePath, string, rm6Var);
        return string;
    }

    public final String f(String videoPath, int i16, int i17, Rect rect, String dstPath) throws Throwable {
        Bitmap bitmapZ;
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(dstPath, "dstPath");
        String strL = x8.K0(dstPath) ? l(videoPath, String.valueOf(System.currentTimeMillis())) : dstPath;
        String strI = w6.i(videoPath, false);
        m2.j("LogPost.FinderPostFileManager", "genVideoThumbFile savepath:" + strL + ", input:" + strI, null);
        ((o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
        Bitmap bitmapP = s63.d.p(videoPath);
        if (bitmapP != null) {
            Bitmap.Config config = bitmapP.getConfig();
            kotlin.jvm.internal.o.d(config);
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/upload/FinderPostFileManager", "genVideoThumbFile", "(Ljava/lang/String;IILandroid/graphics/Rect;Ljava/lang/String;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/upload/FinderPostFileManager", "genVideoThumbFile", "(Ljava/lang/String;IILandroid/graphics/Rect;Ljava/lang/String;)Ljava/lang/String;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (rect != null) {
                m2.j("LogPost.FinderPostFileManager", "genVideoThumbFile crop by rect", null);
                canvas.drawBitmap(bitmapP, new Rect(rect.left, rect.bottom, rect.right, rect.top), new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), new Paint());
            } else {
                m2.j("LogPost.FinderPostFileManager", "genVideoThumbFile no rect", null);
                canvas.drawBitmap(bitmapP, (Rect) null, new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), new Paint());
            }
            m2.j("LogPost.FinderPostFileManager", "genVideoThumbFile cropThumb.width:" + bitmapCreateBitmap.getWidth() + " cropThumb.height:" + bitmapCreateBitmap.getHeight(), null);
            com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateBitmap, 80, Bitmap.CompressFormat.JPEG, strL, false);
        } else {
            if (d(strL)) {
                m2.j("LogPost.FinderPostFileManager", "genVideoThumbFile file exist", null);
                return strL;
            }
            ((o2) ((jb0.v) bv4.n0.c(jb0.v.class))).getClass();
            if (com.tencent.mm.plugin.sight.base.e.c(strI, true) != null) {
                Point pointK = f271016a.k(strI, 4);
                int mp4RotateVFS = ((ISightJNIService) bv4.n0.c(ISightJNIService.class)).getMp4RotateVFS(strI);
                int i18 = pointK.x;
                int i19 = pointK.y;
                if (x8.K0(strI)) {
                    bitmapZ = null;
                } else {
                    bitmapZ = com.tencent.mm.sdk.platformtools.x.z(strI, 1, -1);
                    if (bitmapZ == null) {
                        m2.e("LogPost.FinderPostFileManager", "create remux thumb bmp error, target path %s", strI);
                    } else {
                        bitmapZ = com.tencent.mm.sdk.platformtools.x.N(bitmapZ, i19, i18, true, true);
                    }
                }
                StringBuilder sb6 = new StringBuilder("genVideoThumbFile file:");
                sb6.append(strI);
                sb6.append(" rotate:");
                sb6.append(mp4RotateVFS);
                sb6.append(" thumbSize.x:");
                sb6.append(pointK.x);
                sb6.append(" thumbSize.y:");
                sb6.append(pointK.y);
                sb6.append(" thumb.width:");
                sb6.append(bitmapZ != null ? Integer.valueOf(bitmapZ.getWidth()) : null);
                sb6.append(" thumb.height:");
                sb6.append(bitmapZ != null ? Integer.valueOf(bitmapZ.getHeight()) : null);
                m2.j("LogPost.FinderPostFileManager", sb6.toString(), null);
                if (bitmapZ != null) {
                    com.tencent.mm.sdk.platformtools.x.z0(bitmapZ, 70, Bitmap.CompressFormat.JPEG, strL, false);
                }
            }
        }
        if (!w6.k(strL)) {
            m2.e("LogPost.FinderPostFileManager", "genVideoThumbFile failed.", null);
        }
        return strL;
    }

    public final String g(String input, int i16, int i17, Rect rect) {
        kotlin.jvm.internal.o.g(input, "input");
        return h(input, j9.f96800a.j(input), i16, i17, rect);
    }

    public final String h(String input, String dstPath, int i16, int i17, Rect rect) {
        kotlin.jvm.internal.o.g(input, "input");
        kotlin.jvm.internal.o.g(dstPath, "dstPath");
        m2.j("LogPost.FinderPostFileManager", "genVideoThumbFileForPost input:" + input + ", targetWidth:" + i16 + ", targetHeight:" + i17 + ", thumbRect:" + rect + ", dstPath:" + dstPath, null);
        return f(input, i16, i17, rect, dstPath);
    }

    public final String i(String input) {
        kotlin.jvm.internal.o.g(input, "input");
        Point pointK = k(input, 4);
        m2.j("LogPost.FinderPostFileManager", "genVideoThumbFileTmp input:" + input + ", targetWidth:" + pointK.x + ", targetHeight:" + pointK.y, null);
        return f(input, pointK.x, pointK.y, null, "");
    }

    public final String j(String input, rm6 thumbRect) {
        kotlin.jvm.internal.o.g(input, "input");
        kotlin.jvm.internal.o.g(thumbRect, "thumbRect");
        int i16 = a20.f118939a.g1().f66766t;
        int integer = (int) (((thumbRect.getInteger(1) - thumbRect.getInteger(3)) / (thumbRect.getInteger(2) - thumbRect.getInteger(0))) * i16);
        Rect rect = new Rect(thumbRect.getInteger(0), thumbRect.getInteger(1), thumbRect.getInteger(2), thumbRect.getInteger(3));
        m2.j("LogPost.FinderPostFileManager", "genVideoThumbFileTmp input:" + input + ", targetWidth:" + i16 + ", targetHeight:" + integer + ", thumbRect:" + rect, null);
        return f(input, i16, integer, rect, "");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0014, code lost:
    
        if (r5 != 7) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Point k(java.lang.String r4, int r5) throws java.lang.Throwable {
        /*
            r3 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            r1 = 300(0x12c, float:4.2E-43)
            if (r0 != 0) goto La1
            r0 = 2
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r5 == r0) goto L50
            r0 = 4
            if (r5 == r0) goto L18
            r0 = 6
            if (r5 == r0) goto L18
            r0 = 7
            if (r5 == r0) goto L50
            goto La1
        L18:
            com.tencent.mm.plugin.sight.base.b r4 = j42.k.e(r4)
            if (r4 == 0) goto La1
            int r5 = r4.f152632c
            int r0 = r4.f152633d
            int r5 = java.lang.Math.min(r5, r0)
            int r0 = java.lang.Math.min(r5, r1)
            int r1 = r4.f152632c
            if (r5 != r1) goto L3f
            android.graphics.Point r5 = new android.graphics.Point
            float r1 = (float) r0
            float r1 = r1 * r2
            int r2 = r4.f152632c
            float r2 = (float) r2
            float r1 = r1 / r2
            int r4 = r4.f152633d
            float r4 = (float) r4
            float r1 = r1 * r4
            int r4 = (int) r1
            r5.<init>(r0, r4)
            goto L4f
        L3f:
            android.graphics.Point r5 = new android.graphics.Point
            float r1 = (float) r0
            float r1 = r1 * r2
            int r2 = r4.f152633d
            float r2 = (float) r2
            float r1 = r1 / r2
            int r4 = r4.f152632c
            float r4 = (float) r4
            float r1 = r1 * r4
            int r4 = (int) r1
            r5.<init>(r4, r0)
        L4f:
            return r5
        L50:
            android.graphics.BitmapFactory$Options r5 = new android.graphics.BitmapFactory$Options
            r5.<init>()
            r0 = 1
            r5.inJustDecodeBounds = r0
            com.tencent.mm.sdk.platformtools.x.F(r4, r5)
            com.tencent.mm.compatible.util.Exif r4 = com.tencent.mm.compatible.util.Exif.fromFile(r4)
            int r4 = r4.getOrientationInDegree()
            int r4 = r4 % 180
            if (r4 == 0) goto L6f
            int r4 = r5.outHeight
            int r0 = r5.outWidth
            r5.outHeight = r0
            r5.outWidth = r4
        L6f:
            int r4 = r5.outWidth
            int r0 = r5.outHeight
            int r4 = java.lang.Math.min(r4, r0)
            int r0 = java.lang.Math.min(r4, r1)
            int r1 = r5.outWidth
            if (r4 != r1) goto L90
            android.graphics.Point r4 = new android.graphics.Point
            float r1 = (float) r0
            float r1 = r1 * r2
            int r2 = r5.outWidth
            float r2 = (float) r2
            float r1 = r1 / r2
            int r5 = r5.outHeight
            float r5 = (float) r5
            float r1 = r1 * r5
            int r5 = (int) r1
            r4.<init>(r0, r5)
            goto La0
        L90:
            android.graphics.Point r4 = new android.graphics.Point
            float r1 = (float) r0
            float r1 = r1 * r2
            int r2 = r5.outHeight
            float r2 = (float) r2
            float r1 = r1 / r2
            int r5 = r5.outWidth
            float r5 = (float) r5
            float r1 = r1 * r5
            int r5 = (int) r1
            r4.<init>(r5, r0)
        La0:
            return r4
        La1:
            android.graphics.Point r4 = new android.graphics.Point
            r4.<init>(r1, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: im2.q.k(java.lang.String, int):android.graphics.Point");
    }

    public final String l(String originFilePath, String suffix) {
        kotlin.jvm.internal.o.g(originFilePath, "originFilePath");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        StringBuilder sb6 = new StringBuilder();
        j9 j9Var = j9.f96800a;
        sb6.append(j9.f96812m);
        sb6.append("video_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(originFilePath.getBytes()));
        sb6.append('_');
        sb6.append(suffix);
        sb6.append("_thumb");
        return sb6.toString();
    }

    public final void m(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        synchronized (f271017b) {
            m2.j("LogPost.FinderPostFileManager", "FinderFileTrack markPostFileToDelete ".concat(path), null);
            r4 r4VarG = r4.G();
            Set stringSet = r4VarG.getStringSet("MARK_DEL_FILES", new HashSet());
            kotlin.jvm.internal.o.d(stringSet);
            stringSet.add(path);
            r4VarG.putStringSet("MARK_DEL_FILES", stringSet);
        }
    }

    public final void n(e30 draftItem) {
        kotlin.jvm.internal.o.g(draftItem, "draftItem");
        m2.j("LogPost.FinderPostFileManager", "moveFileToPost draft", null);
        w6.v(j9.f96813n);
        if (draftItem.field_objectType == 2) {
            return;
        }
        FinderItem finderItemY0 = draftItem.y0();
        LinkedList<q04> mediaExtList = finderItemY0.getMediaExtList();
        FinderObjectDesc objectDesc = finderItemY0.getFeedObject().getObjectDesc();
        p(mediaExtList, objectDesc != null ? objectDesc.getVideo_tmpl_info() : null);
        finderItemY0.setMediaList(finderItemY0.getMediaList());
        if (finderItemY0.isLongVideo()) {
            finderItemY0.setMediaList(finderItemY0.getMediaList());
        }
        dl2.n.f214857a.b(draftItem);
    }

    public final void o(FinderItem finderObj) {
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        m2.j("LogPost.FinderPostFileManager", "moveFileToPost", null);
        j9 j9Var = j9.f96800a;
        w6.v(j9.f96813n);
        if (finderObj.isMvFeed()) {
            return;
        }
        LinkedList<q04> mediaExtList = finderObj.getMediaExtList();
        FinderObjectDesc objectDesc = finderObj.getFeedObject().getObjectDesc();
        p(mediaExtList, objectDesc != null ? objectDesc.getVideo_tmpl_info() : null);
        finderObj.setMediaList(finderObj.getMediaList());
        if (finderObj.isLongVideo()) {
            finderObj.setMediaList(finderObj.getMediaList());
        }
        dl2.t.f214868a.l(finderObj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0685  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(java.util.List r39, wq4.vt2 r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2060
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: im2.q.p(java.util.List, wq4.vt2):void");
    }
}
