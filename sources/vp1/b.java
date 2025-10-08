package vp1;

import android.content.Context;
import android.text.Spanned;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import vz1.p4;

/* loaded from: classes13.dex */
public abstract class b {

    /* renamed from: a */
    public static String f385308a;

    /* renamed from: b */
    public static ArrayList f385309b;

    public static void a() {
        ArrayList arrayList = f385309b;
        if (arrayList != null) {
            arrayList.clear();
        }
        f385308a = "";
        p4.f387424b = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList b() {
        /*
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = vp1.b.f385309b
            if (r1 != 0) goto La
            return r0
        La:
            java.util.Iterator r1 = r1.iterator()
        Le:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r1.next()
            qp1.a r2 = (qp1.a) r2
            qp1.a r2 = com.tencent.mm.plugin.component.editor.t1.a(r2)
            r3 = 0
            if (r2 != 0) goto L22
            goto L69
        L22:
            int r4 = r2.b()
            r5 = 2
            r6 = 6
            if (r4 == r5) goto L32
            if (r4 == r6) goto L32
            r7 = 4
            if (r4 == r7) goto L32
            r7 = 5
            if (r4 != r7) goto L50
        L32:
            int r7 = r2.b()
            if (r7 != r5) goto L3e
            r7 = r2
            qp1.j r7 = (qp1.j) r7
            java.lang.String r7 = r7.f338708s
            goto L43
        L3e:
            r7 = r2
            qp1.d r7 = (qp1.d) r7
            java.lang.String r7 = r7.f338715r
        L43:
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r8 != 0) goto L52
            boolean r7 = com.tencent.mm.vfs.w6.k(r7)
            if (r7 != 0) goto L50
            goto L52
        L50:
            r7 = 1
            goto L53
        L52:
            r7 = r3
        L53:
            if (r4 == r5) goto L57
            if (r4 != r6) goto L68
        L57:
            java.lang.String r4 = com.tencent.mm.plugin.component.editor.t1.i(r2)
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r5 != 0) goto L69
            boolean r4 = com.tencent.mm.vfs.w6.k(r4)
            if (r4 != 0) goto L68
            goto L69
        L68:
            r3 = r7
        L69:
            if (r3 == 0) goto Le
            r0.add(r2)
            goto Le
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vp1.b.b():java.util.ArrayList");
    }

    public static int c(Context context) {
        String strA;
        boolean zJ0 = x8.J0(b0.a());
        ArrayList arrayList = f385309b;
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
            CharSequence charSequenceA = b0.a();
            strA = charSequenceA instanceof Spanned ? tp1.c.a((Spanned) charSequenceA) : charSequenceA.toString();
        } catch (Exception e16) {
            m2.e("EditorClipboardManager", "get clipboard data error : ", e16);
            strA = "";
        }
        return strA.equals(f385308a) ? 3 : 2;
    }

    public static boolean d(Context context) {
        return b0.b(context).length() >= 16384 || t1.h(b0.b(context).toString()) >= 16384;
    }

    public static void e(Context context, ArrayList arrayList) {
        ArrayList arrayList2 = f385309b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        f385309b = arrayList;
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = f385309b;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                qp1.a aVar = (qp1.a) it.next();
                rj.j jVar = t1.f91212a;
                String str = aVar == null ? "" : aVar.b() == 2 ? ((qp1.j) aVar).f338708s : ((qp1.d) aVar).f338715r;
                if (!x8.K0(str)) {
                    hashSet.add(str);
                }
                String strI = t1.i(aVar);
                if (!x8.K0(strI)) {
                    hashSet.add(strI);
                }
            }
        }
        p4.f387424b = hashSet;
        StringBuilder sb6 = new StringBuilder("");
        if (f385309b != null) {
            for (int i16 = 0; i16 < f385309b.size(); i16++) {
                if (i16 != f385309b.size() - 1) {
                    sb6.append(t1.b(context, (qp1.a) f385309b.get(i16)));
                    sb6.append("<br/>");
                } else {
                    sb6.append(t1.b(context, (qp1.a) f385309b.get(i16)));
                }
            }
        }
        String string = sb6.toString();
        rj.j jVar2 = t1.f91212a;
        String strReplaceAll = Pattern.compile("wa-b>", 2).matcher(Pattern.compile("<[/]?w(x|n)-[^>]*>", 2).matcher(Pattern.compile("</wn-todo>", 2).matcher(Pattern.compile("</wx-li>", 2).matcher(Pattern.compile("wx-b>", 2).matcher(string).replaceAll("wa-b>")).replaceAll("<br/>")).replaceAll("<br/>")).replaceAll("")).replaceAll("wx-b>");
        f385308a = strReplaceAll;
        b0.e(tp1.a.a(strReplaceAll));
    }
}
