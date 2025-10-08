package st2;

import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.y6;
import com.tencent.mm.vfs.z7;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import vj.u7;

/* loaded from: classes10.dex */
public final class p {

    /* renamed from: a */
    public static final p f358923a = new p();

    /* renamed from: b */
    public static o f358924b = o.f358919d;

    public final String a(GalleryItem$MediaItem mediaItem) {
        kotlin.jvm.internal.o.g(mediaItem, "mediaItem");
        if (!(mediaItem instanceof GalleryItem$LivePhotoMediaItem)) {
            String mOriginalPath = mediaItem.f130043d;
            kotlin.jvm.internal.o.f(mOriginalPath, "mOriginalPath");
            return mOriginalPath;
        }
        return mediaItem.f130043d + '_' + ((GalleryItem$LivePhotoMediaItem) mediaItem).f130039w;
    }

    public final long b(GalleryItem$MediaItem mediaItem) {
        kotlin.jvm.internal.o.g(mediaItem, "mediaItem");
        if (!(mediaItem instanceof GalleryItem$LivePhotoMediaItem)) {
            return w6.l(mediaItem.f130043d);
        }
        GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = (GalleryItem$LivePhotoMediaItem) mediaItem;
        if (galleryItem$LivePhotoMediaItem.C != 1) {
            u7 u7Var = (u7) n0.c(u7.class);
            long j16 = mediaItem.f130047h;
            String mOriginalPath = mediaItem.f130043d;
            kotlin.jvm.internal.o.f(mOriginalPath, "mOriginalPath");
            String mThumbPath = mediaItem.f130046g;
            kotlin.jvm.internal.o.f(mThumbPath, "mThumbPath");
            if (!((br.q) u7Var).da(j16, mOriginalPath, mThumbPath).f438078a.f438063a) {
                m2.e("MicroMsg.MediaUtil", "getOriginSize with live error. mediaItem:" + mediaItem.f130047h, null);
                return 0L;
            }
        }
        return galleryItem$LivePhotoMediaItem.f130039w == 1 ? w6.l(mediaItem.f130043d) + w6.l(mediaItem.f130046g) : w6.l(mediaItem.f130046g);
    }

    public final com.tencent.mm.plugin.sight.base.b c(String str) {
        if (TextUtils.isEmpty(str)) {
            return new com.tencent.mm.plugin.sight.base.b();
        }
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC == null) {
            bVarC = new com.tencent.mm.plugin.sight.base.b();
        }
        if (bVarC.f152633d <= 0 || bVarC.f152632c <= 0) {
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(str);
                bVarC.f152632c = x8.O(mediaMetadataRetriever.extractMetadata(18), 0);
                bVarC.f152633d = x8.O(mediaMetadataRetriever.extractMetadata(19), 0);
                bVarC.f152631b = x8.O(mediaMetadataRetriever.extractMetadata(20), 0);
                bVarC.f152630a = x8.O(mediaMetadataRetriever.extractMetadata(9), 0);
                mediaMetadataRetriever.release();
            } catch (Exception unused) {
            }
        }
        int mp4RotateVFS = SightVideoJNI.getMp4RotateVFS(str);
        m2.j("MicroMsg.MediaUtil", "width %d, height %d, rotate %d", Integer.valueOf(bVarC.f152632c), Integer.valueOf(bVarC.f152633d), Integer.valueOf(mp4RotateVFS));
        if (mp4RotateVFS == 90 || mp4RotateVFS == 270) {
            int i16 = bVarC.f152633d;
            bVarC.f152633d = bVarC.f152632c;
            bVarC.f152632c = i16;
        }
        return bVarC;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x005e A[Catch: all -> 0x00ab, TryCatch #0 {all -> 0x00ab, blocks: (B:38:0x0010, B:40:0x0022, B:42:0x0039, B:48:0x0047, B:51:0x0061, B:50:0x005e, B:52:0x0064, B:54:0x007c, B:55:0x0087), top: B:59:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l d(java.lang.String r13) {
        /*
            r12 = this;
            java.lang.String r0 = "substring(...)"
            boolean r1 = android.text.TextUtils.isEmpty(r13)
            r2 = 0
            if (r1 == 0) goto Lb
            return r2
        Lb:
            fo.d r1 = new fo.d
            r1.<init>()
            r1.setDataSource(r13)     // Catch: java.lang.Throwable -> Lab
            r13 = 23
            java.lang.String r13 = r1.extractMetadata(r13)     // Catch: java.lang.Throwable -> Lab
            r1.release()     // Catch: java.lang.Throwable -> Lab
            boolean r1 = android.text.TextUtils.isEmpty(r13)     // Catch: java.lang.Throwable -> Lab
            if (r1 != 0) goto Lab
            kotlin.jvm.internal.o.d(r13)     // Catch: java.lang.Throwable -> Lab
            char[] r13 = r13.toCharArray()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r1 = "toCharArray(...)"
            kotlin.jvm.internal.o.f(r13, r1)     // Catch: java.lang.Throwable -> Lab
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lab
            r1.<init>()     // Catch: java.lang.Throwable -> Lab
            int r3 = r13.length     // Catch: java.lang.Throwable -> Lab
            r4 = 0
            r5 = r4
        L37:
            if (r5 >= r3) goto L64
            char r6 = r13[r5]     // Catch: java.lang.Throwable -> Lab
            r7 = 43
            if (r6 == r7) goto L5e
            r7 = 45
            if (r6 == r7) goto L5e
            r7 = 46
            if (r6 == r7) goto L5e
            java.lang.String r7 = ""
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lab
            r8.<init>()     // Catch: java.lang.Throwable -> Lab
            r8.append(r6)     // Catch: java.lang.Throwable -> Lab
            r8.append(r7)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r7 = r8.toString()     // Catch: java.lang.Throwable -> Lab
            boolean r7 = android.text.TextUtils.isDigitsOnly(r7)     // Catch: java.lang.Throwable -> Lab
            if (r7 == 0) goto L61
        L5e:
            r1.append(r6)     // Catch: java.lang.Throwable -> Lab
        L61:
            int r5 = r5 + 1
            goto L37
        L64:
            java.lang.String r13 = r1.toString()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.o.f(r13, r1)     // Catch: java.lang.Throwable -> Lab
            r7 = 43
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6 = r13
            int r1 = wk5.n0.L(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lab
            r3 = -1
            if (r3 != r1) goto L87
            r7 = 45
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            r6 = r13
            int r1 = wk5.n0.L(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lab
        L87:
            java.lang.String r3 = r13.substring(r4, r1)     // Catch: java.lang.Throwable -> Lab
            kotlin.jvm.internal.o.f(r3, r0)     // Catch: java.lang.Throwable -> Lab
            double r3 = java.lang.Double.parseDouble(r3)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r13 = r13.substring(r1)     // Catch: java.lang.Throwable -> Lab
            kotlin.jvm.internal.o.f(r13, r0)     // Catch: java.lang.Throwable -> Lab
            double r0 = java.lang.Double.parseDouble(r13)     // Catch: java.lang.Throwable -> Lab
            oh5.l r13 = new oh5.l     // Catch: java.lang.Throwable -> Lab
            java.lang.Double r3 = java.lang.Double.valueOf(r3)     // Catch: java.lang.Throwable -> Lab
            java.lang.Double r0 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> Lab
            r13.<init>(r3, r0)     // Catch: java.lang.Throwable -> Lab
            return r13
        Lab:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: st2.p.d(java.lang.String):oh5.l");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e(java.lang.String r6, java.util.List r7, java.util.Map r8) {
        /*
            r5 = this;
            java.lang.String r0 = "dirPath"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "targetNameList"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.String r0 = "cacheResult"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.Object r0 = r8.get(r6)
            java.util.Set r0 = (java.util.Set) r0
            r1 = 0
            if (r0 == 0) goto L45
            java.util.Iterator r2 = r7.iterator()
        L1d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L31
            java.lang.Object r3 = r2.next()
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r0.contains(r4)
            if (r4 == 0) goto L1d
            goto L32
        L31:
            r3 = r1
        L32:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L45
            java.lang.String r0 = ""
            boolean r0 = kotlin.jvm.internal.o.b(r3, r0)
            if (r0 != 0) goto L45
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
        L42:
            r6 = r6 ^ 1
            return r6
        L45:
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = ph5.d0.q(r7, r2)
            r0.<init>(r2)
            java.util.Iterator r7 = r7.iterator()
        L54:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L69
            java.lang.Object r2 = r7.next()
            java.lang.String r2 = (java.lang.String) r2
            wk5.t r3 = new wk5.t
            r3.<init>(r2)
            r0.add(r3)
            goto L54
        L69:
            java.util.Iterator r7 = r0.iterator()
        L6d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r7.next()
            r2 = r0
            wk5.t r2 = (wk5.t) r2
            r2.getClass()
            java.util.regex.Pattern r2 = r2.f393312d
            java.util.regex.Matcher r2 = r2.matcher(r6)
            boolean r2 = r2.find()
            if (r2 == 0) goto L6d
            r1 = r0
        L8a:
            wk5.t r1 = (wk5.t) r1
            java.lang.String r7 = java.lang.String.valueOf(r1)
            if (r1 == 0) goto Lab
            boolean r0 = r8.containsKey(r6)
            if (r0 != 0) goto La0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r8.put(r6, r0)
        La0:
            java.lang.Object r6 = r8.get(r6)
            java.util.Set r6 = (java.util.Set) r6
            if (r6 == 0) goto Lab
            r6.add(r7)
        Lab:
            java.lang.String r6 = java.lang.String.valueOf(r1)
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r6)
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: st2.p.e(java.lang.String, java.util.List, java.util.Map):boolean");
    }

    public final boolean f(String tempPath, FileDescriptor fileDescriptor) throws IOException {
        kotlin.jvm.internal.o.g(tempPath, "tempPath");
        kotlin.jvm.internal.o.g(fileDescriptor, "fileDescriptor");
        FileInputStream fileInputStream = new FileInputStream(fileDescriptor);
        y6 y6Var = new y6(new r6(z7.a(tempPath)));
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i16 = fileInputStream.read(bArr);
                    if (i16 <= 0) {
                        fileInputStream.close();
                        y6Var.close();
                        return true;
                    }
                    y6Var.write(bArr, 0, i16);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MediaUtil", "saveFdToPath exception:" + e16.getMessage(), null);
                fileInputStream.close();
                y6Var.close();
                return false;
            }
        } catch (Throwable th6) {
            fileInputStream.close();
            y6Var.close();
            throw th6;
        }
    }
}
