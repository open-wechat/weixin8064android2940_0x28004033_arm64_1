package ud2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.style.ImageSpan;
import android.view.View;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import md2.k4;
import qb2.nc;
import wq4.oj1;
import wq4.tf1;

/* loaded from: classes3.dex */
public final class c1 {

    /* renamed from: a */
    public static final c1 f372194a = new c1();

    /* renamed from: b */
    public static final oh5.g f372195b = oh5.h.a(x0.f372383d);

    /* renamed from: c */
    public static final oh5.g f372196c = oh5.h.a(y0.f372395d);

    /* renamed from: d */
    public static final oh5.g f372197d = oh5.h.a(w0.f372372d);

    /* renamed from: e */
    public static final oh5.g f372198e = oh5.h.a(u0.f372354d);

    /* renamed from: f */
    public static final oh5.g f372199f = oh5.h.a(t0.f372352d);

    /* renamed from: g */
    public static final oh5.g f372200g = oh5.h.a(y.f372394d);

    /* renamed from: h */
    public static final oh5.g f372201h = oh5.h.a(z.f372402d);

    /* renamed from: i */
    public static final oh5.g f372202i = oh5.h.a(b0.f372182d);

    /* renamed from: j */
    public static final oh5.g f372203j = oh5.h.a(a0.f372179d);

    /* renamed from: k */
    public static final oh5.g f372204k = oh5.h.a(k0.f372297d);

    /* renamed from: l */
    public static final oh5.g f372205l;

    /* renamed from: m */
    public static final oh5.g f372206m;

    /* renamed from: n */
    public static final oh5.g f372207n;

    /* renamed from: o */
    public static final oh5.g f372208o;

    /* renamed from: p */
    public static final oh5.g f372209p;

    /* renamed from: q */
    public static final oh5.g f372210q;

    /* renamed from: r */
    public static final oh5.g f372211r;

    /* renamed from: s */
    public static final oh5.g f372212s;

    /* renamed from: t */
    public static final oh5.g f372213t;

    /* renamed from: u */
    public static final oh5.g f372214u;

    /* renamed from: v */
    public static final oh5.g f372215v;

    /* renamed from: w */
    public static final oh5.g f372216w;

    /* renamed from: x */
    public static final oh5.g f372217x;

    /* renamed from: y */
    public static final String f372218y;

    /* renamed from: z */
    public static final int[] f372219z;

    static {
        oh5.h.a(j0.f372291d);
        oh5.h.a(l0.f372302d);
        oh5.h.a(m0.f372306d);
        f372205l = oh5.h.a(q0.f372342d);
        f372206m = oh5.h.a(r0.f372347d);
        f372207n = oh5.h.a(s0.f372349d);
        f372208o = oh5.h.a(c0.f372193d);
        f372209p = oh5.h.a(d0.f372220d);
        oh5.h.a(e0.f372223d);
        f372210q = oh5.h.a(f0.f372227d);
        f372211r = oh5.h.a(g0.f372228d);
        f372212s = oh5.h.a(h0.f372238d);
        f372213t = oh5.h.a(i0.f372278d);
        f372214u = oh5.h.a(o0.f372335d);
        f372215v = oh5.h.a(n0.f372311d);
        f372216w = oh5.h.a(p0.f372337d);
        f372217x = oh5.h.a(v0.f372359d);
        f372218y = "Finder.FinderLiveSpanUtil";
        f372219z = new int[]{1, 2, 4, 5, 8, 10, 11, 12, 13, 14, 17, 15, 16, 19};
    }

    public static final int a(c1 c1Var, int i16) {
        c1Var.getClass();
        if (i16 == 17) {
            return 108;
        }
        switch (i16) {
            case 1:
                return 100;
            case 2:
                return 90;
            case 3:
                return 60;
            case 4:
                return 80;
            case 5:
                return 110;
            case 6:
                return 70;
            default:
                switch (i16) {
                    case 12:
                        return 85;
                    case 13:
                        return 109;
                    case 14:
                        return 107;
                    case 15:
                        return 79;
                    default:
                        return 0;
                }
        }
    }

    public static Drawable b(c1 c1Var, int i16, int i17, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i17 = 1;
        }
        c1Var.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setBounds(0, 0, i16, i17);
        return gradientDrawable;
    }

    public static oh5.l c(c1 c1Var, View view, Context context, String msg, LinkedList linkedList, int[] filterSpan, g2 g2Var, i2 i2Var, int i16, Integer num, Map map, int i17, Object obj) throws Resources.NotFoundException {
        g2 spanMode = (i17 & 32) != 0 ? g2.f372232g : g2Var;
        i2 sizeType = (i17 & 64) != 0 ? i2.f372284g : i2Var;
        int i18 = (i17 & 128) != 0 ? -1 : i16;
        Integer num2 = (i17 & 256) != 0 ? null : num;
        Map specialColorMode = (i17 & 512) != 0 ? new LinkedHashMap() : map;
        c1Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(filterSpan, "filterSpan");
        kotlin.jvm.internal.o.g(spanMode, "spanMode");
        kotlin.jvm.internal.o.g(sizeType, "sizeType");
        kotlin.jvm.internal.o.g(specialColorMode, "specialColorMode");
        i2 i2Var2 = sizeType;
        g2 g2Var2 = spanMode;
        List listQ = q(c1Var, linkedList, filterSpan, spanMode, sizeType, i18, view, null, context.getResources().getDimensionPixelOffset(R.dimen.bl), 0, num2, specialColorMode, km.f31538e, null);
        k4 k4Var = k4.f304092a;
        StringBuilder sb6 = new StringBuilder("userlevelTest,badgeInfos size:");
        sb6.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
        sb6.append(",spanList:");
        sb6.append(c1Var.r(linkedList));
        sb6.append(",validSpan:");
        sb6.append(((LinkedList) listQ).size());
        sb6.append(",spanMode:");
        sb6.append(g2Var2);
        sb6.append(",sizeType:");
        sb6.append(i2Var2);
        k4Var.M2("getAllBadgeSpannableString", sb6.toString());
        return new oh5.l(c1Var.p(context, msg, listQ, true), listQ);
    }

    public static ImageSpan m(c1 c1Var, List list, d1 d1Var, int i16, Object obj) {
        oj1 oj1Var;
        String string = null;
        if ((i16 & 2) != 0) {
            d1Var = null;
        }
        c1Var.getClass();
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            tf1 tf1Var = (tf1) it.next();
            if (tf1Var.getInteger(0) == 12 && tf1Var.getInteger(2) > 0) {
                String string2 = tf1Var.getString(4);
                if (!(true ^ (string2 == null || string2.length() == 0))) {
                    string2 = null;
                }
                if (string2 == null) {
                    zd2.f2 f2Var = (zd2.f2) nc.f334681a.i(zd2.f2.class);
                    if (f2Var != null && (oj1Var = f2Var.f443767g) != null) {
                        string = oj1Var.getString(0);
                    }
                } else {
                    string = string2;
                }
                h hVar = j.f372288e;
                f fVar = new f();
                int integer = tf1Var.getInteger(2);
                if (d1Var == null) {
                    d1Var = new d1(g2.f372232g, i2.f372284g);
                }
                fVar.c(integer, d1Var);
                if (string == null) {
                    string = "";
                }
                i iVar = fVar.f372226a;
                iVar.getClass();
                iVar.f372261d = string;
                fVar.e(tf1Var.getString(3));
                j jVarA = fVar.a();
                tf1Var.getInteger(0);
                return jVarA;
            }
        }
        return null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:628:0x02ac. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:901:0x0ccf  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x0ced  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.LinkedList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List q(ud2.c1 r25, java.util.List r26, int[] r27, ud2.g2 r28, ud2.i2 r29, int r30, android.view.View r31, java.util.Map r32, int r33, int r34, java.lang.Integer r35, java.util.Map r36, int r37, java.lang.Object r38) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ud2.c1.q(ud2.c1, java.util.List, int[], ud2.g2, ud2.i2, int, android.view.View, java.util.Map, int, int, java.lang.Integer, java.util.Map, int, java.lang.Object):java.util.List");
    }

    public final int d() {
        return ((Number) ((oh5.n) f372208o).getValue()).intValue();
    }

    public final int e() {
        return ((Number) ((oh5.n) f372211r).getValue()).intValue();
    }

    public final int f() {
        return ((Number) ((oh5.n) f372212s).getValue()).intValue();
    }

    public final int g() {
        return ((Number) ((oh5.n) f372215v).getValue()).intValue();
    }

    public final int h() {
        return ((Number) ((oh5.n) f372207n).getValue()).intValue();
    }

    public final int i() {
        return ((Number) ((oh5.n) f372199f).getValue()).intValue();
    }

    public final int j() {
        return ((Number) ((oh5.n) f372198e).getValue()).intValue();
    }

    public final int k() {
        return ((Number) ((oh5.n) f372195b).getValue()).intValue();
    }

    public final ImageSpan l(int i16) {
        return i16 == j() ? (ImageSpan) ((oh5.n) f372217x).getValue() : new ImageSpan(b(this, i16, 0, 2, null));
    }

    public final String n(List spanList) {
        kotlin.jvm.internal.o.g(spanList, "spanList");
        StringBuilder sb6 = new StringBuilder();
        Iterator it = spanList.iterator();
        while (it.hasNext()) {
            sb6.append(" ");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final float o(String text, float f16) {
        kotlin.jvm.internal.o.g(text, "text");
        Paint paint = new Paint();
        paint.setTextSize(f16);
        return paint.measureText(text, 0, text.length());
    }

    public final com.tencent.mm.pluginsdk.ui.span.d0 p(Context context, String msg, List spans, boolean z16) {
        int length;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(spans, "spans");
        int size = spans.size();
        StringBuilder sb6 = new StringBuilder("");
        for (int i16 = 0; i16 < size; i16++) {
            sb6.append(" ");
        }
        if (z16) {
            sb6.append(msg);
            length = 0;
        } else {
            sb6.insert(0, msg);
            length = msg.length();
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strValueOf = String.valueOf(sb6);
        ((w90.e) xVar).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strValueOf));
        for (int i17 = 0; i17 < size; i17++) {
            int i18 = length + i17;
            d0Var.b(spans.get(i17), i18, i18 + 1, 33);
        }
        return d0Var;
    }

    public final String r(LinkedList linkedList) {
        StringBuilder sb6 = new StringBuilder();
        if (linkedList != null) {
            int i16 = 0;
            for (Object obj : linkedList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                tf1 tf1Var = (tf1) obj;
                sb6.append("[" + i16 + "],type:" + tf1Var.getInteger(0) + ",level:" + tf1Var.getInteger(2) + ';');
                i16 = i17;
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
