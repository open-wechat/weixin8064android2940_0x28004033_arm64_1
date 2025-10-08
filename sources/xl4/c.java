package xl4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Spanned;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import mn0.i;
import on0.f;
import rj.j;
import rj.k;
import vz1.p4;

/* loaded from: classes13.dex */
public abstract class c {

    /* renamed from: a */
    public static final j f424744a;

    static {
        new HashMap();
        new HashMap();
        f424744a = new i(30);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x004c  */
    /* JADX WARN: Type inference failed for: r2v0, types: [pl4.h] */
    /* JADX WARN: Type inference failed for: r2v1, types: [pl4.i, pl4.t] */
    /* JADX WARN: Type inference failed for: r2v2, types: [pl4.f, pl4.q] */
    /* JADX WARN: Type inference failed for: r2v3, types: [pl4.g, pl4.s] */
    /* JADX WARN: Type inference failed for: r2v4, types: [pl4.l, pl4.v] */
    /* JADX WARN: Type inference failed for: r2v5, types: [pl4.d, pl4.u] */
    /* JADX WARN: Type inference failed for: r2v6, types: [pl4.k] */
    /* JADX WARN: Type inference failed for: r2v7, types: [pl4.p] */
    /* JADX WARN: Type inference failed for: r2v8, types: [pl4.c, pl4.o] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static pl4.c a(pl4.c r6, ul4.e r7) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl4.c.a(pl4.c, ul4.e):pl4.c");
    }

    public static String b(Context context, pl4.c cVar) {
        if (cVar == null) {
            return "";
        }
        int iC = cVar.c();
        return iC == 1 ? ((pl4.i) cVar).f328407s : iC == 3 ? context.getString(R.string.l_q) : iC == 2 ? context.getString(R.string.l_p) : iC == 6 ? context.getString(R.string.l_r) : iC == 4 ? context.getString(R.string.l_s) : iC == 5 ? context.getString(R.string.l_o) : "";
    }

    public static String c(String origPath, String thumbFullPath) {
        int i16;
        int i17;
        String strT;
        if (x8.K0(thumbFullPath)) {
            thumbFullPath = p4.c() + "/" + (k.g((origPath + System.currentTimeMillis()).getBytes()) + "_TH");
        }
        if (!w6.k(thumbFullPath)) {
            BitmapFactory.Options optionsJ0 = x.j0(origPath);
            if (optionsJ0 == null || (i16 = optionsJ0.outWidth) <= 0 || (i17 = optionsJ0.outHeight) <= 0) {
                m2.e("MicroMsg.WNNoteUtil", "GetImageOptions Error,use orignal file", null);
                return null;
            }
            while (i16 * i17 > 2764800) {
                i16 >>= 1;
                i17 >>= 1;
            }
            if (i16 > 800) {
                i16 = 800;
            }
            if (i17 > 800) {
                i17 = 800;
            }
            if (optionsJ0.outHeight >= optionsJ0.outWidth) {
                int i18 = i17;
                i17 = i16;
                i16 = i18;
            }
            Bitmap.CompressFormat format = Bitmap.CompressFormat.JPEG;
            o.g(origPath, "origPath");
            o.g(format, "format");
            o.g(thumbFullPath, "thumbFullPath");
            if (x.u(origPath, i16, i17, format, 95, thumbFullPath, true) && (strT = x.T(origPath)) != null) {
                x.H0(strT, thumbFullPath);
            }
        }
        return thumbFullPath;
    }

    public static int d(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        return g(b.a(str));
    }

    public static int e(String str, int i16, int i17, boolean z16) {
        Spanned spannedA;
        Spanned spanned;
        if (x8.K0(str) || (spannedA = rl4.a.a(str)) == null) {
            return 0;
        }
        if (z16) {
            i17 = spannedA.length();
        }
        if (i16 < 0 || i16 > spannedA.length() || i17 < 0 || i17 > spannedA.length() || i16 > i17 || (spanned = (Spanned) spannedA.subSequence(i16, i17)) == null) {
            return 0;
        }
        return g(spanned.toString());
    }

    public static Bitmap f(String str, String str2) {
        Bitmap bitmapC = o1.c(str, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, false);
        if (bitmapC != null) {
            return bitmapC;
        }
        if (x8.K0(str2)) {
            return null;
        }
        return o1.c(str2, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, false);
    }

    public static int g(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        int i16 = 0;
        for (int i17 = 0; i17 < str.length(); i17++) {
            i16 += str.charAt(i17) <= '\u007f' ? 1 : 2;
        }
        return i16;
    }

    public static int h(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        j jVar = f424744a;
        if (((f) jVar).k(str)) {
            return ((Integer) ((f) jVar).get(str)).intValue();
        }
        int iG = g(str);
        ((f) jVar).put(str, Integer.valueOf(iG));
        return iG;
    }

    public static HashMap i(String str, String str2, boolean z16, Context context) {
        new ArrayList();
        Matcher matcher = Pattern.compile(str2).matcher(str);
        HashMap map = new HashMap();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (!x8.K0(strGroup)) {
                Matcher matcher2 = Pattern.compile("<wx-li>(.*?)</wx-li>").matcher(strGroup);
                String str3 = "";
                int i16 = 1;
                while (matcher2.find()) {
                    if (z16) {
                        str3 = str3 + context.getString(R.string.l_u) + i16 + matcher2.group(1);
                    } else {
                        str3 = str3 + context.getString(R.string.ho4) + matcher2.group(1);
                    }
                    i16++;
                }
                map.put(strGroup, str3);
            }
        }
        return map;
    }

    public static String j(pl4.c cVar) {
        return cVar == null ? "" : cVar.c() == 2 ? ((pl4.f) cVar).f328386r : cVar.c() == 6 ? ((pl4.k) cVar).f328369s : "";
    }

    public static String k(String str, Context context) {
        StringBuilder sb6 = new StringBuilder("start, html = ");
        sb6.append(str);
        sb6.append(", isAccessibilityEnable = ");
        dw4.c cVar = dw4.b.f216875a;
        sb6.append(cVar.g(true));
        m2.j("MicroMsg.WNNoteUtil", sb6.toString(), null);
        if (!x8.K0(str) && cVar.g(true)) {
            try {
                String strReplaceAll = str.replaceAll("<wn-todo checked=\"0\" >", context.getString(R.string.kdu)).replaceAll("<wn-todo checked=\"1\" >", context.getString(R.string.kdt)).replaceAll("</wn-todo>", "");
                HashMap mapI = i(strReplaceAll, "<wx-ul>(.*?)</wx-ul>", false, context);
                for (String str2 : mapI.keySet()) {
                    strReplaceAll = strReplaceAll.replaceAll("<wx-ul>" + str2 + "</wx-ul>", (String) mapI.get(str2));
                }
                HashMap mapI2 = i(strReplaceAll, "<wx-ol>(.*?)</wx-ol>", true, context);
                for (String str3 : mapI2.keySet()) {
                    strReplaceAll = strReplaceAll.replaceAll("<wx-ol>" + str3 + "</wx-ol>", (String) mapI2.get(str3));
                }
                str = strReplaceAll.replaceAll("</wx-ul>", "").replaceAll("</wx-li>", "").replaceAll("</wn-todo>", "").replaceAll("</wn-todo>", "").replaceAll("</wx-ol>", "");
            } catch (Exception e16) {
                m2.e("MicroMsg.WNNoteUtil", "e = " + e16, null);
            }
            m2.j("MicroMsg.WNNoteUtil", "end htmlStr = " + str, null);
        }
        return str;
    }
}
