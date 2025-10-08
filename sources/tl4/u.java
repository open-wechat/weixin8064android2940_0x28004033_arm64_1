package tl4;

import android.content.Context;
import android.text.Spanned;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import vz1.p4;

/* loaded from: classes13.dex */
public abstract class u {

    /* renamed from: a */
    public static String f365719a;

    /* renamed from: b */
    public static ArrayList f365720b;

    public static void a() {
        ArrayList arrayList = f365720b;
        if (arrayList != null) {
            arrayList.clear();
        }
        f365719a = "";
        p4.f387424b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList b() {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = tl4.u.f365720b
            if (r1 != 0) goto La
            return r0
        La:
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L70
            java.lang.Object r2 = r1.next()
            pl4.c r2 = (pl4.c) r2
            r3 = 0
            pl4.c r2 = xl4.c.a(r2, r3)
            r3 = 0
            if (r2 != 0) goto L23
            goto L6a
        L23:
            int r4 = r2.c()
            r5 = 2
            r6 = 6
            if (r4 == r5) goto L33
            if (r4 == r6) goto L33
            r7 = 4
            if (r4 == r7) goto L33
            r7 = 5
            if (r4 != r7) goto L51
        L33:
            int r7 = r2.c()
            if (r7 != r5) goto L3f
            r7 = r2
            pl4.f r7 = (pl4.f) r7
            java.lang.String r7 = r7.f328389s
            goto L44
        L3f:
            r7 = r2
            pl4.o r7 = (pl4.o) r7
            java.lang.String r7 = r7.f328386r
        L44:
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r8 != 0) goto L53
            boolean r7 = com.tencent.mm.vfs.w6.k(r7)
            if (r7 != 0) goto L51
            goto L53
        L51:
            r7 = 1
            goto L54
        L53:
            r7 = r3
        L54:
            if (r4 == r5) goto L58
            if (r4 != r6) goto L69
        L58:
            java.lang.String r4 = xl4.c.j(r2)
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r5 != 0) goto L6a
            boolean r4 = com.tencent.mm.vfs.w6.k(r4)
            if (r4 != 0) goto L69
            goto L6a
        L69:
            r3 = r7
        L6a:
            if (r3 == 0) goto Le
            r0.add(r2)
            goto Le
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tl4.u.b():java.util.ArrayList");
    }

    public static int c(Context context) {
        String strB;
        boolean zJ0 = x8.J0(com.tencent.mm.sdk.platformtools.b0.a());
        ArrayList arrayList = f365720b;
        boolean z16 = arrayList == null || arrayList.size() <= 0;
        if (zJ0 && z16) {
            return 1;
        }
        if (!zJ0 && z16) {
            return 2;
        }
        if (zJ0 && !z16) {
            return 3;
        }
        try {
            CharSequence charSequenceA = com.tencent.mm.sdk.platformtools.b0.a();
            strB = charSequenceA instanceof Spanned ? rl4.c.b((Spanned) charSequenceA) : charSequenceA.toString();
        } catch (Exception e16) {
            m2.e("WNNoteClipboardManager", "get clipboard data error : ", e16);
            strB = "";
        }
        return strB.equals(f365719a) ? 3 : 2;
    }

    public static boolean d(Context context) {
        return com.tencent.mm.sdk.platformtools.b0.b(context).length() >= 16384 || xl4.c.h(com.tencent.mm.sdk.platformtools.b0.b(context).toString()) >= 16384;
    }

    public static void e(Context context, ArrayList arrayList) {
        ArrayList arrayList2 = f365720b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        f365720b = arrayList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = f365720b;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                pl4.c cVar = (pl4.c) it.next();
                rj.j jVar = xl4.c.f424744a;
                String str = cVar == null ? "" : cVar.c() == 2 ? ((pl4.f) cVar).f328389s : ((pl4.o) cVar).f328386r;
                if (!x8.K0(str)) {
                    hashSet.add(str);
                }
                String strJ = xl4.c.j(cVar);
                if (!x8.K0(strJ)) {
                    hashSet.add(strJ);
                }
            }
        }
        p4.f387424b = hashSet;
        StringBuilder sb6 = new StringBuilder("");
        if (f365720b != null) {
            for (int i16 = 0; i16 < f365720b.size(); i16++) {
                if (i16 != f365720b.size() - 1) {
                    sb6.append(xl4.c.b(context, (pl4.c) f365720b.get(i16)));
                    sb6.append("<br/>");
                } else {
                    sb6.append(xl4.c.b(context, (pl4.c) f365720b.get(i16)));
                }
            }
        }
        String string = sb6.toString();
        rj.j jVar2 = xl4.c.f424744a;
        String strReplaceAll = Pattern.compile("wa-mark", 2).matcher(Pattern.compile("wa-b>", 2).matcher(Pattern.compile("<[/]?w(x|n)-[^>]*>", 2).matcher(Pattern.compile("</wn-todo>", 2).matcher(Pattern.compile("</wx-li>", 2).matcher(Pattern.compile("wx-mark", 2).matcher(Pattern.compile("wx-b>", 2).matcher(string).replaceAll("wa-b>")).replaceAll("wa-mark")).replaceAll("<br/>")).replaceAll("<br/>")).replaceAll("")).replaceAll("wx-b>")).replaceAll("wx-mark");
        f365719a = strReplaceAll;
        com.tencent.mm.sdk.platformtools.b0.e(rl4.a.a(strReplaceAll));
    }
}
