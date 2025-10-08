package pw3;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.os.Vibrator;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ReportAdClickEvent;
import com.tencent.mm.autogen.events.SnsAdListScrollEvent;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.j4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.q1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.widget.q2;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.wxmm.v2helper;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import pp2.s6;
import rg0.j1;
import wq4.d8;
import wq4.mv5;
import wq4.q84;
import wq4.t84;
import wq4.um2;
import y42.t2;

/* loaded from: classes4.dex */
public abstract class x0 {

    /* renamed from: a */
    public static Vibrator f331597a = null;

    /* renamed from: b */
    public static int f331598b = 3200;

    /* renamed from: c */
    public static String f331599c = "";

    /* renamed from: d */
    public static String f331600d = "";

    /* renamed from: e */
    public static String f331601e = "";

    /* renamed from: f */
    public static final String f331602f = w9.a(R.string.fy9);

    public static String A(um2 um2Var) {
        SnsMethodCalculate.markStartTimeMs("getFinderShareObjectNickname", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (um2Var == null) {
            SnsMethodCalculate.markEndTimeMs("getFinderShareObjectNickname", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return "";
        }
        if (!x8.K0(um2Var.getString(15))) {
            String strU = tv0.y.u(um2Var.getString(15));
            SnsMethodCalculate.markEndTimeMs("getFinderShareObjectNickname", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return strU;
        }
        if (x8.K0(um2Var.getString(2))) {
            SnsMethodCalculate.markEndTimeMs("getFinderShareObjectNickname", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return "";
        }
        String strU2 = tv0.y.u(um2Var.getString(2));
        SnsMethodCalculate.markEndTimeMs("getFinderShareObjectNickname", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strU2;
    }

    public static void A0(View view, Context context) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("scaleImageView", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (view != null && is4.a.q(context) > 1.0f) {
            float fQ = is4.a.q(context);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int iB = is4.a.b(context, 60);
            int i17 = layoutParams.width;
            if (i17 >= 0 && (i16 = layoutParams.height) >= 0) {
                int i18 = (int) (i17 * fQ);
                int i19 = (int) (fQ * i16);
                if (i18 > iB) {
                    i18 = iB;
                }
                layoutParams.width = i18;
                if (i19 <= iB) {
                    iB = i19;
                }
                layoutParams.height = iB;
                view.setLayoutParams(layoutParams);
            }
        }
        SnsMethodCalculate.markEndTimeMs("scaleImageView", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static String B(String str) {
        SnsMethodCalculate.markStartTimeMs("getFullStrSeq", "com.tencent.mm.plugin.sns.data.SnsUtil");
        StringBuffer stringBuffer = new StringBuffer(str);
        while (stringBuffer.length() < 25) {
            stringBuffer.insert(0, "0");
        }
        String string = stringBuffer.toString();
        SnsMethodCalculate.markEndTimeMs("getFullStrSeq", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return string;
    }

    public static void B0(String str) {
        SnsMethodCalculate.markStartTimeMs("setMediaEditPublishId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("setMediaEditPublishId", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return;
        }
        f331601e += str + ";";
        SnsMethodCalculate.markEndTimeMs("setMediaEditPublishId", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static Rect C(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("getGridSrc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        SnsMethodCalculate.markEndTimeMs("getGridSrc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return rect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:551:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:586:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x057f  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:764:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:815:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:818:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:821:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:879:0x09ac  */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.sns.ui.vs C0(com.tencent.mm.plugin.sns.storage.SnsInfo r37, com.tencent.mm.protocal.protobuf.SnsObject r38, android.content.Context r39, com.tencent.mm.plugin.sns.ui.pp r40, boolean r41, com.tencent.mm.storage.h7 r42, java.lang.String r43, java.util.Map r44, java.util.Map r45, java.util.List r46) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.x0.C0(com.tencent.mm.plugin.sns.storage.SnsInfo, com.tencent.mm.protocal.protobuf.SnsObject, android.content.Context, com.tencent.mm.plugin.sns.ui.pp, boolean, com.tencent.mm.storage.h7, java.lang.String, java.util.Map, java.util.Map, java.util.List):com.tencent.mm.plugin.sns.ui.vs");
    }

    public static int D(String str) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("getMediaTypeValue", "com.tencent.mm.plugin.sns.data.SnsUtil");
        SnsMethodCalculate.markStartTimeMs("getMediaTypeInFile", "com.tencent.mm.plugin.sns.data.SnsUtil");
        int i16 = 4;
        int i17 = 0;
        try {
            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
            if (optionsJ0 == null || (str2 = optionsJ0.outMimeType) == null) {
                SnsMethodCalculate.markEndTimeMs("getMediaTypeInFile", "com.tencent.mm.plugin.sns.data.SnsUtil");
            } else {
                String lowerCase = str2.toLowerCase();
                if (lowerCase.indexOf("png") >= 0) {
                    SnsMethodCalculate.markEndTimeMs("getMediaTypeInFile", "com.tencent.mm.plugin.sns.data.SnsUtil");
                    i17 = 1;
                } else if (lowerCase.indexOf("jpg") >= 0 || lowerCase.indexOf("jpeg") >= 0) {
                    SnsMethodCalculate.markEndTimeMs("getMediaTypeInFile", "com.tencent.mm.plugin.sns.data.SnsUtil");
                    i17 = 2;
                } else if (lowerCase.indexOf("wxam") >= 0) {
                    SnsMethodCalculate.markEndTimeMs("getMediaTypeInFile", "com.tencent.mm.plugin.sns.data.SnsUtil");
                    i17 = 4;
                } else if (lowerCase.indexOf("vcodec") >= 0) {
                    SnsMethodCalculate.markEndTimeMs("getMediaTypeInFile", "com.tencent.mm.plugin.sns.data.SnsUtil");
                    i17 = 5;
                } else {
                    SnsMethodCalculate.markEndTimeMs("getMediaTypeInFile", "com.tencent.mm.plugin.sns.data.SnsUtil");
                }
            }
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("getMediaTypeInFile", "com.tencent.mm.plugin.sns.data.SnsUtil");
        }
        if (str.indexOf("png") >= 0) {
            i16 = 1;
        } else if (str.indexOf("jpg") >= 0 || str.indexOf("jpeg") >= 0) {
            i16 = 2;
        } else if (str.indexOf("mp3") >= 0) {
            i16 = 3;
        } else if (str.indexOf("wxam") < 0) {
            if (str.indexOf("vcodec") >= 0) {
                SnsMethodCalculate.markEndTimeMs("getMediaTypeValue", "com.tencent.mm.plugin.sns.data.SnsUtil");
                return 5;
            }
            i16 = i17;
        }
        SnsMethodCalculate.markEndTimeMs("getMediaTypeValue", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return i16;
    }

    public static boolean D0(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("strContainsIgnoreCase", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("strContainsIgnoreCase", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return false;
        }
        boolean zContains = str.toLowerCase().contains(str2.toLowerCase());
        SnsMethodCalculate.markEndTimeMs("strContainsIgnoreCase", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return zContains;
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x00c6, code lost:
    
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 0) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x00f7, code lost:
    
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 0) goto L349;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.CharSequence E(com.tencent.mm.protocal.protobuf.TimeLineObject r16, android.content.Context r17, java.util.Map r18) {
        /*
            Method dump skipped, instructions count: 955
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.x0.E(com.tencent.mm.protocal.protobuf.TimeLineObject, android.content.Context, java.util.Map):java.lang.CharSequence");
    }

    public static long E0(String str) {
        SnsMethodCalculate.markStartTimeMs("unsignedStringToLong", "com.tencent.mm.plugin.sns.data.SnsUtil");
        long jLongValue = 0;
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("unsignedStringToLong", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 0L;
        }
        try {
            jLongValue = new BigInteger(str).longValue();
        } catch (NumberFormatException | Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("unsignedStringToLong", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return jLongValue;
    }

    public static int F() {
        SnsMethodCalculate.markStartTimeMs("getNetType", "com.tencent.mm.plugin.sns.data.SnsUtil");
        int i16 = w4.y(a3.f181960a) ? 1 : w4.p(a3.f181960a) ? 3 : w4.q(a3.f181960a) ? 4 : w4.o(a3.f181960a) ? 2 : w4.r(a3.f181960a) ? 5 : 0;
        SnsMethodCalculate.markEndTimeMs("getNetType", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return i16;
    }

    public static boolean F0(t84 t84Var) {
        t84 t84Var2;
        SnsMethodCalculate.markStartTimeMs("uploadInfoIsUploadError", "com.tencent.mm.plugin.sns.data.SnsUtil");
        boolean z16 = true;
        if (t84Var.f410560n != 1 && ((t84Var2 = t84Var.D) == null || t84Var2.f410560n != 1)) {
            z16 = false;
        }
        SnsMethodCalculate.markEndTimeMs("uploadInfoIsUploadError", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return z16;
    }

    public static int G() {
        SnsMethodCalculate.markStartTimeMs("getPicReportNetworkType", "com.tencent.mm.plugin.sns.data.SnsUtil");
        Context context = a3.f181960a;
        if (w4.o(context)) {
            SnsMethodCalculate.markEndTimeMs("getPicReportNetworkType", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 1;
        }
        if (w4.p(context)) {
            SnsMethodCalculate.markEndTimeMs("getPicReportNetworkType", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 2;
        }
        if (w4.q(context)) {
            SnsMethodCalculate.markEndTimeMs("getPicReportNetworkType", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 3;
        }
        if (w4.y(context)) {
            SnsMethodCalculate.markEndTimeMs("getPicReportNetworkType", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 4;
        }
        SnsMethodCalculate.markEndTimeMs("getPicReportNetworkType", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return 0;
    }

    public static boolean G0(t84 t84Var) {
        t84 t84Var2;
        SnsMethodCalculate.markStartTimeMs("uploadInfoIsUploadFinish", "com.tencent.mm.plugin.sns.data.SnsUtil");
        boolean z16 = t84Var.f410560n == 0 && ((t84Var2 = t84Var.D) == null || t84Var2.f410560n == 0);
        SnsMethodCalculate.markEndTimeMs("uploadInfoIsUploadFinish", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return z16;
    }

    public static Rect H(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("getRectSrc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        Rect rect = new Rect(bitmap.getWidth() / 4, 0, (int) ((r2 * 3) / 4.0d), bitmap.getHeight());
        SnsMethodCalculate.markEndTimeMs("getRectSrc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return rect;
    }

    public static void H0(long[] jArr) {
        SnsMethodCalculate.markStartTimeMs("vabriate", "com.tencent.mm.plugin.sns.data.SnsUtil");
        try {
            if (f331597a == null) {
                f331597a = (Vibrator) a3.f181960a.getSystemService("vibrator");
            }
            f331597a.vibrate(jArr, -1);
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsUtil", e16, "vibrate error!", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("vabriate", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static String I(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("getRequestKey", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = i16 + "-" + str;
        SnsMethodCalculate.markEndTimeMs("getRequestKey", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static int J(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSOSImageGallerySearchSource", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (i16 == 1 || i16 == 8) {
            SnsMethodCalculate.markEndTimeMs("getSOSImageGallerySearchSource", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 5;
        }
        if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("getSOSImageGallerySearchSource", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 8;
        }
        if (i16 == 3) {
            SnsMethodCalculate.markEndTimeMs("getSOSImageGallerySearchSource", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 9;
        }
        if (i16 == 4 || i16 == 5) {
            SnsMethodCalculate.markEndTimeMs("getSOSImageGallerySearchSource", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 6;
        }
        SnsMethodCalculate.markEndTimeMs("getSOSImageGallerySearchSource", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return 0;
    }

    public static String K(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsAdSightName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "sightad_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsAdSightName", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str, q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsAdSightName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String L(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsBigName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "snsb_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsBigName", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str + h0(q84Var), q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsBigName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String M(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsBigNameWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "snsb_" + s(str);
        SnsMethodCalculate.markEndTimeMs("getSnsBigNameWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static String N(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsBlurGridName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "snsblurs_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsBlurGridName", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str + h0(q84Var), q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsBlurGridName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String O(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsBlurName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "snsblurt_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsBlurName", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str + h0(q84Var), q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsBlurName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String P(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsHdName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "snshd_" + s(q84Var.f408099d);
        SnsMethodCalculate.markEndTimeMs("getSnsHdName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str;
    }

    public static String Q(List list) {
        SnsMethodCalculate.markStartTimeMs("getSnsMediasName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        SnsMethodCalculate.markStartTimeMs("getUserUIPhotoComposing", "com.tencent.mm.plugin.sns.ui.config.SnsUserUIConfig");
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_user_photo_composing, true);
        SnsMethodCalculate.markEndTimeMs("getUserUIPhotoComposing", "com.tencent.mm.plugin.sns.ui.config.SnsUserUIConfig");
        if (list == null || list.size() == 0) {
            SnsMethodCalculate.markEndTimeMs("getSnsMediasName", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return "";
        }
        String strConcat = zNa ? "sns_user_v2_" : "sns_user_v1_";
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            q84 q84Var = (q84) it.next();
            if (strConcat.length() > 0) {
                strConcat = strConcat.concat("-");
            }
            strConcat = strConcat + q84Var.f408099d;
            i16++;
            if (i16 >= 9) {
                break;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSnsMediasName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strConcat;
    }

    public static int R() {
        SnsMethodCalculate.markStartTimeMs("getSnsResponeCount", "com.tencent.mm.plugin.sns.data.SnsUtil");
        int i16 = a3.f181960a.getSharedPreferences(a3.e(), 0).getInt("sns_respone_count", 20);
        SnsMethodCalculate.markEndTimeMs("getSnsResponeCount", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return i16;
    }

    public static int S(int i16) {
        SnsMethodCalculate.markStartTimeMs("getSnsScanImageRequestTypeType", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (i16 == 1 || i16 == 8) {
            SnsMethodCalculate.markEndTimeMs("getSnsScanImageRequestTypeType", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 5;
        }
        if (i16 == 2) {
            SnsMethodCalculate.markEndTimeMs("getSnsScanImageRequestTypeType", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 7;
        }
        if (i16 == 3) {
            SnsMethodCalculate.markEndTimeMs("getSnsScanImageRequestTypeType", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 9;
        }
        if (i16 == 4 || i16 == 5) {
            SnsMethodCalculate.markEndTimeMs("getSnsScanImageRequestTypeType", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return 6;
        }
        SnsMethodCalculate.markEndTimeMs("getSnsScanImageRequestTypeType", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return 0;
    }

    public static String T(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsSightName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "sight_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsSightName", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str + h0(q84Var), q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsSightName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static int U(String str) throws IOException {
        fo.d dVar;
        SnsMethodCalculate.markStartTimeMs("getSnsSightVideoDurationInSeconds", "com.tencent.mm.plugin.sns.data.SnsUtil");
        try {
            if (x8.K0(str)) {
                SnsMethodCalculate.markEndTimeMs("getSnsSightVideoDurationInSeconds", "com.tencent.mm.plugin.sns.data.SnsUtil");
                return 0;
            }
            m2.j("MicroMsg.SnsUtil", "getSnsSightVideoDurationInSeconds, path: %s", str);
            dVar = new fo.d();
            try {
                dVar.setDataSource(str);
                int iW1 = x8.W1(x8.O(dVar.extractMetadata(9), 0));
                try {
                    dVar.release();
                } catch (IOException unused) {
                }
                SnsMethodCalculate.markEndTimeMs("getSnsSightVideoDurationInSeconds", "com.tencent.mm.plugin.sns.data.SnsUtil");
                return iW1;
            } catch (Throwable unused2) {
                try {
                    m2.e("MicroMsg.SnsUtil", "getSnsSightVideoDurationInSeconds error: %s", str);
                    return 0;
                } finally {
                    if (dVar != null) {
                        try {
                            dVar.release();
                        } catch (IOException unused3) {
                        }
                    }
                    SnsMethodCalculate.markEndTimeMs("getSnsSightVideoDurationInSeconds", "com.tencent.mm.plugin.sns.data.SnsUtil");
                }
            }
        } catch (Throwable unused4) {
            dVar = null;
        }
    }

    public static String V(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("getSnsStringId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String strT0 = snsInfo == null ? "0" : t0(snsInfo.field_snsId);
        SnsMethodCalculate.markEndTimeMs("getSnsStringId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strT0;
    }

    public static String W(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsThumbName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "snst_" + s(q84Var.f408099d);
        SnsMethodCalculate.markEndTimeMs("getSnsThumbName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str;
    }

    public static String X(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsThumbNameWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "snst_" + s(str);
        SnsMethodCalculate.markEndTimeMs("getSnsThumbNameWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static String Y(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsTmpBig", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "sns_tmpb_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsTmpBig", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str + h0(q84Var), q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsTmpBig", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String Z(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsTmpBigWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "sns_tmpb_" + s(str);
        SnsMethodCalculate.markEndTimeMs("getSnsTmpBigWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static void a(Intent intent, int i16) {
        SnsMethodCalculate.markStartTimeMs("appendAdGetA8KeySceneExtra", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (intent != null) {
            m2.j("MicroMsg.SnsUtil", "appendAdGetA8KeySceneExtra, scene=" + i16, null);
            intent.putExtra("geta8key_scene", i16);
        }
        SnsMethodCalculate.markEndTimeMs("appendAdGetA8KeySceneExtra", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static String a0(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsTmpSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "sns_tmps_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsTmpSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str + h0(q84Var), q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsTmpSight", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String b(String str, String str2) {
        String strEncode;
        SnsMethodCalculate.markStartTimeMs("appendAdUxInfo", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            m2.e("MicroMsg.SnsUtil", "appendAdUxInfo empty:" + str + ", " + str2, null);
            SnsMethodCalculate.markEndTimeMs("appendAdUxInfo", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        try {
            strEncode = URLEncoder.encode(str2, rv.f32703b);
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsUtil", "appendAdUxInfo exp:" + e16.toString() + ", " + str2, null);
            strEncode = "";
        }
        String strD = d(str, "uxinfo", strEncode);
        m2.j("MicroMsg.SnsUtil", "appendAdUxInfo, ret=" + strD, null);
        SnsMethodCalculate.markEndTimeMs("appendAdUxInfo", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strD;
    }

    public static String b0(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsTmpSightWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "sns_tmps_" + s(str);
        SnsMethodCalculate.markEndTimeMs("getSnsTmpSightWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static void c(Intent intent, String str) {
        SnsMethodCalculate.markStartTimeMs("appendAdUxInfoForAdPay", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (intent == null) {
            m2.e("MicroMsg.SnsUtil", "appendAdUxInfoForAdPay, intent==null", null);
            SnsMethodCalculate.markEndTimeMs("appendAdUxInfoForAdPay", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return;
        }
        intent.putExtra("ad_ux_info_for_jsapi_pay", str == null ? "" : str);
        m2.j("MicroMsg.SnsUtil", "appendAdUxInfoForAdPay, uxInfo=" + str, null);
        SnsMethodCalculate.markEndTimeMs("appendAdUxInfoForAdPay", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static String c0(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsTmpThumb", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "sns_tmpt_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsTmpThumb", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str + h0(q84Var), q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsTmpThumb", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String d(String str, String str2, String str3) {
        String strSubstring;
        String strSubstring2;
        String str4;
        SnsMethodCalculate.markStartTimeMs("appendUrlParams", "com.tencent.mm.plugin.sns.data.SnsUtil");
        try {
            int iIndexOf = str.indexOf("#");
            if (iIndexOf >= 0) {
                strSubstring2 = str.substring(0, iIndexOf);
                strSubstring = str.substring(iIndexOf);
            } else {
                strSubstring = "";
                strSubstring2 = str;
            }
            if (strSubstring2.contains("?")) {
                str4 = strSubstring2 + "&" + str2 + "=" + str3;
            } else {
                str4 = strSubstring2 + "?" + str2 + "=" + str3;
            }
            String str5 = str4 + strSubstring;
            SnsMethodCalculate.markEndTimeMs("appendUrlParams", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str5;
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsUtil", "appendUrlParams exp:" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("appendUrlParams", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
    }

    public static String d0(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsTmpThumbWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "sns_tmpt_" + s(str);
        SnsMethodCalculate.markEndTimeMs("getSnsTmpThumbWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static String e(String str, String str2, String str3) throws UnsupportedEncodingException {
        SnsMethodCalculate.markStartTimeMs("appendUrlParamsWithUrlEncode", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String strEncode = "";
        try {
            boolean z16 = x8.f182599a;
            strEncode = URLEncoder.encode(str3 == null ? "" : str3, rv.f32703b);
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsUtil", "appendUrlParamsWithUrlEncode exp:" + e16.toString() + ", " + str3, null);
        }
        String strD = d(str, str2, strEncode);
        SnsMethodCalculate.markEndTimeMs("appendUrlParamsWithUrlEncode", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strD;
    }

    public static String e0(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsTmpUserWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "snsu_" + s(str);
        SnsMethodCalculate.markEndTimeMs("getSnsTmpUserWithoutEnc", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static boolean f(Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("bitmapAvailable", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (bitmap == null || bitmap.isRecycled()) {
            SnsMethodCalculate.markEndTimeMs("bitmapAvailable", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("bitmapAvailable", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return true;
    }

    public static String f0(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsUhdName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "snsuhd_" + s(q84Var.f408099d);
        SnsMethodCalculate.markEndTimeMs("getSnsUhdName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str;
    }

    public static boolean g(com.tencent.mm.memory.r rVar) {
        SnsMethodCalculate.markStartTimeMs("bitmapAvailable", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (rVar == null || rVar.e()) {
            SnsMethodCalculate.markEndTimeMs("bitmapAvailable", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("bitmapAvailable", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return true;
    }

    public static String g0(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsUserName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = "snsu_" + s(q84Var.f408099d);
        if (q84Var.D != 1) {
            SnsMethodCalculate.markEndTimeMs("getSnsUserName", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        String strA = sv0.c.a(str + h0(q84Var), q84Var.E);
        SnsMethodCalculate.markEndTimeMs("getSnsUserName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String h(long j16) {
        SnsMethodCalculate.markStartTimeMs("buildCameraEntranceSessionId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = j1.b().j() + "_" + j16;
        SnsMethodCalculate.markEndTimeMs("buildCameraEntranceSessionId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str;
    }

    public static String h0(q84 q84Var) {
        String strG;
        SnsMethodCalculate.markStartTimeMs("getUrlMd5", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (!x8.K0(q84Var.F)) {
            String str = q84Var.F;
            SnsMethodCalculate.markEndTimeMs("getUrlMd5", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return str;
        }
        try {
            strG = rj.k.g(q84Var.toByteArray());
        } catch (Exception unused) {
            strG = "";
        }
        SnsMethodCalculate.markEndTimeMs("getUrlMd5", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strG;
    }

    public static String i(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("buildSnsCopyReportData", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "<WCTimelineReportData><msgsource><cf>" + i16 + "</cf><inlenlist>" + str + "</inlenlist></msgsource></WCTimelineReportData>";
        SnsMethodCalculate.markEndTimeMs("buildSnsCopyReportData", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static boolean i0() {
        SnsMethodCalculate.markStartTimeMs("isAccessibilityEnable", "com.tencent.mm.plugin.sns.data.SnsUtil");
        AccessibilityManager accessibilityManager = (AccessibilityManager) a3.f181960a.getSystemService("accessibility");
        boolean z16 = accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
        SnsMethodCalculate.markEndTimeMs("isAccessibilityEnable", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return z16;
    }

    public static Bitmap j(String str, Bitmap bitmap) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("changeBitmapByExif", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (bitmap == null) {
            SnsMethodCalculate.markEndTimeMs("changeBitmapByExif", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return null;
        }
        SnsMethodCalculate.markStartTimeMs("getFixSnsPath", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = "";
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getFixSnsPath", "com.tencent.mm.plugin.sns.data.SnsUtil");
        } else {
            int iLastIndexOf = str.lastIndexOf("/");
            if (iLastIndexOf <= 0 || (i16 = iLastIndexOf + 1) >= str.length()) {
                SnsMethodCalculate.markEndTimeMs("getFixSnsPath", "com.tencent.mm.plugin.sns.data.SnsUtil");
                str2 = str;
            } else {
                String strSubstring = str.substring(i16);
                if (strSubstring.startsWith("snsb") || strSubstring.startsWith("sns_tmpb_")) {
                    SnsMethodCalculate.markEndTimeMs("getFixSnsPath", "com.tencent.mm.plugin.sns.data.SnsUtil");
                    str2 = str;
                } else {
                    if (strSubstring.startsWith("snst_") || strSubstring.startsWith("snsu_")) {
                        SnsMethodCalculate.markEndTimeMs("getFixSnsPath", "com.tencent.mm.plugin.sns.data.SnsUtil");
                    }
                    SnsMethodCalculate.markEndTimeMs("getFixSnsPath", "com.tencent.mm.plugin.sns.data.SnsUtil");
                    str2 = str;
                }
            }
        }
        if (x8.K0(str2)) {
            return bitmap;
        }
        int orientationInDegree = 0;
        try {
            try {
                m2.j("MicroMsg.SnsUtil", "[changes below by tomys]parsing jpg, path: %s, size: %s", str, Long.valueOf(w6.l(str)));
                Exif exifFromFile = Exif.fromFile(str);
                if (exifFromFile != null) {
                    orientationInDegree = exifFromFile.getOrientationInDegree() % v2helper.VOIP_ENC_HEIGHT_LV1;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.SnsUtil", e16, "Failed parsing JPEG file: ".concat(str2), new Object[0]);
            }
            return com.tencent.mm.sdk.platformtools.x.s0(bitmap, orientationInDegree);
        } finally {
            SnsMethodCalculate.markEndTimeMs("changeBitmapByExif", "com.tencent.mm.plugin.sns.data.SnsUtil");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean j0(com.tencent.mm.protocal.protobuf.TimeLineObject r6) {
        /*
            java.lang.String r0 = "isBiz"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.data.SnsUtil"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = r6.publicUserName
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L3b
            wq4.r50 r2 = r6.ContentObj
            int r3 = r2.f408747e
            r4 = 47
            if (r3 == r4) goto L3b
            int r3 = r6.publicBrandContactType
            r4 = 1
            if (r3 == r4) goto L3c
            r5 = 2
            if (r3 != r5) goto L20
            goto L3c
        L20:
            java.lang.String r2 = r2.f408749g
            if (r2 == 0) goto L3b
            java.lang.String r3 = "mp.weixin.qq.com"
            boolean r2 = r2.contains(r3)
            if (r2 != 0) goto L3c
            wq4.r50 r6 = r6.ContentObj
            java.lang.String r6 = r6.f408749g
            java.lang.String r2 = "support.weixin.qq.com"
            boolean r6 = r6.contains(r2)
            if (r6 == 0) goto L3b
            goto L3c
        L3b:
            r4 = 0
        L3c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.x0.j0(com.tencent.mm.protocal.protobuf.TimeLineObject):boolean");
    }

    public static boolean k(LinkedList linkedList, int i16) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("checkInTimeInteval", "com.tencent.mm.plugin.sns.data.SnsUtil");
        Iterator it = linkedList.iterator();
        do {
            z16 = false;
            if (!it.hasNext()) {
                SnsMethodCalculate.markEndTimeMs("checkInTimeInteval", "com.tencent.mm.plugin.sns.data.SnsUtil");
                return false;
            }
            Pair pair = (Pair) it.next();
            int iIntValue = ((Integer) pair.first).intValue();
            int iIntValue2 = ((Integer) pair.second).intValue();
            SnsMethodCalculate.markStartTimeMs("checkInTime", "com.tencent.mm.plugin.sns.data.SnsUtil");
            if (iIntValue >= iIntValue2) {
                if (i16 <= 1440 && i16 >= iIntValue) {
                    SnsMethodCalculate.markEndTimeMs("checkInTime", "com.tencent.mm.plugin.sns.data.SnsUtil");
                } else if (i16 >= iIntValue2 || i16 < 0) {
                    SnsMethodCalculate.markEndTimeMs("checkInTime", "com.tencent.mm.plugin.sns.data.SnsUtil");
                } else {
                    SnsMethodCalculate.markEndTimeMs("checkInTime", "com.tencent.mm.plugin.sns.data.SnsUtil");
                }
                z16 = true;
            } else if (i16 >= iIntValue2 || i16 < iIntValue) {
                SnsMethodCalculate.markEndTimeMs("checkInTime", "com.tencent.mm.plugin.sns.data.SnsUtil");
            } else {
                SnsMethodCalculate.markEndTimeMs("checkInTime", "com.tencent.mm.plugin.sns.data.SnsUtil");
                z16 = true;
            }
        } while (!z16);
        SnsMethodCalculate.markEndTimeMs("checkInTimeInteval", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return true;
    }

    public static boolean k0(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("isDisplayAppname", "com.tencent.mm.plugin.sns.data.SnsUtil");
        d8 d8Var = timeLineObject.AppInfo;
        if (d8Var != null && d8Var.f397215m != 0) {
            SnsMethodCalculate.markEndTimeMs("isDisplayAppname", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return false;
        }
        String str = timeLineObject.ContentObj.f408749g;
        if (!TextUtils.isEmpty(str) && str.contains("mp.weixin.qq.com")) {
            SnsMethodCalculate.markEndTimeMs("isDisplayAppname", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return false;
        }
        if (x8.K0(timeLineObject.publicUserName)) {
            SnsMethodCalculate.markEndTimeMs("isDisplayAppname", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return true;
        }
        boolean z16 = (d6.k() & 2) <= 0;
        SnsMethodCalculate.markEndTimeMs("isDisplayAppname", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return z16;
    }

    public static String l() {
        SnsMethodCalculate.markStartTimeMs("checkSnsPostSessionId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (x8.K0(f331599c)) {
            f331599c = h(kc.c());
        }
        String str = f331599c;
        SnsMethodCalculate.markEndTimeMs("checkSnsPostSessionId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str;
    }

    public static boolean l0(String str) {
        SnsMethodCalculate.markStartTimeMs("isHasSdcard", "com.tencent.mm.plugin.sns.data.SnsUtil");
        boolean zStartsWith = str.startsWith(vj0.b.f0());
        SnsMethodCalculate.markEndTimeMs("isHasSdcard", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return zStartsWith;
    }

    public static void m() {
        SnsMethodCalculate.markStartTimeMs("cleanSnsPostSessionId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        f331599c = "";
        SnsMethodCalculate.markEndTimeMs("cleanSnsPostSessionId", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static boolean m0(String str) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("isLongPic", "com.tencent.mm.plugin.sns.data.SnsUtil");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.sdk.platformtools.x.F(str, options);
            int i16 = options.outWidth;
            int i17 = options.outHeight;
            if (i17 >= i16 * 2 || i16 >= i17 * 2) {
                SnsMethodCalculate.markEndTimeMs("isLongPic", "com.tencent.mm.plugin.sns.data.SnsUtil");
                return true;
            }
            SnsMethodCalculate.markEndTimeMs("isLongPic", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return false;
        } catch (Exception unused) {
            m2.e("MicroMsg.SnsUtil", "get error setImageExtInfo", null);
            SnsMethodCalculate.markEndTimeMs("isLongPic", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return false;
        }
    }

    public static com.tencent.mm.memory.r n(String str) {
        com.tencent.mm.memory.r rVarC;
        SnsMethodCalculate.markStartTimeMs("decodeFileToBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
        try {
            if (!w6.k(str)) {
                SnsMethodCalculate.markEndTimeMs("decodeFileToBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
                return null;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            boolean z16 = com.tencent.mm.sdk.platformtools.x.f182570a;
            options.inSampleSize = 1;
            while (true) {
                int i16 = options.inSampleSize;
                if (i16 > 10) {
                    SnsMethodCalculate.markEndTimeMs("decodeFileToBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
                    return null;
                }
                try {
                    m2.j("MicroMsg.SnsUtil", "decodeFileToBitmap %s", Integer.valueOf(i16));
                    boolean z17 = x8.f182599a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    rVarC = ew3.a.c(str, options);
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (rVarC == null) {
                        break;
                    }
                    com.tencent.mm.plugin.sns.statistics.s.d(str, jElapsedRealtime2);
                    break;
                } catch (OutOfMemoryError unused) {
                    options.inSampleSize++;
                }
            }
            SnsMethodCalculate.markEndTimeMs("decodeFileToBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return rVarC;
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsUtil", e16, "snsdecode error", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("decodeFileToBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return null;
        }
    }

    public static boolean n0(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("isReplyComment", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (mv5Var == null || x8.K0(mv5Var.f405212o)) {
            SnsMethodCalculate.markEndTimeMs("isReplyComment", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return false;
        }
        SnsMethodCalculate.markEndTimeMs("isReplyComment", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00b9 A[Catch: Exception -> 0x013b, TryCatch #5 {Exception -> 0x013b, blocks: (B:107:0x000d, B:111:0x0017, B:113:0x001e, B:118:0x0033, B:158:0x00b9, B:160:0x00d6, B:169:0x011b, B:181:0x0134, B:182:0x0137, B:183:0x013a, B:177:0x012d, B:121:0x003f, B:123:0x0043, B:125:0x004a, B:142:0x0084, B:144:0x0090, B:146:0x0098, B:149:0x00a7, B:145:0x0092, B:128:0x0053, B:131:0x005c, B:134:0x0065, B:137:0x006f, B:140:0x0079, B:141:0x007f, B:154:0x00b0), top: B:196:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0134 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap o(java.lang.String r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.x0.o(java.lang.String):android.graphics.Bitmap");
    }

    public static boolean o0(int i16) {
        SnsMethodCalculate.markStartTimeMs("isShowSOSMenu", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 5 || i16 == 8) {
            SnsMethodCalculate.markEndTimeMs("isShowSOSMenu", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isShowSOSMenu", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return false;
    }

    public static com.tencent.mm.memory.r p(String str) {
        SnsMethodCalculate.markStartTimeMs("decodeFileToBlurThumbBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
        try {
            m2.j("MicroMsg.SnsUtil", "decodeFileToBlurThumbBitmap " + w6.k(str), null);
            if (!w6.k(str)) {
                SnsMethodCalculate.markEndTimeMs("decodeFileToBlurThumbBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
                return null;
            }
            com.tencent.mm.memory.r rVarN = n(str);
            SnsMethodCalculate.markEndTimeMs("decodeFileToBlurThumbBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return rVarN;
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsUtil", e16, "snsdecode error", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("decodeFileToBlurThumbBitmap", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return null;
        }
    }

    public static void p0(Context context, String _appUsername, String str, String str2, String str3, String str4, String str5, String str6, int i16) {
        SnsMethodCalculate.markStartTimeMs("jumpHalfWeApp", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String strC = !x8.K0(str) ? mx3.z0.c(str, String.format("gdt_vid=%s", str4), String.format("weixinadinfo=%s.%s.0.0", str3, str4)) : str;
        s6 s6Var = (s6) bv4.n0.c(s6.class);
        Integer numValueOf = Integer.valueOf(i16);
        ((j00.p) s6Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(_appUsername, "_appUsername");
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        MiniAppInfo miniAppInfo = new MiniAppInfo();
        miniAppInfo.setApp_id("");
        miniAppInfo.setPath(strC);
        miniAppInfo.setFetch_info_id("");
        miniAppInfo.setRequest_id("");
        miniAppInfo.setAppusername(_appUsername);
        byte[] bytes = "".getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        miniAppInfo.setExtra_data(new com.tencent.mm.protobuf.g(bytes, 0, bytes.length));
        miniAppInfo.setScene(numValueOf != null ? numValueOf.intValue() : 0);
        finderJumpInfo.setMini_app_info(miniAppInfo);
        y42.l0 l0Var = new y42.l0(finderJumpInfo);
        l0Var.f429623m = new j11.w0();
        l0Var.f429622l = str5;
        t2.L(t2.f429717a, context, l0Var, 0, true, null, 0.75f, 20, null);
        m2.j("MicroMsg.SnsUtil", "jumpHalfWeApp userName=" + _appUsername + ", path=" + strC + ", ver=" + str2 + ", scene=" + i16 + ", uxinfo=" + str6 + ", sceneNode=" + str5, null);
        SnsMethodCalculate.markEndTimeMs("jumpHalfWeApp", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static void q(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("enableAdListScroll", "com.tencent.mm.plugin.sns.data.SnsUtil");
        SnsAdListScrollEvent snsAdListScrollEvent = new SnsAdListScrollEvent();
        snsAdListScrollEvent.f52134g.f212341a = z16;
        snsAdListScrollEvent.e();
        SnsMethodCalculate.markEndTimeMs("enableAdListScroll", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static void q0(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i16) {
        SnsMethodCalculate.markStartTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (context == null) {
            m2.j("MicroMsg.SnsUtil", "jumpWeApp, use MMApplicationContext", null);
            context = a3.f181960a;
        }
        if (!x8.K0(str2)) {
            str2 = mx3.z0.c(str2, String.format("gdt_vid=%s", str5), String.format("weixinadinfo=%s.%s.0.0", str4, str5));
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275968l = str6;
        w0Var.f275950a = str;
        w0Var.f275956d = x8.D1(str3, 0);
        w0Var.f275960f = str2;
        w0Var.f275967k = i16;
        PersistableBundle persistableBundle = new PersistableBundle();
        w0Var.f275966j = persistableBundle;
        persistableBundle.putString("adUxInfo", str7);
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(context, w0Var);
        m2.j("MicroMsg.SnsUtil", "jumpWeApp userName=" + str + ", path=" + str2 + ", ver=" + str3 + ", scene=" + i16 + ", uxinfo=" + str7 + ", sceneNode=" + str6, null);
        SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static SpannableString r(String str, Context context, TextView textView) {
        SnsMethodCalculate.markStartTimeMs("fillOriginalLabelTitle", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("fillOriginalLabelTitle", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return null;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        float textSize = (int) textView.getTextSize();
        ((w90.e) xVar).getClass();
        SpannableString spannableString = new SpannableString(com.tencent.mm.pluginsdk.ui.span.a0.h(context, "<img src=\"original_label.png\"/>  " + str, (int) textSize, false));
        SnsMethodCalculate.markEndTimeMs("fillOriginalLabelTitle", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return spannableString;
    }

    public static void r0(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i16) {
        SnsMethodCalculate.markStartTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.data.SnsUtil");
        q0(null, str, str2, str3, str4, str5, str6, str7, i16);
        SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static String s(String str) {
        SnsMethodCalculate.markStartTimeMs("fliterPre", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("fliterPre", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return "";
        }
        int length = str.length();
        int i16 = 0;
        while (i16 < length && str.charAt(i16) == '0') {
            i16++;
        }
        String strSubstring = str.substring(i16);
        SnsMethodCalculate.markEndTimeMs("fliterPre", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strSubstring;
    }

    public static String s0(long j16) {
        SnsMethodCalculate.markStartTimeMs("longToFullString", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (j16 == 0) {
            SnsMethodCalculate.markEndTimeMs("longToFullString", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return "";
        }
        String strB = B(new BigInteger(Long.toBinaryString(j16), 2).toString());
        SnsMethodCalculate.markEndTimeMs("longToFullString", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strB;
    }

    public static String t(List list) {
        SnsMethodCalculate.markStartTimeMs("formatGestureVector", "com.tencent.mm.plugin.sns.data.SnsUtil");
        StringBuilder sb6 = new StringBuilder("");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PointF pointF = (PointF) it.next();
            sb6.append(pointF.x);
            sb6.append("_");
            sb6.append(pointF.y);
            sb6.append("|");
        }
        if (list.size() > 0) {
            sb6.deleteCharAt(sb6.length() - 1);
        }
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("formatGestureVector", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return string;
    }

    public static String t0(long j16) {
        SnsMethodCalculate.markStartTimeMs("longToString", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String strA = com.tencent.mm.sdk.platformtools.w0.a(j16);
        SnsMethodCalculate.markEndTimeMs("longToString", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strA;
    }

    public static String u(long j16) {
        SnsMethodCalculate.markStartTimeMs("formatTimeSecondToDate", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).format(new Date(j16 * 1000));
        SnsMethodCalculate.markEndTimeMs("formatTimeSecondToDate", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0419  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap u0(java.util.List r26, int r27) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.x0.u0(java.util.List, int):android.graphics.Bitmap");
    }

    public static void v(mv5 mv5Var, CharSequence charSequence, vs vsVar) {
        SnsMethodCalculate.markStartTimeMs("genCompressedComment", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (j4.f() <= 0) {
            vsVar.f160848d.f(mv5Var, charSequence);
        } else if (charSequence instanceof SpannableStringBuilder) {
            vsVar.f160848d.f(mv5Var, q2.b((SpannableStringBuilder) charSequence));
        }
        SnsMethodCalculate.markEndTimeMs("genCompressedComment", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static String v0(CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("removeClickSpanInString", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (charSequence == null) {
            SnsMethodCalculate.markEndTimeMs("removeClickSpanInString", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return "";
        }
        SpannableString spannableString = new SpannableString(charSequence);
        com.tencent.mm.pluginsdk.ui.span.b1[] b1VarArr = (com.tencent.mm.pluginsdk.ui.span.b1[]) spannableString.getSpans(0, spannableString.length(), com.tencent.mm.pluginsdk.ui.span.b1.class);
        int length = b1VarArr.length;
        for (com.tencent.mm.pluginsdk.ui.span.b1 b1Var : b1VarArr) {
            spannableString.removeSpan(b1Var);
        }
        String string = spannableString.toString();
        SnsMethodCalculate.markEndTimeMs("removeClickSpanInString", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return string;
    }

    public static String w(q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("genFeedIdBySnsComment", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (q1Var == null) {
            SnsMethodCalculate.markEndTimeMs("genFeedIdBySnsComment", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return "";
        }
        long j16 = q1Var.field_parentID;
        String strT0 = j16 == 0 ? t0(q1Var.field_snsID) : t0(j16);
        SnsMethodCalculate.markEndTimeMs("genFeedIdBySnsComment", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strT0;
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x019d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0167 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void w0(com.tencent.mm.plugin.sns.ui.vs r26, com.tencent.mm.plugin.sns.ui.pp r27, android.content.Context r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 816
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pw3.x0.w0(com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.plugin.sns.ui.pp, android.content.Context):void");
    }

    public static String x(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("getBatchDownloadKey", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = i16 + "_" + str;
        SnsMethodCalculate.markEndTimeMs("getBatchDownloadKey", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static void x0(SnsAdClick snsAdClick) {
        SnsMethodCalculate.markStartTimeMs("reportAdClick", "com.tencent.mm.plugin.sns.data.SnsUtil");
        ReportAdClickEvent reportAdClickEvent = new ReportAdClickEvent();
        reportAdClickEvent.f52027g.f214493a = snsAdClick;
        reportAdClickEvent.e();
        SnsMethodCalculate.markEndTimeMs("reportAdClick", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }

    public static String y(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("getCacheName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        String str2 = i16 + "-" + str;
        SnsMethodCalculate.markEndTimeMs("getCacheName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return str2;
    }

    public static String y0(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("safeGetSnsId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("safeGetSnsId", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return "";
        }
        String strT0 = t0(snsInfo.field_snsId);
        SnsMethodCalculate.markEndTimeMs("safeGetSnsId", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strT0;
    }

    public static String z(mv5 mv5Var, h7 h7Var) {
        String strL2;
        SnsMethodCalculate.markStartTimeMs("getCommentNickName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        d3 d3VarF0 = ((o3) h7Var).f0(mv5Var.f405204d);
        if (d3VarF0 != null) {
            strL2 = d3VarF0.l2();
        } else {
            String str = mv5Var.f405205e;
            strL2 = str != null ? str : mv5Var.f405204d;
        }
        SnsMethodCalculate.markEndTimeMs("getCommentNickName", "com.tencent.mm.plugin.sns.data.SnsUtil");
        return strL2;
    }

    public static void z0(String str, Context context) {
        SnsMethodCalculate.markStartTimeMs("saveImageToAlbum", "com.tencent.mm.plugin.sns.data.SnsUtil");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("saveImageToAlbum", "com.tencent.mm.plugin.sns.data.SnsUtil");
            return;
        }
        int iD = D(str);
        if (iD == 4) {
            String str2 = w6.i(str, false) + "_tmp";
            w6.v(w6.s(str2));
            ((nt1.z) ((qt1.u) bv4.n0.c(qt1.u.class))).Ca(w6.i(str, false), str2, 2);
            g7.a(str2, context);
        } else if (iD == 5) {
            String str3 = w6.i(str, false) + "_tmp";
            w6.v(w6.s(str3));
            try {
                com.tencent.mm.sdk.platformtools.x.z0(com.tencent.mm.graphics.e.c(w6.i(str, false)), 100, Bitmap.CompressFormat.JPEG, str3, true);
            } catch (Exception e16) {
                m2.e("MicroMsg.SnsUtil", "fail to convert image to jpeg, exception:" + e16, null);
            }
            g7.a(str3, context);
        } else {
            g7.a(str, context);
        }
        SnsMethodCalculate.markEndTimeMs("saveImageToAlbum", "com.tencent.mm.plugin.sns.data.SnsUtil");
    }
}
