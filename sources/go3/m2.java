package go3;

import android.graphics.BitmapFactory;
import com.tencent.mm.repairer.config.scan.RepairerConfigOcrTranslateDcRoute;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class m2 {

    /* renamed from: a */
    public static final m2 f254946a = new m2();

    /* renamed from: c */
    public static final Map f254948c = new HashMap();

    /* renamed from: d */
    public static final RepairerConfigOcrTranslateDcRoute f254949d = new RepairerConfigOcrTranslateDcRoute();

    /* renamed from: b */
    public static final dm.j f254947b = new i2();

    public static final void a(String str, String str2, int i16, j2 uploadCallback) throws Throwable {
        kotlin.jvm.internal.o.g(uploadCallback, "uploadCallback");
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z16 = true;
        options.inJustDecodeBounds = true;
        com.tencent.mm.sdk.platformtools.x.F(str2, options);
        String str3 = options.outMimeType;
        if ((str3 == null || str3.length() == 0) || (!wk5.i0.m(str3, "hevc", false, 2, null) && !wk5.i0.l(str3, "wxpc", false) && !wk5.i0.l(str3, "wxam", false))) {
            z16 = false;
        }
        m2 m2Var = f254946a;
        if (!z16) {
            m2Var.b(str, str2, i16, uploadCallback);
            return;
        }
        String strA = com.tencent.mm.sdk.platformtools.z2.a(str2 + w6.m(str2));
        ((com.tencent.mm.plugin.scanner.t0) ((com.tencent.mm.plugin.scanner.z) bv4.n0.c(com.tencent.mm.plugin.scanner.z.class))).getClass();
        com.tencent.mm.plugin.scanner.l1.da().sa();
        String str4 = com.tencent.mm.plugin.scanner.l1.da().ma() + String.format("%s_%s.%s", "tmp", strA, "jpg");
        if (!w6.k(str4)) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, null, null, new l2(str4, str2, str, i16, uploadCallback, null), 3, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "addUploadTask hevc image exist", null);
            m2Var.b(str, str4, i16, uploadCallback);
        }
    }

    public static final String c(String str) {
        return nt0.w1.s() + '_' + str + '_' + System.currentTimeMillis();
    }

    public final void b(String str, String str2, int i16, j2 j2Var) {
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_ScannerCdnService";
        lVar.f214949f = f254947b;
        lVar.field_mediaId = str;
        lVar.field_fullpath = str2;
        lVar.field_fileType = i16;
        lVar.field_priority = 2;
        boolean zNa = false;
        lVar.field_needStorage = false;
        lVar.field_needCompressImage = true;
        lVar.field_isStreamMedia = false;
        lVar.field_force_aeskeycdn = true;
        lVar.field_trysafecdn = false;
        int iG = v55.c1.f378898a.g(f254949d);
        if (iG == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "doUpload, isDcRoute: false, disabled by repairer.", null);
        } else if (iG != 1) {
            zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_ocr_translate_dc_route_enabled, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "doUpload, isDcRoute: " + zNa, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslationCdnService", "doUpload, isDcRoute: true, enabled by repairer.", null);
            zNa = true;
        }
        if (zNa) {
            lVar.f214951h = 5;
            lVar.field_appType = 100;
        }
        ((HashMap) f254948c).put(str, j2Var);
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
    }
}
