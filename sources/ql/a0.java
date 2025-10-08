package ql;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.k0;
import com.tencent.mm.smiley.p0;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.lang.ref.WeakReference;
import java.util.Map;
import nt0.n8;
import nt0.w1;
import yt.u2;

/* loaded from: classes7.dex */
public class a0 {

    /* renamed from: d */
    public static WeakReference f337852d;

    /* renamed from: e */
    public static int f337853e;

    /* renamed from: a */
    public String f337854a = "";

    /* renamed from: b */
    public String f337855b = "";

    /* renamed from: c */
    public String f337856c = "";

    public static void a(int i16, PString pString, PString pString2, PInt pInt) {
        String str;
        if (pString.value.length() == 32 && (i16 == 47 || i16 == 1048625)) {
            return;
        }
        if (pString.value.length() >= 200) {
            boolean z16 = p0.f182848d;
            int iH = k0.f182819a.h(pString.value, 0, 200);
            String str2 = pString.value;
            while (true) {
                if (iH >= str2.length()) {
                    iH = str2.length();
                    break;
                } else if (str2.charAt(iH) != '%') {
                    break;
                } else {
                    iH++;
                }
            }
            pString.value = str2.substring(0, iH);
        }
        WeakReference weakReference = f337852d;
        TextPaint textPaint = weakReference == null ? null : (TextPaint) weakReference.get();
        if (pString.value.replace("%%", "").contains("%s") || textPaint == null) {
            pInt.value = 0;
            return;
        }
        try {
            str = String.format(pString.value, pString2.value);
        } catch (Exception unused) {
            str = pString.value;
        }
        SpannableString spannableStringKa = ((w90.e) ((x90.x) n0.c(x90.x.class))).Ka(a3.f181960a, str, false);
        int iD = f337853e;
        if (iD <= 0) {
            iD = com.tencent.mm.sdk.platformtools.j.d(a3.f181960a, 200.0f);
        }
        pString.value = TextUtils.ellipsize(spannableStringKa, textPaint, iD, TextUtils.TruncateAt.END).toString();
        pInt.value = 1;
    }

    public static boolean b(int i16, PString pString, String str, String str2) {
        if (pString.value.length() != 32 && !x8.D0(pString.value, str2)) {
            return false;
        }
        if (i16 != 47 && i16 != 1048625) {
            return false;
        }
        pString.value = str;
        return true;
    }

    public static String d(i8 i8Var, PString pString, PString pString2, PInt pInt, boolean z16) {
        String strH2 = i8Var.R2() ? i8Var.h2() : i8Var.j();
        String strE = i8Var.w2() ? com.tencent.mm.pluginsdk.ui.span.a0.e(m(i8Var.I0(), i8Var.J0(), i8Var.V0(), strH2, i8Var.getType(), a3.f181960a, pString, pString2, pInt, true, z16, i8Var.U1(), i8Var.T1())) : m(i8Var.I0(), i8Var.J0(), i8Var.V0(), com.tencent.mm.pluginsdk.ui.span.a0.e(strH2), i8Var.getType(), a3.f181960a, pString, pString2, pInt, true, z16, i8Var.U1(), i8Var.T1());
        boolean z17 = x8.f182599a;
        return strE == null ? "" : strE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(android.content.Context r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, com.tencent.mm.pointers.PString r11, com.tencent.mm.pointers.PString r12) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ql.a0.e(android.content.Context, int, java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PString):java.lang.String");
    }

    public static String g(Context context) {
        boolean z16 = (w1.o() & 128) == 0;
        long jK1 = x8.k1((Long) n8.b().q().l(65793, null), 0L);
        return !z16 ? context.getString(R.string.iwl) : jK1 == 0 ? context.getString(R.string.fdl) : x8.H1(jK1) * 1000 > 1209600000 ? context.getString(R.string.fdk, Long.valueOf((x8.H1(jK1) * 1000) / 86400000)) : "";
    }

    public static boolean j(String str) {
        String str2;
        try {
            Map mapC = da.c(str, "msg", null);
            if (mapC != null && (str2 = (String) mapC.get(".msg.appmsg.mmreadershare.itemshowtype")) != null) {
                if (str2.equals("16")) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean k(String str) {
        if (d3.Y3(str) && !w1.G()) {
            return true;
        }
        if (d3.l4(str)) {
            if (!((w1.q() & 64) != 0)) {
                return true;
            }
        }
        if (d3.m4(str)) {
            if (!((w1.o() & 128) == 0)) {
                return true;
            }
        }
        return false;
    }

    public static String l(int i16, String str, String str2, int i17, Context context) {
        String strM = m(null, i16, str, str2, i17, context, new PString(), new PString(), new PInt(), false, false, "", 0);
        boolean z16 = x8.f182599a;
        return strM == null ? "" : strM;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2725:0x1795. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:2726:0x1798. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:1810:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:2144:0x08dd  */
    /* JADX WARN: Removed duplicated region for block: B:2466:0x10a2  */
    /* JADX WARN: Removed duplicated region for block: B:2476:0x10e3  */
    /* JADX WARN: Removed duplicated region for block: B:2493:0x113e  */
    /* JADX WARN: Removed duplicated region for block: B:2503:0x117f  */
    /* JADX WARN: Removed duplicated region for block: B:2520:0x11da  */
    /* JADX WARN: Removed duplicated region for block: B:2530:0x1218  */
    /* JADX WARN: Removed duplicated region for block: B:2620:0x14fa  */
    /* JADX WARN: Removed duplicated region for block: B:2621:0x14ff  */
    /* JADX WARN: Removed duplicated region for block: B:2630:0x1516  */
    /* JADX WARN: Removed duplicated region for block: B:2631:0x1519  */
    /* JADX WARN: Removed duplicated region for block: B:2692:0x1731  */
    /* JADX WARN: Removed duplicated region for block: B:2693:0x1736  */
    /* JADX WARN: Removed duplicated region for block: B:2696:0x173d  */
    /* JADX WARN: Removed duplicated region for block: B:2697:0x173f  */
    /* JADX WARN: Removed duplicated region for block: B:2703:0x1761  */
    /* JADX WARN: Removed duplicated region for block: B:2705:0x1765  */
    /* JADX WARN: Removed duplicated region for block: B:2756:0x17fa  */
    /* JADX WARN: Removed duplicated region for block: B:2795:0x187f  */
    /* JADX WARN: Removed duplicated region for block: B:2812:0x18b7  */
    /* JADX WARN: Removed duplicated region for block: B:2845:0x1964  */
    /* JADX WARN: Removed duplicated region for block: B:3016:0x1cf0  */
    /* JADX WARN: Removed duplicated region for block: B:3017:0x1cf5  */
    /* JADX WARN: Removed duplicated region for block: B:3109:0x1ecc  */
    /* JADX WARN: Removed duplicated region for block: B:3110:0x1ecf  */
    /* JADX WARN: Removed duplicated region for block: B:3113:0x1ee9  */
    /* JADX WARN: Removed duplicated region for block: B:3114:0x1eee  */
    /* JADX WARN: Removed duplicated region for block: B:3123:0x1f05  */
    /* JADX WARN: Removed duplicated region for block: B:3124:0x1f07  */
    /* JADX WARN: Removed duplicated region for block: B:3202:0x20e3  */
    /* JADX WARN: Removed duplicated region for block: B:3341:0x243a  */
    /* JADX WARN: Removed duplicated region for block: B:3345:0x2463  */
    /* JADX WARN: Removed duplicated region for block: B:3348:0x246b  */
    /* JADX WARN: Removed duplicated region for block: B:3364:0x24db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m(java.lang.String r35, int r36, java.lang.String r37, java.lang.String r38, int r39, android.content.Context r40, com.tencent.mm.pointers.PString r41, com.tencent.mm.pointers.PString r42, com.tencent.mm.pointers.PInt r43, boolean r44, boolean r45, java.lang.String r46, int r47) throws android.content.res.Resources.NotFoundException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 10260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ql.a0.m(java.lang.String, int, java.lang.String, java.lang.String, int, android.content.Context, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PInt, boolean, boolean, java.lang.String, int):java.lang.String");
    }

    public static String n(String str, String str2, String str3) {
        int iIndexOf;
        if (x8.K0(str) || x8.K0(str2) || x8.K0(str3) || (iIndexOf = str.indexOf(str2)) < 0) {
            return str;
        }
        return str.substring(0, iIndexOf) + str3 + str.substring(iIndexOf + str2.length());
    }

    public static void o(TextPaint textPaint) {
        WeakReference weakReference = f337852d;
        if (weakReference == null || weakReference.get() == null) {
            f337852d = new WeakReference(textPaint);
        }
    }

    public final String c(String str, int i16) {
        if (str == null) {
            return "";
        }
        if (str.length() < i16) {
            return str;
        }
        return str.substring(0, i16) + "...";
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String f(android.content.Context r6, java.lang.String r7, java.lang.String r8, int r9, com.tencent.mm.storage.i8 r10) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ql.a0.f(android.content.Context, java.lang.String, java.lang.String, int, com.tencent.mm.storage.i8):java.lang.String");
    }

    public void h(Context context, i8 i8Var, String str, int i16, int i17, int i18, boolean z16, boolean z17) {
        String quantityString;
        if (z17) {
            int[] iArr = {Math.max(1, i16 >= 0 ? i16 : ho.l.c()), Math.max(1, i18 >= 0 ? i18 : ho.l.b())};
            quantityString = context.getResources().getQuantityString(R.plurals.t, iArr[0], f(context, null, str, 0, null), Integer.valueOf(iArr[1]));
        } else {
            int[] iArr2 = {Math.max(1, i16 >= 0 ? i16 : ho.l.c()), Math.max(1, i17 >= 0 ? i17 : ho.l.b())};
            Resources resources = context.getResources();
            int i19 = iArr2[0];
            quantityString = resources.getQuantityString(R.plurals.z, i19, Integer.valueOf(i19), Integer.valueOf(iArr2[1]));
        }
        if (w1.b()) {
            if (i8Var != null ? i8Var.v2(w1.s()) : false) {
                quantityString = context.getString(R.string.gq2) + quantityString;
            } else {
                int iA = ho.l.a(i8Var != null ? i8Var.V0() : null);
                if (i8Var != null && i8Var.u2()) {
                    int i26 = iA % TPMediaCodecProfileLevel.HEVCMainTierLevel62;
                    if (i26 >= 4096 || i26 <= 0) {
                        quantityString = context.getString(R.string.gq1) + quantityString;
                    } else {
                        quantityString = context.getString(R.string.gq2) + quantityString;
                    }
                } else if (iA > 0) {
                    quantityString = context.getString(R.string.gq2) + quantityString;
                }
            }
        } else {
            if (ho.l.a(i8Var != null ? i8Var.V0() : null) > 0) {
                quantityString = context.getString(R.string.gq2) + quantityString;
            }
        }
        this.f337854a = quantityString;
        this.f337855b = context.getString(R.string.g1j);
        this.f337856c = z16 ? null : context.getString(R.string.hbp);
    }

    public final boolean i(String str, i8 i8Var) {
        if (i8Var != null && i8Var.y0() != -1) {
            ((xt.o) ((u2) n0.c(u2.class))).getClass();
            if (bu0.z.f(str)) {
                return true;
            }
        }
        return false;
    }
}
