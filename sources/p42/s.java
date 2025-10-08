package p42;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Size;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.ka4;
import wq4.kr2;
import wq4.nd2;
import wq4.o30;
import wq4.pn;
import wq4.po3;
import wq4.ql5;
import wq4.to3;
import wq4.va5;
import wq4.vc5;
import wq4.wc5;
import wq4.wo3;
import wq4.zc5;
import wq4.zj3;

/* loaded from: classes9.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f324339a = new s();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f324340b = oh5.h.a(o.f324319d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f324341c = oh5.h.a(n.f324303d);

    /* renamed from: d, reason: collision with root package name */
    public static final u2 f324342d;

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f324343e;

    static {
        m2.j("RenderNodeExt", "initMemoryTrim", null);
        rh.i.f345935c.c(new m());
        f324342d = new u2(5);
        f324343e = oh5.h.a(p.f324323d);
    }

    public static final void a(s sVar, String str) {
        sVar.getClass();
        try {
            u2 u2Var = f324342d;
            int size = u2Var.size();
            if (size > 0) {
                u2Var.c(-1);
                m2.j("RenderNodeExt", str + " memoryTrim cacheSize=" + size, null);
            }
        } catch (Exception e16) {
            j42.c.a(e16, "RenderNodeExt-memoryTrim");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Size d(p42.s r1, wq4.zc5 r2, android.content.Context r3, p42.t r4, float r5, int r6, java.lang.Object r7) {
        /*
            r6 = r6 & 4
            if (r6 == 0) goto L8
            int r5 = com.tencent.mm.plugin.finder.extension.reddot.render.RenderView.G
            r5 = 1107296256(0x42000000, float:32.0)
        L8:
            r1.getClass()
            java.lang.String r1 = "context"
            kotlin.jvm.internal.o.g(r3, r1)
            java.lang.String r1 = "renderNodeType"
            kotlin.jvm.internal.o.g(r4, r1)
            r1 = 0
            if (r2 == 0) goto Lb8
            int r4 = r4.ordinal()
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L42
            if (r4 == r6) goto L37
            r0 = 2
            if (r4 != r0) goto L31
            wq4.xc5 r4 = r2.f415926e
            if (r4 == 0) goto L4d
            wq4.p50 r4 = r4.f414209f
            if (r4 == 0) goto L4d
            wq4.po3 r4 = r4.f407095e
            goto L4e
        L31:
            oh5.j r1 = new oh5.j
            r1.<init>()
            throw r1
        L37:
            wq4.xc5 r4 = r2.f415926e
            if (r4 == 0) goto L4d
            wq4.p50 r4 = r4.f414208e
            if (r4 == 0) goto L4d
            wq4.po3 r4 = r4.f407095e
            goto L4e
        L42:
            wq4.xc5 r4 = r2.f415926e
            if (r4 == 0) goto L4d
            wq4.p50 r4 = r4.f414207d
            if (r4 == 0) goto L4d
            wq4.po3 r4 = r4.f407095e
            goto L4e
        L4d:
            r4 = r7
        L4e:
            if (r4 == 0) goto L57
            wq4.wo3 r0 = r4.f407544e
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.f413578d
            goto L58
        L57:
            r0 = r7
        L58:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 == 0) goto L7a
            dl2.c0 r0 = dl2.c0.f214813a
            if (r4 == 0) goto L66
            java.lang.String r4 = r4.f407543d
            if (r4 != 0) goto L68
        L66:
            java.lang.String r4 = ""
        L68:
            wq4.nd2 r4 = r0.a(r4)
            if (r4 == 0) goto L72
            java.lang.String r7 = r4.getString(r6)
        L72:
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r7)
            if (r4 != 0) goto L79
            goto L7a
        L79:
            r6 = r1
        L7a:
            if (r6 == 0) goto Lb2
            p42.s r1 = p42.s.f324339a
            wq4.vc5 r2 = r2.f415927f
            android.util.Size r1 = r1.g(r2, r3, r5)
            int r2 = r1.getWidth()
            if (r2 <= 0) goto L91
            int r2 = r1.getHeight()
            if (r2 <= 0) goto L91
            goto Lbe
        L91:
            android.util.Size r1 = new android.util.Size
            oh5.g r2 = p42.s.f324341c
            r3 = r2
            oh5.n r3 = (oh5.n) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r1.<init>(r3, r2)
            goto Lbe
        Lb2:
            android.util.Size r2 = new android.util.Size
            r2.<init>(r1, r1)
            goto Lbd
        Lb8:
            android.util.Size r2 = new android.util.Size
            r2.<init>(r1, r1)
        Lbd:
            r1 = r2
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.s.d(p42.s, wq4.zc5, android.content.Context, p42.t, float, int, java.lang.Object):android.util.Size");
    }

    public static int k(s sVar, zc5 zc5Var, Context context, float f16, int i16, Object obj) {
        o30 o30Var;
        if ((i16 & 1) != 0) {
            context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
        }
        if ((i16 & 2) != 0) {
            int i17 = RenderView.G;
            f16 = 14.0f;
        }
        sVar.getClass();
        kotlin.jvm.internal.o.g(zc5Var, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        vc5 vc5Var = zc5Var.f415927f;
        float f17 = (vc5Var == null || (o30Var = vc5Var.f412407d) == null) ? 0.0f : o30Var.f406216d;
        if (f17 > 0.0f) {
            f16 = f17;
        }
        float fQ = is4.a.q(context);
        if (fQ > 1.4f) {
            fQ = 1.4f;
        }
        return wi0.h.a(context, f16 * fQ);
    }

    public final boolean b(List list, String tag, int i16, zj3 zj3Var) {
        Object obj;
        Object next;
        Object next2;
        zc5 zc5Var;
        vc5 vc5Var;
        o30 o30Var;
        zc5 zc5Var2;
        vc5 vc5Var2;
        o30 o30Var2;
        ql5 ql5Var;
        ql5 ql5Var2;
        ka4 ka4Var;
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            ((o0) it.next()).f324322c = null;
        }
        boolean z16 = false;
        if (((zj3Var == null || (ka4Var = zj3Var.f416062d) == null) ? null : ka4Var.f403001d) == null) {
            return false;
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            o0 o0Var = (o0) it5.next();
            if (o0Var.f324320a == 1) {
                ka4 ka4Var2 = zj3Var.f416062d;
                int i17 = (ka4Var2 == null || (ql5Var2 = ka4Var2.f403001d) == null) ? -1 : ql5Var2.f408384d;
                int i18 = (ka4Var2 == null || (ql5Var = ka4Var2.f403001d) == null) ? -1 : ql5Var.f408385e;
                ArrayList arrayList = o0Var.f324321b;
                v vVar = (v) ph5.n0.X(arrayList);
                int i19 = vVar != null ? vVar.f324350b : -1;
                v vVar2 = (v) ph5.n0.i0(arrayList);
                int i26 = vVar2 != null ? vVar2.f324350b : -1;
                if ((i19 < 0 || i19 > i26) ? z16 : true) {
                    if ((i17 >= 0 && i17 <= i18) && i17 >= i19 && i18 <= i26) {
                        Iterator it6 = arrayList.iterator();
                        while (true) {
                            if (!it6.hasNext()) {
                                next = obj;
                                break;
                            }
                            next = it6.next();
                            if (((v) next).f324350b == i17) {
                                break;
                            }
                        }
                        v vVar3 = (v) next;
                        int i27 = (vVar3 == null || (zc5Var2 = vVar3.f324349a) == null || (vc5Var2 = zc5Var2.f415927f) == null || (o30Var2 = vc5Var2.f412407d) == null) ? 0 : o30Var2.f406218f;
                        if (i17 <= i18) {
                            int i28 = i17;
                            while (true) {
                                Iterator it7 = arrayList.iterator();
                                while (true) {
                                    if (!it7.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it7.next();
                                    if (((v) next2).f324350b == i28) {
                                        break;
                                    }
                                }
                                v vVar4 = (v) next2;
                                int i29 = (vVar4 == null || (zc5Var = vVar4.f324349a) == null || (vc5Var = zc5Var.f415927f) == null || (o30Var = vc5Var.f412407d) == null) ? 0 : o30Var.f406218f;
                                if (i27 == i29) {
                                    if (i28 == i18) {
                                        break;
                                    }
                                    i28++;
                                } else {
                                    m2.j(tag, list.hashCode() + " source:" + i16 + " attachGlobalAttrs fail, node " + i28 + " line is " + i29 + ", diff with last line " + i27, null);
                                    return false;
                                }
                            }
                        }
                        o0Var.f324322c = zj3Var;
                        m2.j(tag, list.hashCode() + " source:" + i16 + " attachGlobalAttrs " + zj3Var.hashCode() + ", globalIndex:[" + i17 + '-' + i18 + "],nodeIndex:[" + i19 + '-' + i26 + ']', null);
                        return true;
                    }
                }
                obj = null;
                m2.j(tag, list.hashCode() + " source:" + i16 + " attachGlobalAttrs fail, globalIndex:[" + i17 + '-' + i18 + "],nodeIndex:[" + i19 + '-' + i26 + ']', null);
            }
            z16 = false;
        }
        return z16;
    }

    public final boolean c(List list, t renderNodeType) {
        Object obj;
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(renderNodeType, "renderNodeType");
        Iterator it = list.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Iterator it5 = ((o0) next).f324321b.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                v vVar = (v) next2;
                if (renderNodeType == t.f324346f ? vVar.f324355g : vVar.f324351c || vVar.f324353e) {
                    obj = next2;
                    break;
                }
            }
            if (obj != null) {
                obj = next;
                break;
            }
        }
        return obj != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int e(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            boolean r0 = com.tencent.mm.ui.oj.C()
            java.lang.String r1 = ""
            if (r0 == 0) goto Lf
            if (r5 != 0) goto Ld
            if (r4 != 0) goto L12
            goto L11
        Ld:
            r4 = r5
            goto L12
        Lf:
            if (r4 != 0) goto L12
        L11:
            r4 = r1
        L12:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r5 != 0) goto L27
            r5 = 2
            r0 = 0
            java.lang.String r1 = "#"
            r2 = 0
            boolean r5 = wk5.i0.x(r4, r1, r2, r5, r0)
            if (r5 != 0) goto L27
            java.lang.String r4 = r1.concat(r4)
        L27:
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)
            if (r5 == 0) goto L31
            r4 = 2147483647(0x7fffffff, float:NaN)
            goto L49
        L31:
            int r4 = android.graphics.Color.parseColor(r4)
            int r5 = android.graphics.Color.blue(r4)
            int r0 = android.graphics.Color.green(r4)
            int r1 = android.graphics.Color.red(r4)
            int r4 = android.graphics.Color.alpha(r4)
            int r4 = android.graphics.Color.argb(r5, r4, r1, r0)
        L49:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.s.e(java.lang.String, java.lang.String):int");
    }

    public final int f(zc5 zc5Var) {
        pn pnVar;
        kotlin.jvm.internal.o.g(zc5Var, "<this>");
        vc5 vc5Var = zc5Var.f415927f;
        wc5 wc5Var = (vc5Var == null || (pnVar = vc5Var.f412408e) == null) ? null : pnVar.f407518e;
        return e(wc5Var != null ? wc5Var.f413290d : null, wc5Var != null ? wc5Var.f413291e : null);
    }

    public final Size g(vc5 vc5Var, Context context, float f16) {
        o30 o30Var;
        pn pnVar;
        to3 to3Var;
        pn pnVar2;
        to3 to3Var2;
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = 0;
        int i17 = (vc5Var == null || (pnVar2 = vc5Var.f412408e) == null || (to3Var2 = pnVar2.f407523m) == null) ? 0 : to3Var2.f410897d;
        int i18 = (vc5Var == null || (pnVar = vc5Var.f412408e) == null || (to3Var = pnVar.f407523m) == null) ? 0 : to3Var.f410898e;
        if (i17 > 0 && i18 > 0) {
            return new Size(wi0.h.a(context, i17), wi0.h.a(context, i18));
        }
        if (vc5Var != null && (o30Var = vc5Var.f412407d) != null) {
            i16 = o30Var.f406216d;
        }
        int iJ = j(context, i16, f16);
        return new Size(iJ, iJ);
    }

    public final String h(po3 po3Var) {
        String str;
        wo3 wo3Var = po3Var.f407544e;
        if (wo3Var == null || (str = wo3Var.f413578d) == null) {
            str = "";
        }
        if (!x8.K0(str)) {
            return str;
        }
        dl2.c0 c0Var = dl2.c0.f214813a;
        String str2 = po3Var.f407543d;
        if (str2 == null) {
            str2 = "";
        }
        nd2 nd2VarA = c0Var.a(str2);
        String string = nd2VarA != null ? nd2VarA.getString(1) : null;
        return string != null ? string : "";
    }

    public final Bitmap i(Bitmap bitmap, float f16) {
        if (bitmap.getWidth() == bitmap.getHeight()) {
            Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, bitmap.getWidth() * f16);
            kotlin.jvm.internal.o.d(bitmapO0);
            return bitmapO0;
        }
        double dMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
        if (dMin <= 0.0d) {
            dMin = Math.max(bitmap.getWidth(), bitmap.getHeight());
        }
        int i16 = (int) dMin;
        Bitmap bitmapO02 = com.tencent.mm.sdk.platformtools.x.o0(com.tencent.mm.sdk.platformtools.x.f0(bitmap, i16, i16, true), false, (float) (dMin * f16));
        kotlin.jvm.internal.o.d(bitmapO02);
        return bitmapO02;
    }

    public final int j(Context context, int i16, float f16) {
        kotlin.jvm.internal.o.g(context, "context");
        float f17 = i16;
        if (f17 > 0.0f) {
            f16 = f17;
        }
        return wi0.h.a(context, f16);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String l(wq4.zc5 r6, p42.t r7) {
        /*
            r5 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "renderNodeType"
            kotlin.jvm.internal.o.g(r7, r0)
            int r7 = r7.ordinal()
            r0 = 2
            r1 = 0
            if (r7 == 0) goto L34
            r2 = 1
            if (r7 == r2) goto L29
            if (r7 != r0) goto L23
            wq4.xc5 r6 = r6.f415926e
            if (r6 == 0) goto L3f
            wq4.p50 r6 = r6.f414209f
            if (r6 == 0) goto L3f
            wq4.po3 r6 = r6.f407095e
            goto L40
        L23:
            oh5.j r6 = new oh5.j
            r6.<init>()
            throw r6
        L29:
            wq4.xc5 r6 = r6.f415926e
            if (r6 == 0) goto L3f
            wq4.p50 r6 = r6.f414208e
            if (r6 == 0) goto L3f
            wq4.po3 r6 = r6.f407095e
            goto L40
        L34:
            wq4.xc5 r6 = r6.f415926e
            if (r6 == 0) goto L3f
            wq4.p50 r6 = r6.f414207d
            if (r6 == 0) goto L3f
            wq4.po3 r6 = r6.f407095e
            goto L40
        L3f:
            r6 = r1
        L40:
            java.lang.String r7 = ""
            if (r6 == 0) goto L83
            boolean r2 = com.tencent.mm.ui.oj.C()
            p42.s r3 = p42.s.f324339a
            if (r2 == 0) goto L7e
            wq4.wo3 r2 = r6.f407544e
            if (r2 == 0) goto L54
            java.lang.String r2 = r2.f413579e
            if (r2 != 0) goto L55
        L54:
            r2 = r7
        L55:
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r4 == 0) goto L71
            dl2.c0 r2 = dl2.c0.f214813a
            java.lang.String r4 = r6.f407543d
            if (r4 != 0) goto L62
            r4 = r7
        L62:
            wq4.nd2 r2 = r2.a(r4)
            if (r2 == 0) goto L6c
            java.lang.String r1 = r2.getString(r0)
        L6c:
            if (r1 != 0) goto L6f
            goto L70
        L6f:
            r7 = r1
        L70:
            r2 = r7
        L71:
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r7 == 0) goto L7c
            java.lang.String r6 = r3.h(r6)
            goto L82
        L7c:
            r7 = r2
            goto L83
        L7e:
            java.lang.String r6 = r3.h(r6)
        L82:
            r7 = r6
        L83:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.s.l(wq4.zc5, p42.t):java.lang.String");
    }

    public final boolean m(zc5 zc5Var) {
        kotlin.jvm.internal.o.g(zc5Var, "<this>");
        return f(zc5Var) != Integer.MAX_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l n(wq4.zc5 r5, p42.t r6) {
        /*
            r4 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "renderNodeType"
            kotlin.jvm.internal.o.g(r6, r0)
            int r6 = r6.ordinal()
            r0 = 0
            if (r6 == 0) goto L36
            r1 = 1
            if (r6 == r1) goto L2b
            r1 = 2
            if (r6 != r1) goto L25
            wq4.xc5 r5 = r5.f415926e
            if (r5 == 0) goto L23
            wq4.p50 r5 = r5.f414209f
            if (r5 == 0) goto L23
            wq4.ua5 r5 = r5.f407096f
            goto L40
        L23:
            r5 = r0
            goto L40
        L25:
            oh5.j r5 = new oh5.j
            r5.<init>()
            throw r5
        L2b:
            wq4.xc5 r5 = r5.f415926e
            if (r5 == 0) goto L23
            wq4.p50 r5 = r5.f414208e
            if (r5 == 0) goto L23
            wq4.ua5 r5 = r5.f407096f
            goto L40
        L36:
            wq4.xc5 r5 = r5.f415926e
            if (r5 == 0) goto L23
            wq4.p50 r5 = r5.f414207d
            if (r5 == 0) goto L23
            wq4.ua5 r5 = r5.f407096f
        L40:
            boolean r6 = com.tencent.mm.ui.oj.C()
            java.lang.String r1 = ""
            r2 = 0
            if (r6 == 0) goto L70
            oh5.l r6 = new oh5.l
            if (r5 == 0) goto L4f
            int r2 = r5.f411445d
        L4f:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            if (r5 == 0) goto L60
            wq4.wo3 r3 = r5.f411446e
            if (r3 == 0) goto L60
            java.lang.String r3 = r3.f413579e
            if (r3 != 0) goto L5e
            goto L60
        L5e:
            r1 = r3
            goto L6c
        L60:
            if (r5 == 0) goto L68
            wq4.wo3 r5 = r5.f411446e
            if (r5 == 0) goto L68
            java.lang.String r0 = r5.f413578d
        L68:
            if (r0 != 0) goto L6b
            goto L6c
        L6b:
            r1 = r0
        L6c:
            r6.<init>(r2, r1)
            goto L89
        L70:
            oh5.l r6 = new oh5.l
            if (r5 == 0) goto L76
            int r2 = r5.f411445d
        L76:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            if (r5 == 0) goto L86
            wq4.wo3 r5 = r5.f411446e
            if (r5 == 0) goto L86
            java.lang.String r5 = r5.f413578d
            if (r5 != 0) goto L85
            goto L86
        L85:
            r1 = r5
        L86:
            r6.<init>(r0, r1)
        L89:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.s.n(wq4.zc5, p42.t):oh5.l");
    }

    public final int o(zc5 zc5Var, t renderNodeType, int i16) {
        pn pnVar;
        va5 va5Var;
        pn pnVar2;
        va5 va5Var2;
        pn pnVar3;
        va5 va5Var3;
        kotlin.jvm.internal.o.g(zc5Var, "<this>");
        kotlin.jvm.internal.o.g(renderNodeType, "renderNodeType");
        int iOrdinal = renderNodeType.ordinal();
        if (iOrdinal == 0) {
            vc5 vc5Var = zc5Var.f415927f;
            return (vc5Var == null || (pnVar = vc5Var.f412408e) == null || (va5Var = pnVar.f407521h) == null) ? i16 : va5Var.f412380d;
        }
        if (iOrdinal == 1) {
            vc5 vc5Var2 = zc5Var.f415927f;
            return (vc5Var2 == null || (pnVar2 = vc5Var2.f412408e) == null || (va5Var2 = pnVar2.f407521h) == null) ? i16 : va5Var2.f412381e;
        }
        if (iOrdinal != 2) {
            throw new oh5.j();
        }
        vc5 vc5Var3 = zc5Var.f415927f;
        return (vc5Var3 == null || (pnVar3 = vc5Var3.f412408e) == null || (va5Var3 = pnVar3.f407521h) == null) ? i16 : va5Var3.f412382f;
    }

    public final void p(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (v vVar : ((o0) it.next()).f324321b) {
                vVar.f324351c = false;
                vVar.f324353e = false;
                vVar.f324355g = false;
            }
        }
    }

    public final fj0.b q(fj0.b bVar, String tag, ra raVar, kr2 kr2Var, String url) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        kotlin.jvm.internal.g0 g0Var2 = new kotlin.jvm.internal.g0();
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = "";
        if (raVar != null && kr2Var != null) {
            gj0.c cVar = (gj0.c) bVar;
            cVar.f247288g = new q(g0Var, h0Var, g0Var2);
            cVar.f247291j = new r(g0Var, g0Var2, tag, url, h0Var, raVar, kr2Var);
        }
        return bVar;
    }
}
