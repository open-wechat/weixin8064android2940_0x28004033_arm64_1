package es2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.q1;
import com.tencent.mm.smiley.s1;
import com.tencent.mm.smiley.w1;
import com.tencent.mm.storage.d3;
import gl.c3;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.f0;
import lt4.i0;
import r53.i3;
import rg0.j1;

/* loaded from: classes9.dex */
public abstract class n {

    /* renamed from: a */
    public static final HashMap f223678a = new HashMap();

    /* renamed from: b */
    public static final String[] f223679b = {"wxid_", "wx_", "gh_"};

    public static final String a(String str) {
        if (str == null) {
            return null;
        }
        String content = str.trim();
        ((nt1.b) ((qt1.r) n0.c(qt1.r.class))).getClass();
        w1.ga().getClass();
        s1 s1VarA = s1.a();
        s1VarA.getClass();
        kotlin.jvm.internal.o.g(content, "content");
        int length = content.length();
        StringBuilder sb6 = new StringBuilder();
        f0 f0Var = new f0();
        s1VarA.f182903k.b(content, 0, length, new q1(sb6, content, f0Var, "\u2000"));
        int i16 = f0Var.f292775d;
        if (i16 < length) {
            sb6.append((CharSequence) content, i16, length);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return s.c(string);
    }

    public static int b(int[] iArr, int i16, int i17) {
        if (i16 == i17) {
            return 0;
        }
        return (i16 >= iArr.length ? Integer.MAX_VALUE : iArr[i16]) - (i17 < iArr.length ? iArr[i17] : Integer.MAX_VALUE);
    }

    public static List c() {
        LinkedList linkedList = new LinkedList();
        if (((d0) ((z) n0.c(z.class))).f129185f != null) {
            i0 i0Var = c3.f248663n;
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            LinkedList linkedList4 = new LinkedList();
            linkedList2.add(c3.f248666q);
            lt4.i iVarD = c3.f248664o.i(131075).d(c3.f248665p.i(38));
            linkedList3.add(c3.f248667r.u());
            lt4.d0 d0VarG = c3.f248663n.g(linkedList2);
            d0VarG.f300465d = iVarD;
            d0VarG.d(linkedList3);
            d0VarG.b(linkedList4);
            Iterator it = ((ArrayList) d0VarG.a().k(((d0) ((z) n0.c(z.class))).f129185f.l(), c3.class)).iterator();
            while (it.hasNext()) {
                linkedList.add(((c3) it.next()).y0());
            }
        } else {
            m2.s("MicroMsg.FTS.FTSApiLogic", "ftsIndexDB is null, use contactStg instead", null);
            Cursor cursorR = ((u1) ((i3) j1.s(i3.class))).fa().r();
            while (cursorR.moveToNext()) {
                d3 d3Var = new d3();
                d3Var.convertFrom(cursorR);
                linkedList.add(d3Var.h1());
            }
            cursorR.close();
        }
        return linkedList;
    }

    public static String d(String str) {
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null) {
            return str;
        }
        if (!x8.K0(d3VarN.F0())) {
            return d3VarN.F0();
        }
        if (!x8.K0(d3VarN.S0())) {
            return d3VarN.k2();
        }
        if (d3.E4(d3VarN.h1())) {
            String strO0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().O0(str);
            if (!x8.K0(strO0)) {
                return strO0;
            }
        }
        return d3VarN.h1();
    }

    public static String e(String str) {
        d3 d3VarN;
        return (d3.E4(str) || (d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true)) == null) ? str : !x8.K0(d3VarN.G0()) ? d3VarN.G0() : !x8.K0(d3VarN.Z0()) ? d3VarN.Z0() : !x8.K0(d3VarN.y0()) ? d3VarN.y0() : str;
    }

    public static String f(String str, String str2) {
        if (str2 != null && str2.length() > 0) {
            return str2;
        }
        for (String str3 : f223679b) {
            if (str.startsWith(str3)) {
                return null;
            }
        }
        if (str.indexOf(64) >= 0) {
            return null;
        }
        return str;
    }

    public static long g(int i16) {
        return h(System.currentTimeMillis() + "_" + j1.b().j() + "_" + i16);
    }

    public static long h(String str) {
        try {
            char[] charArray = "0123456789ABCDEF".toCharArray();
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            char[] cArr = new char[bArrDigest.length * 2];
            for (int i16 = 0; i16 < bArrDigest.length; i16++) {
                int i17 = bArrDigest[i16] & 255;
                int i18 = i16 * 2;
                cArr[i18] = charArray[i17 >>> 4];
                cArr[i18 + 1] = charArray[i17 & 15];
            }
            return new BigInteger(new String(cArr), 16).longValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.FTSApiLogic", e16, "getMd5UInt", new Object[0]);
            return 0L;
        }
    }

    public static String i(String str, boolean z16) {
        if (str == null) {
            return null;
        }
        String lowerCase = a(str).toLowerCase();
        ArrayList arrayList = new ArrayList();
        boolean z17 = false;
        for (int i16 = 0; i16 < lowerCase.length(); i16++) {
            char cCharAt = lowerCase.charAt(i16);
            if (s.a(cCharAt)) {
                String[] strArr = (String[]) s.f223703l.get(String.valueOf(cCharAt));
                if (strArr == null || strArr.length <= 0 || strArr[0].length() < 1) {
                    arrayList.add("\u2001");
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (int i17 = 0; i17 < strArr.length; i17++) {
                        String strSubstring = z16 ? strArr[i17].substring(0, 1) : strArr[i17];
                        if (!arrayList2.contains(strSubstring)) {
                            arrayList2.add(strSubstring);
                        }
                    }
                    arrayList.add(x8.c1(arrayList2, "\u200f"));
                    z17 = true;
                }
            } else {
                arrayList.add("\u2001");
            }
        }
        if (z17) {
            return x8.c1(arrayList, "\u200d");
        }
        return null;
    }

    public static String j(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = a(str).replace("\u2000", "\u007f");
        String upperCase = strReplace.toUpperCase();
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < upperCase.length() && i16 < strReplace.length(); i16++) {
            char cCharAt = upperCase.charAt(i16);
            char cCharAt2 = strReplace.charAt(i16);
            boolean z16 = true;
            if (s.a(cCharAt)) {
                String[] strArr = (String[]) s.f223703l.get(String.valueOf(cCharAt));
                if (strArr == null || strArr.length <= 0 || strArr[0].length() < 1) {
                    if ((cCharAt2 < 'A' || cCharAt2 > 'Z') && ((cCharAt2 < 'a' || cCharAt2 > 'z') && (cCharAt2 < '0' || cCharAt2 > '9'))) {
                        z16 = false;
                    }
                    if (z16) {
                        arrayList.add(cCharAt2 + "");
                    } else {
                        arrayList.add("");
                    }
                } else {
                    arrayList.add(strArr[0].toUpperCase());
                }
            } else {
                if ((cCharAt2 < 'A' || cCharAt2 > 'Z') && ((cCharAt2 < 'a' || cCharAt2 > 'z') && (cCharAt2 < '0' || cCharAt2 > '9'))) {
                    z16 = false;
                }
                if (z16) {
                    arrayList.add(cCharAt2 + "");
                } else {
                    arrayList.add("");
                }
            }
        }
        return x8.c1(arrayList, "").toUpperCase(Locale.getDefault());
    }

    public static String k(int i16) {
        return p.c(h(System.currentTimeMillis() + "_" + j1.b().j() + "_" + i16));
    }

    public static String l(int[] iArr) {
        StringBuilder sb6 = new StringBuilder(32);
        sb6.append('(');
        for (int i16 : iArr) {
            sb6.append(i16);
            sb6.append(',');
        }
        sb6.setCharAt(sb6.length() - 1, ')');
        return sb6.toString();
    }

    public static boolean m(String str) {
        return str != null && str.length() < 20 && str.matches("^[0-9]+$");
    }

    public static boolean n(String str) {
        return str != null && str.length() < 20 && str.matches("^[A-Za-z][A-Za-z0-9\\-_]+$");
    }

    public static final String o(String str) {
        if (str != null) {
            return str.replace('*', ' ').trim();
        }
        return null;
    }

    public static void p(Context context, String str, Intent intent) throws ClassNotFoundException {
        if (intent == null) {
            try {
                intent = new Intent();
            } catch (Exception e16) {
                m2.e("MicroMsg.FTS.FTSApiLogic", "Class Not Found when startActivity %s", e16);
                return;
            }
        }
        if (str.startsWith(".")) {
            str = "com.tencent.mm.plugin.fts".concat(str);
        }
        intent.setClassName(a3.f181961b, str);
        Class.forName(str, false, context.getClassLoader());
        if (context instanceof Activity) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/fts/api/FTSApiLogic", "startFTSActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/fts/api/FTSApiLogic", "startFTSActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        intent.addFlags(268435456);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/fts/api/FTSApiLogic", "startFTSActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/fts/api/FTSApiLogic", "startFTSActivity", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
