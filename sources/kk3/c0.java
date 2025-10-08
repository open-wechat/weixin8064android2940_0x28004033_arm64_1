package kk3;

import android.graphics.Bitmap;
import android.text.TextUtils;
import aw0.m2;
import aw0.u2;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public final class c0 {

    /* renamed from: a */
    public static final c0 f290904a = new c0();

    /* renamed from: b */
    public static final oh5.g f290905b = oh5.h.a(a0.f290900d);

    /* renamed from: c */
    public static final oh5.g f290906c = oh5.h.a(b0.f290902d);

    /* renamed from: d */
    public static final oh5.g f290907d = oh5.h.a(z.f291017d);

    /* renamed from: e */
    public static final r4 f290908e = r4.H("media_file_key");

    /* renamed from: f */
    public static final oh5.g f290909f = oh5.h.a(l.f290950d);

    /* renamed from: g */
    public static final HashSet f290910g = new HashSet();

    public final boolean A(String videoPath, String thumbPath, int i16) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        return z(s63.d.p(videoPath), thumbPath, i16);
    }

    public final void a(RecordConfigProvider configProvider) {
        String strC;
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        if (TextUtils.isEmpty(configProvider.E)) {
            configProvider.E = n();
        }
        if (TextUtils.isEmpty(configProvider.D)) {
            String str = "photoCapture_" + System.currentTimeMillis();
            h hVar = h.f290933a;
            if (hVar.f()) {
                strC = hVar.c("capture", str);
            } else {
                String strI = w6.i("wcf://temp/" + str, true);
                if (strI == null) {
                    strC = a3.f181960a.getCacheDir().getAbsolutePath() + '/' + str;
                } else {
                    strC = strI;
                }
            }
            configProvider.D = strC;
        }
        if (TextUtils.isEmpty(configProvider.A)) {
            configProvider.A = m();
        }
        c(configProvider);
    }

    public final void b(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        if (TextUtils.isEmpty(configProvider.E)) {
            configProvider.E = u2.m() + "/vsg_output_" + System.currentTimeMillis();
        }
    }

    public final void c(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        h hVar = h.f290933a;
        if (!hVar.f()) {
            if (TextUtils.isEmpty(configProvider.C)) {
                configProvider.C = m2.fa().da() + "/vsg_thumb_" + System.currentTimeMillis();
            }
            if (TextUtils.isEmpty(configProvider.B)) {
                configProvider.B = m2.fa().da() + "/vsg_output_" + System.currentTimeMillis();
                return;
            }
            return;
        }
        String strB = hVar.b("edit");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(configProvider.C)) {
            configProvider.C = strB + "/vsg_thumb_" + jCurrentTimeMillis;
        }
        if (TextUtils.isEmpty(configProvider.B)) {
            configProvider.B = strB + "/vsg_output_" + jCurrentTimeMillis;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:79|(1:81)(1:(3:83|(1:85)|86)(1:87))|88|(7:144|90|(1:92)|146|(2:100|(3:102|103|104)(11:105|(1:107)|108|109|143|110|(2:120|111)|147|113|(1:118)(1:117)|119))(1:126)|127|135)|98|146|(0)(0)|127|135) */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x010d, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0112, code lost:
    
        r11 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0113, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0075 A[Catch: all -> 0x010d, Exception -> 0x0112, TRY_ENTER, TryCatch #5 {Exception -> 0x0112, all -> 0x010d, blocks: (B:100:0x0075, B:102:0x007b, B:105:0x008e, B:107:0x0094, B:108:0x009e, B:126:0x00f7), top: B:146:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00f7 A[Catch: all -> 0x010d, Exception -> 0x0112, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x0112, all -> 0x010d, blocks: (B:100:0x0075, B:102:0x007b, B:105:0x008e, B:107:0x0094, B:108:0x009e, B:126:0x00f7), top: B:146:0x0073 }] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String d(android.content.Context r8, android.content.Intent r9, java.lang.String r10, java.lang.String r11, android.net.Uri r12) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk3.c0.d(android.content.Context, android.content.Intent, java.lang.String, java.lang.String, android.net.Uri):java.lang.String");
    }

    public final String e(String str, String videoPath, int i16) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        String thumbPath = h.f290933a.c("other", null);
        if (x8.K0(str)) {
            A(videoPath, thumbPath, i16);
        } else if (i16 > 0) {
            kotlin.jvm.internal.o.d(str);
            kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
            z(com.tencent.mm.sdk.platformtools.x.d0(str), thumbPath, i16);
        } else {
            kotlin.jvm.internal.o.d(str);
            thumbPath = str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "checkSaveVideoThumb: " + i16 + ", " + thumbPath + ", " + videoPath + ", " + str, null);
        return thumbPath;
    }

    public final Bitmap f(Bitmap bitmap, int i16) {
        int height;
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        if (i16 <= 0 || Math.min(bitmap.getWidth(), bitmap.getHeight()) <= i16) {
            return bitmap;
        }
        if (bitmap.getWidth() < bitmap.getHeight()) {
            height = (int) (((bitmap.getHeight() * i16) * 1.0f) / bitmap.getWidth());
        } else {
            height = i16;
            i16 = (int) (((bitmap.getWidth() * i16) * 1.0f) / bitmap.getHeight());
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i16, height, true);
        kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        return bitmapCreateScaledBitmap;
    }

    public final void g(String newVideoPath, boolean z16) throws IOException {
        kotlin.jvm.internal.o.g(newVideoPath, "newVideoPath");
        if (newVideoPath.length() == 0) {
            return;
        }
        String strS = w6.s(newVideoPath);
        w6.v(strS);
        if (z16) {
            w6.u(strS);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:124|(7:127|76|(2:78|79)|126|(2:86|(3:88|89|90)(10:91|(1:93)|94|95|125|96|(2:107|97)|129|99|(1:106)(1:103)))(1:114)|115|118)|84|126|(0)(0)|115|118) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0103, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0104, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0105, code lost:
    
        r7 = r2;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0107, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0108, code lost:
    
        r3 = null;
        r2 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x010a A[Catch: all -> 0x0103, Exception -> 0x0107, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0107, all -> 0x0103, blocks: (B:86:0x007b, B:88:0x0081, B:91:0x0094, B:93:0x009a, B:94:0x00ac, B:114:0x010a), top: B:126:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x007b A[Catch: all -> 0x0103, Exception -> 0x0107, TRY_ENTER, TryCatch #6 {Exception -> 0x0107, all -> 0x0103, blocks: (B:86:0x007b, B:88:0x0081, B:91:0x0094, B:93:0x009a, B:94:0x00ac, B:114:0x010a), top: B:126:0x0079 }] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String h(android.content.Context r16, android.content.Intent r17, java.lang.String r18, java.lang.String r19, android.net.Uri r20) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kk3.c0.h(android.content.Context, android.content.Intent, java.lang.String, java.lang.String, android.net.Uri):java.lang.String");
    }

    public final void i(fn0.b bVar) {
        if (bVar != null) {
            ((rd5.t0) rd5.t0.f344539d).h(new m(bVar), "deleteDaemonMediaFile");
        }
    }

    public final void j(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "deleteDir >> filePath: " + str, null);
        boolean zK = w6.k(str);
        boolean z16 = false;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MediaFileUtil", "path:" + str + "  fileExist:" + zK, new Object[0]);
        if (str != null && wk5.n0.y(str, "DCIM", true)) {
            z16 = true;
        }
        if (!z16 && zK) {
            ((rd5.t0) rd5.t0.f344539d).h(new p(str), "MediaFileUtil_deleteMediaFile");
        }
    }

    public final void k(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "deleteMarkFilePath " + str, null);
        HashSet hashSet = new HashSet();
        r4 r4Var = f290908e;
        Set setV = r4Var.v("media_file_delete_set", hashSet);
        if (setV.contains(str)) {
            setV.remove(str);
            j(str);
        }
        r4Var.B("media_file_delete_set", setV);
    }

    public final void l(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "deleteVideoFileWithCheckPath " + str, null);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z16 = false;
        if (str != null) {
            String strDa = m2.fa().da();
            kotlin.jvm.internal.o.f(strDa, "getAccVideoPath(...)");
            if (wk5.n0.y(str, strDa, false)) {
                z16 = true;
            }
        }
        if (z16) {
            j(str);
        }
    }

    public final String m() {
        h hVar = h.f290933a;
        if (hVar.f()) {
            String strK = s63.d.k(hVar.b("capture"));
            kotlin.jvm.internal.o.f(strK, "getTempFileName(...)");
            return strK;
        }
        String strK2 = s63.d.k(m2.fa().da());
        kotlin.jvm.internal.o.f(strK2, "getTempFileName(...)");
        return strK2;
    }

    public final String n() {
        String str = "photoEdited_" + System.currentTimeMillis();
        h hVar = h.f290933a;
        if (hVar.f()) {
            return hVar.c("edit", str);
        }
        String strI = w6.i("wcf://temp/" + str, true);
        if (strI != null) {
            return strI;
        }
        return a3.f181960a.getCacheDir().getAbsolutePath() + '/' + str;
    }

    public final String o(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(((String) ((oh5.n) f290907d).getValue()) + str + ".p");
        sb6.append(".mixa");
        return sb6.toString();
    }

    public final String p(long j16) {
        oh5.g gVar = f290906c;
        w6.v((String) ((oh5.n) gVar).getValue());
        return ((String) ((oh5.n) gVar).getValue()) + "thumb" + j16 + ResourcesUtils.JPG;
    }

    public final boolean q(RecordConfigProvider recordConfigProvider, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "configProvider : " + recordConfigProvider + "  isCaptureMedia:" + z16 + "  ", null);
        if (!z16) {
            return false;
        }
        if (recordConfigProvider == null) {
            return true;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new q(recordConfigProvider), "mux_save_work_daemon");
        return true;
    }

    public final void r(String str) {
        if (TextUtils.isEmpty(str) || !w6.k(str)) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new s(str));
    }

    public final boolean s(RecordConfigProvider recordConfigProvider, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "configProvider : " + recordConfigProvider + "  isCaptureMedia:" + z16 + "  ", null);
        if (!z16) {
            return false;
        }
        if (recordConfigProvider == null) {
            return true;
        }
        if (w6.k(recordConfigProvider.A)) {
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).fa(a3.f181960a, recordConfigProvider.A, recordConfigProvider.B);
        }
        ((rd5.t0) rd5.t0.f344539d).h(new t(recordConfigProvider), "handleNoNeedRemuxCaptureVideo");
        return true;
    }

    public final void t(RecordConfigProvider recordConfigProvider, boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "configProvider : " + recordConfigProvider + "  isCaptureMedia:" + z16 + "   change:" + z17, null);
        if (recordConfigProvider != null) {
            ((rd5.t0) rd5.t0.f344539d).h(new u(recordConfigProvider, recordConfigProvider, z16, z17), "mux_save_work");
        }
    }

    public final void u(boolean z16, String inputVideoPath, String outputVideoPath, boolean z17, boolean z18, boolean z19) {
        kotlin.jvm.internal.o.g(inputVideoPath, "inputVideoPath");
        kotlin.jvm.internal.o.g(outputVideoPath, "outputVideoPath");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "handleRemuxVideo >> saveSourceMedia: " + z16 + ", savaToSysAlbumIfMediaEdited: " + z17 + ", isCaptureMedia: " + z18 + ". change: " + z19, null);
        ((rd5.t0) rd5.t0.f344539d).h(new v(z16, inputVideoPath, outputVideoPath, z18, z17, z19), "mux_save_work");
    }

    public final void v(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "cache delete file " + str, null);
        HashSet hashSet = new HashSet();
        r4 r4Var = f290908e;
        Set setV = r4Var.v("media_file_delete_set", hashSet);
        setV.add(str);
        r4Var.B("media_file_delete_set", setV);
    }

    public final void w(String str) {
        boolean z16 = false;
        if (str != null && wk5.n0.y(str, "photoEdited_", false)) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "markDeletePhotoEditFile: " + str, null);
            v(str);
        }
    }

    public final void x(ArrayList imagePathList) {
        kotlin.jvm.internal.o.g(imagePathList, "imagePathList");
        Iterator it = imagePathList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            boolean z16 = false;
            if (str != null && wk5.n0.y(str, "photoEdited_", false)) {
                z16 = true;
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "markDeletePhotoEditFile: " + str, null);
                f290904a.v(str);
            }
        }
    }

    public final void y(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "markTimingDeleteFile file " + str, null);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashSet hashSet = new HashSet();
        r4 r4Var = f290908e;
        Set setV = r4Var.v("media_timing_delete_set", hashSet);
        setV.add(str);
        r4Var.B("media_timing_delete_set", setV);
    }

    public final boolean z(Bitmap bitmap, String thumbPath, int i16) {
        kotlin.jvm.internal.o.g(thumbPath, "thumbPath");
        if (w6.k(thumbPath)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", thumbPath.concat(" is exit"), null);
            w6.h(thumbPath);
        }
        if (bitmap != null && i16 > 0) {
            Bitmap bitmapF = f(bitmap, i16);
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmapF, 60, Bitmap.CompressFormat.JPEG, thumbPath, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "saveThumb: target=" + i16 + ", source=[" + bitmap.getWidth() + ',' + bitmap.getHeight() + ',' + bitmap.getByteCount() + "], output=[" + bitmapF.getWidth() + ',' + bitmapF.getHeight() + ']', null);
            } catch (IOException unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaFileUtil", "thumbSize > 0 and save error", null);
                return false;
            }
        } else {
            if (bitmap == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaFileUtil", "saveThumb error", null);
                return false;
            }
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 60, Bitmap.CompressFormat.JPEG, thumbPath, true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileUtil", "saveThumb: source=[" + bitmap.getWidth() + ',' + bitmap.getHeight() + ',' + bitmap.getByteCount() + "], output=[" + bitmap.getWidth() + ',' + bitmap.getHeight() + ']', null);
            } catch (IOException unused2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaFileUtil", "save error", null);
                return false;
            }
        }
        return true;
    }
}
