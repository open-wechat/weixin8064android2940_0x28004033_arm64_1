package sv2;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.os.Bundle;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.feature.sight.api.o;
import com.tencent.mm.game.report.l;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.plugin.webview.model.g4;
import com.tencent.mm.plugin.webview.model.h4;
import com.tencent.mm.plugin.webview.model.j5;
import com.tencent.mm.plugin.webview.modeltools.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import q51.w1;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f359356a = new HashMap();

    public d(a aVar) {
    }

    public static String a(CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) throws Throwable {
        WebViewJSSDKVideoItem webViewJSSDKVideoItemC = c(captureDataManager$CaptureVideoNormalModel.f146447e);
        if (webViewJSSDKVideoItemC == null) {
            return null;
        }
        String strB = b(captureDataManager$CaptureVideoNormalModel.f146448f, captureDataManager$CaptureVideoNormalModel.f146447e);
        WebViewJSSDKFileItem webViewJSSDKFileItemB = g4.f172862b.b(strB);
        if (webViewJSSDKFileItemB != null) {
            webViewJSSDKVideoItemC.f172705f = webViewJSSDKFileItemB.f172706g;
        }
        webViewJSSDKVideoItemC.f172718v.putInt("mark_edit_flag", d(captureDataManager$CaptureVideoNormalModel.a()));
        return j5.i(webViewJSSDKVideoItemC.f172704e, strB, webViewJSSDKVideoItemC.f172722w, webViewJSSDKVideoItemC.f172713q, webViewJSSDKVideoItemC.f172712p, webViewJSSDKVideoItemC.f172711o);
    }

    public static String b(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str)) {
            r6 r6Var = new r6(z7.a(str2));
            String name = r6Var.getName();
            String strSubstring = (TextUtils.isEmpty(name) || !name.contains(".")) ? null : name.substring(0, name.lastIndexOf("."));
            if (TextUtils.isEmpty(strSubstring)) {
                str = r6Var.q() + "microMsg_" + System.currentTimeMillis() + ".jpeg";
            } else {
                str = r6Var.q() + "/" + strSubstring + ".jpeg";
            }
        }
        z7 z7VarA = z7.a(str);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            m2.j("MicroMsg.Haowan.ActionAfterVideoEdited", "file is exist for path:%s!", str);
        } else {
            m2.j("MicroMsg.Haowan.ActionAfterVideoEdited", "create new thumb path:%s!", str);
            Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str2, 1);
            if (bitmapCreateVideoThumbnail == null) {
                m2.e("MicroMsg.Haowan.ActionAfterVideoEdited", "createVideoThumbnail bitmap fail for path:%s!", str);
                return "";
            }
            try {
                x.z0(ThumbnailUtils.extractThumbnail(bitmapCreateVideoThumbnail, w1.CTRL_INDEX, 400, 2), 30, Bitmap.CompressFormat.JPEG, str, true);
            } catch (IOException e16) {
                m2.e("MicroMsg.Haowan.ActionAfterVideoEdited", "saveBitmapToImage exist IOException:" + e16.getMessage(), null);
            }
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemE = h4.e(str, str);
        webViewJSSDKFileItemE.f172716t = true;
        webViewJSSDKFileItemE.f172710n = 1;
        z.Ca().a(webViewJSSDKFileItemE);
        return webViewJSSDKFileItemE.f172704e;
    }

    public static WebViewJSSDKVideoItem c(String str) {
        ((n90.e) ((o) n0.c(o.class))).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC == null) {
            m2.e("MicroMsg.Haowan.ActionAfterVideoEdited", "video after edited is error", null);
            return null;
        }
        WebViewJSSDKVideoItem webViewJSSDKVideoItemB = h4.b(str);
        webViewJSSDKVideoItemB.f172722w = bVarC.a();
        int i16 = bVarC.f152643n;
        if (i16 == 90 || i16 == 270) {
            webViewJSSDKVideoItemB.f172712p = bVarC.f152633d;
            webViewJSSDKVideoItemB.f172713q = bVarC.f152632c;
        } else {
            webViewJSSDKVideoItemB.f172712p = bVarC.f152632c;
            webViewJSSDKVideoItemB.f172713q = bVarC.f152633d;
        }
        webViewJSSDKVideoItemB.f172711o = (int) w6.l(str);
        z.Ca().a(webViewJSSDKVideoItemB);
        return webViewJSSDKVideoItemB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int d(RecordMediaReportInfo recordMediaReportInfo) {
        boolean z16 = false;
        if (recordMediaReportInfo == null) {
            return 0;
        }
        boolean z17 = ((Integer) recordMediaReportInfo.b("KEY_ADD_EMOJI_COUNT_INT", 0)).intValue() != 0 ? 1 : 0;
        boolean z18 = ((Integer) recordMediaReportInfo.b("KEY_ADD_TEXT_COUNT_INT", 0)).intValue() != 0;
        boolean z19 = ((Integer) recordMediaReportInfo.b("KEY_SELECT_MUSIC_INT", 0)).intValue() != 0;
        long jIntValue = ((Integer) recordMediaReportInfo.b("KEY_ORIGIN_MEDIA_DURATION_MS_LONG", 0)).intValue();
        long jIntValue2 = ((Integer) recordMediaReportInfo.b("KEY_VIDEO_CROP_DURATION_MS_INT", 0)).intValue();
        if (jIntValue != 0 && jIntValue2 != 0 && jIntValue != jIntValue2) {
            z16 = true;
        }
        int i16 = z18 ? z17 | 2 : z17;
        if (z19) {
            i16 |= 4;
        }
        if (z16) {
            i16 |= 8;
        }
        m2.j("MicroMsg.Haowan.ActionAfterVideoEdited", "hasEmoji:%b, hasText:%b, hasMusic:%b, hasCut:%b, editFlag:%d", Boolean.valueOf(z17), Boolean.valueOf(z18), Boolean.valueOf(z19), Boolean.valueOf(z16), Integer.valueOf(i16));
        return i16;
    }

    public static void e(CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, Bundle bundle) {
        int i16 = bundle.getInt("key_video_from", 0);
        RecordMediaReportInfo recordMediaReportInfoA = captureDataManager$CaptureVideoNormalModel.a();
        HashMap map = new HashMap();
        map.put("videoid", w6.q(captureDataManager$CaptureVideoNormalModel.f146447e));
        map.put("costtime", recordMediaReportInfoA.b("KEY_REMUX_VIDEO_COST_MS_INT", 0));
        map.put("origtime", Integer.valueOf(bundle.getInt("key_raw_video_duration", 0)));
        map.put("cliptime", Integer.valueOf(x8.W1(captureDataManager$CaptureVideoNormalModel.f146449g.longValue())));
        int i17 = bundle.getInt("key_raw_video_size", 0);
        map.put("origsize", Integer.valueOf(i17));
        map.put("remuxsize", Integer.valueOf((int) w6.l(captureDataManager$CaptureVideoNormalModel.f146447e)));
        int iIntValue = ((Integer) recordMediaReportInfoA.b("KEY_ADD_EMOJI_COUNT_INT", 0)).intValue();
        map.put("hasexpre", Integer.valueOf(iIntValue));
        int iIntValue2 = ((Integer) recordMediaReportInfoA.b("KEY_ADD_TEXT_COUNT_INT", 0)).intValue();
        map.put("hasword", recordMediaReportInfoA.b("KEY_ADD_TEXT_COUNT_INT", 0));
        map.put("hasmusic", 1);
        if (((String) recordMediaReportInfoA.b("KEY_MUSIC_ID_STRING", "")).isEmpty()) {
            map.put("hasmusic", 0);
        }
        c cVar = new c();
        cVar.f359355d = i17;
        cVar.f359352a = iIntValue2;
        cVar.f359353b = iIntValue;
        if (!((String) recordMediaReportInfoA.b("KEY_MUSIC_ID_STRING", "")).isEmpty()) {
            cVar.f359354c = 1;
        }
        b.f359351a.f359356a.put(captureDataManager$CaptureVideoNormalModel.f146447e, cVar);
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : map.entrySet()) {
            stringBuffer.append((String) entry.getKey());
            stringBuffer.append(":");
            stringBuffer.append(entry.getValue());
            stringBuffer.append(", ");
        }
        String string = stringBuffer.toString();
        Boolean bool = captureDataManager$CaptureVideoNormalModel.f146446d;
        m2.j("MicroMsg.Haowan.ActionAfterVideoEdited", "remuxResult:%b, statistic:[%s]", bool, string);
        int i18 = bundle.getInt("game_haowan_source_scene_id", 0);
        if (bool.booleanValue()) {
            l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8763, 2, 48, i18, vd0.a.a(i16, map));
        } else {
            m2.e("MicroMsg.Haowan.ActionAfterVideoEdited", "video remux error", null);
            l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 87, 8763, 2, 56, i18, vd0.a.a(i16, map));
        }
    }

    public static void f(String str, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        if (str.equals(captureDataManager$CaptureVideoNormalModel.f146448f)) {
            return;
        }
        w6.v(w6.s(str));
        if (w6.d(captureDataManager$CaptureVideoNormalModel.f146448f, str, false) > 0) {
            captureDataManager$CaptureVideoNormalModel.f146448f = str;
        }
    }

    public static void g(String str, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        if (str.equals(captureDataManager$CaptureVideoNormalModel.f146447e)) {
            return;
        }
        w6.v(w6.s(str));
        if (w6.d(captureDataManager$CaptureVideoNormalModel.f146447e, str, false) > 0) {
            captureDataManager$CaptureVideoNormalModel.f146447e = str;
        }
    }
}
