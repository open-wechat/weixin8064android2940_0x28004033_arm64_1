package com.tencent.mm.plugin.component.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.Spanned;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Pattern;
import vz1.p4;

/* loaded from: classes13.dex */
public abstract class t1 {

    /* renamed from: a */
    public static final rj.j f91212a = new mn0.i(30);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [qp1.f, qp1.l] */
    /* JADX WARN: Type inference failed for: r1v3, types: [qp1.c, qp1.j] */
    /* JADX WARN: Type inference failed for: r1v4, types: [qp1.d, qp1.e] */
    /* JADX WARN: Type inference failed for: r1v5, types: [qp1.h, qp1.n] */
    /* JADX WARN: Type inference failed for: r1v6, types: [qp1.b, qp1.d, qp1.g] */
    /* JADX WARN: Type inference failed for: r1v7, types: [qp1.m] */
    public static qp1.a a(qp1.a aVar) {
        qp1.k kVar;
        if (aVar == null) {
            return null;
        }
        switch (aVar.b()) {
            case -1:
                kVar = new qp1.k();
                break;
            case 0:
            default:
                kVar = null;
                break;
            case 1:
                ?? lVar = new qp1.l();
                lVar.f338724s = ((qp1.l) aVar).f338724s;
                kVar = lVar;
                break;
            case 2:
                ?? jVar = new qp1.j();
                jVar.f338708s = ((qp1.j) aVar).f338708s;
                kVar = jVar;
                break;
            case 3:
                ?? eVar = new qp1.e();
                qp1.e eVar2 = (qp1.e) aVar;
                eVar.f338717t = eVar2.f338717t;
                eVar.f338718u = eVar2.f338718u;
                eVar.f338719v = eVar2.f338719v;
                eVar.f338720w = eVar2.f338720w;
                eVar.f338716s = eVar2.f338716s;
                eVar.f338714q = eVar2.f338714q;
                eVar.f338715r = eVar2.f338715r;
                eVar.f338721x = eVar2.f338721x;
                eVar.f338722y = eVar2.f338722y;
                eVar.f338723z = eVar2.f338723z;
                eVar.A = eVar2.A;
                eVar.B = eVar2.B;
                eVar.C = eVar2.C;
                eVar.D = eVar2.D;
                eVar.E = eVar2.E;
                kVar = eVar;
                break;
            case 4:
                ?? nVar = new qp1.n();
                qp1.n nVar2 = (qp1.n) aVar;
                nVar.f338731v = nVar2.f338731v;
                nVar.f338730u = nVar2.f338730u;
                nVar.f338728s = nVar2.f338728s;
                kVar = nVar;
                break;
            case 5:
                ?? bVar = new qp1.b();
                qp1.b bVar2 = (qp1.b) aVar;
                bVar.f338712o = bVar2.f338712o;
                bVar.f338714q = bVar2.f338714q;
                bVar.f338715r = bVar2.f338715r;
                bVar.f338725s = bVar2.f338725s;
                bVar.f338726t = bVar2.f338726t;
                bVar.f338727u = bVar2.f338727u;
                kVar = bVar;
                break;
            case 6:
                ?? mVar = new qp1.m();
                qp1.m mVar2 = (qp1.m) aVar;
                mVar.f338732s = mVar2.f338732s;
                mVar.f338733t = mVar2.f338733t;
                mVar.f338734u = mVar2.f338734u;
                kVar = mVar;
                break;
        }
        if (kVar == null) {
            return null;
        }
        qp1.d dVar = (qp1.d) aVar;
        kVar.f338713p = dVar.f338713p;
        kVar.f338714q = dVar.f338714q;
        kVar.f338715r = dVar.f338715r;
        return kVar;
    }

    public static String b(Context context, qp1.a aVar) {
        if (aVar == null) {
            return "";
        }
        int iB = aVar.b();
        if (iB == 1) {
            return ((qp1.l) aVar).f338724s;
        }
        if (iB != 3) {
            return iB == 2 ? context.getString(R.string.hj3) : iB == 6 ? context.getString(R.string.hj5) : iB == 4 ? context.getString(R.string.hj6) : iB == 5 ? context.getString(R.string.hj2, ((qp1.b) aVar).f338725s) : "";
        }
        qp1.e eVar = (qp1.e) aVar;
        return context.getString(R.string.hj4, eVar.f338716s, eVar.f338720w);
    }

    public static String c(String str, String str2) throws IOException {
        int i16;
        int i17;
        if (x8.K0(str2)) {
            str2 = p4.c() + "/" + (rj.k.g((str + System.currentTimeMillis()).getBytes()) + "_TH");
        }
        if (!w6.k(str2)) {
            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
            if (optionsJ0 == null || (i16 = optionsJ0.outWidth) <= 0 || (i17 = optionsJ0.outHeight) <= 0) {
                m2.e("MicroMsg.EditorUtil", "GetImageOptions Error,use orignal file", null);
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
            com.tencent.mm.sdk.platformtools.x.u(str, i16, i17, Bitmap.CompressFormat.JPEG, 95, str2, true);
        }
        return str2;
    }

    public static int d(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        return g(k(str));
    }

    public static int e(String str, int i16, int i17, boolean z16) {
        Spanned spannedA;
        Spanned spanned;
        if (x8.K0(str) || (spannedA = tp1.a.a(str)) == null) {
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
        Bitmap bitmapC = com.tencent.mm.plugin.fav.ui.o1.c(str, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, false);
        if (bitmapC != null) {
            return bitmapC;
        }
        if (x8.K0(str2)) {
            return null;
        }
        return com.tencent.mm.plugin.fav.ui.o1.c(str2, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, false);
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
        rj.j jVar = f91212a;
        if (((on0.f) jVar).k(str)) {
            return ((Integer) ((on0.f) jVar).get(str)).intValue();
        }
        int iG = g(str);
        ((on0.f) jVar).put(str, Integer.valueOf(iG));
        return iG;
    }

    public static String i(qp1.a aVar) {
        return aVar == null ? "" : aVar.b() == 2 ? ((qp1.j) aVar).f338715r : aVar.b() == 6 ? ((qp1.m) aVar).f338732s : "";
    }

    public static float j(long j16) {
        float f16 = j16 / 1000.0f;
        if (f16 < 1.0f) {
            f16 = 1.0f;
        }
        return Math.round(f16);
    }

    public static String k(String str) {
        if (x8.K0(str) || str.length() == 0) {
            return str;
        }
        return Pattern.compile("&amp;", 2).matcher(Pattern.compile("&gt;", 2).matcher(Pattern.compile("&lt;", 2).matcher(Pattern.compile("&nbsp;", 2).matcher(Pattern.compile("<[^>]*>", 2).matcher(Pattern.compile("</p>", 2).matcher(Pattern.compile("<p [^>]*>", 2).matcher(Pattern.compile("<hr[^>]*>", 2).matcher(Pattern.compile("</wx-todo>", 2).matcher(Pattern.compile("</wx-li>", 2).matcher(Pattern.compile("<div>", 2).matcher(Pattern.compile("<br[^>]*>", 2).matcher(str).replaceAll("\n")).replaceAll("")).replaceAll("\n")).replaceAll("\n")).replaceAll("\n")).replaceAll("")).replaceAll("")).replaceAll("")).replaceAll(" ")).replaceAll("<")).replaceAll(">")).replaceAll("&");
    }

    public static ArrayList l(String str) {
        if (x8.K0(str) || str.length() == 0) {
            return null;
        }
        String[] strArrSplit = Pattern.compile("\n", 2).matcher(Pattern.compile("<div></div>", 2).matcher(Pattern.compile("</object>", 2).matcher(Pattern.compile("<hr[^>]*>", 2).matcher(Pattern.compile("<object[^>]*>", 2).matcher(Pattern.compile("<div><object[^>]*></object></div>", 2).matcher(str).replaceAll("<object>")).replaceAll("#WNNoteNode#<ThisisNoteNodeObj>#WNNoteNode#")).replaceAll("#WNNoteNode#<ThisisNoteNodeHrObj>#WNNoteNode#")).replaceAll("")).replaceAll("")).replaceAll("").replaceAll("<br>", "<br/>").trim().split("#WNNoteNode#");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (str2.length() > 0) {
                String strReplace = str2.replace("</div>", "<div>");
                int iLastIndexOf = strReplace.endsWith("<div>") ? strReplace.lastIndexOf("<div>") : -1;
                if (iLastIndexOf > 0) {
                    strReplace = strReplace.substring(0, iLastIndexOf);
                }
                arrayList.add(strReplace.replace("<div><br/>", "<div>"));
            }
        }
        return arrayList;
    }

    public static CharSequence m(Context context, int i16) {
        if (i16 <= 0) {
            return context.getString(R.string.ccs, 0, 0);
        }
        return context.getString(R.string.ccs, Integer.valueOf(i16 / 60), Integer.valueOf(i16 % 60));
    }
}
