package com.tencent.mm.sns_compose.page;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.m2;
import androidx.compose.ui.platform.q4;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.widget.dialog.r1;
import h1.y1;
import j1.c2;
import j1.d5;
import j1.e4;
import j1.h4;
import j1.h5;
import j1.k3;
import j1.p4;
import j1.r4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import w0.q1;
import wq4.nu2;
import wq4.q84;
import z0.a3;

/* loaded from: classes12.dex */
public abstract class s0 {
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(java.lang.String r16, java.lang.String r17, v1.t r18, j1.o r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sns_compose.page.s0.a(java.lang.String, java.lang.String, v1.t, j1.o, int, int):void");
    }

    public static final void b(String url, v1.t tVar, j1.o oVar, int i16, int i17) {
        int i18;
        kotlin.jvm.internal.o.g(url, "url");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(335027097);
        if ((i17 & 1) != 0) {
            i18 = i16 | 6;
        } else if ((i16 & 14) == 0) {
            i18 = (y0Var.e(url) ? 4 : 2) | i16;
        } else {
            i18 = i16;
        }
        int i19 = i17 & 2;
        if (i19 != 0) {
            i18 |= 48;
        } else if ((i16 & 112) == 0) {
            i18 |= y0Var.e(tVar) ? 32 : 16;
        }
        if ((i18 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            if (i19 != 0) {
                int i26 = v1.t.f377779a1;
                tVar = v1.p.f377778d;
            }
            Object obj = j1.e1.f275590a;
            n6.s sVarA = lu4.d.a(url, y0Var, i18 & 14);
            int i27 = o2.p.f316027a;
            q1.a(sVarA, "avatar", tVar, null, o2.o.f316019a, 0.0f, null, y0Var, ((i18 << 3) & y61.h.CTRL_INDEX) | 24624, 104);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new k(url, tVar, i16, i17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(wq4.q84 r15, v1.t r16, boolean r17, j1.o r18, int r19, int r20) {
        /*
            r1 = r15
            java.lang.String r0 = "media"
            kotlin.jvm.internal.o.g(r15, r0)
            r0 = r18
            j1.y0 r0 = (j1.y0) r0
            r2 = -1535759137(0xffffffffa4762cdf, float:-5.3380754E-17)
            r0.V(r2)
            r2 = r20 & 2
            if (r2 == 0) goto L1a
            int r2 = v1.t.f377779a1
            v1.p r2 = v1.p.f377778d
            r13 = r2
            goto L1c
        L1a:
            r13 = r16
        L1c:
            r2 = r20 & 4
            r3 = 0
            if (r2 == 0) goto L23
            r14 = r3
            goto L25
        L23:
            r14 = r17
        L25:
            java.lang.Object r2 = j1.e1.f275590a
            r2 = 571260271(0x220cbd6f, float:1.9073823E-18)
            r0.U(r2)
            boolean r2 = r0.e(r15)
            java.lang.Object r4 = r0.y()
            r5 = 0
            if (r2 != 0) goto L3e
            int r2 = j1.o.f275753a
            java.lang.Object r2 = j1.n.f275719a
            if (r4 != r2) goto L52
        L3e:
            r6 = 1
            r7 = 1
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 28
            r12 = 0
            a2.g0 r2 = a2.h0.a(r6, r7, r8, r9, r10, r11, r12)
            r4 = 2
            j1.u2 r4 = j1.r4.c(r2, r5, r4, r5)
            r0.g0(r4)
        L52:
            j1.u2 r4 = (j1.u2) r4
            r0.o(r3)
            com.tencent.mm.sns_compose.page.i r2 = new com.tencent.mm.sns_compose.page.i
            r2.<init>(r15, r14, r4, r5)
            r3 = 72
            j1.c2.c(r15, r2, r0, r3)
            java.lang.Object r2 = r4.getValue()
            a2.g0 r2 = (a2.g0) r2
            int r3 = o2.p.f316027a
            o2.p r6 = o2.o.f316019a
            java.lang.String r3 = "avatar"
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            int r4 = r19 << 3
            r4 = r4 & 896(0x380, float:1.256E-42)
            r11 = r4 | 24632(0x6038, float:3.4517E-41)
            r12 = 232(0xe8, float:3.25E-43)
            r4 = r13
            r10 = r0
            w0.q1.b(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            j1.e4 r6 = r0.q()
            if (r6 == 0) goto L95
            com.tencent.mm.sns_compose.page.j r7 = new com.tencent.mm.sns_compose.page.j
            r0 = r7
            r1 = r15
            r2 = r13
            r3 = r14
            r4 = r19
            r5 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            j1.k3 r6 = (j1.k3) r6
            r6.f275697d = r7
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sns_compose.page.s0.c(wq4.q84, v1.t, boolean, j1.o, int, int):void");
    }

    public static final void d(String thumbUrl, boolean z16, di5.a onClick, j1.o oVar, int i16) throws Resources.NotFoundException {
        int i17;
        kotlin.jvm.internal.o.g(thumbUrl, "thumbUrl");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1881994434);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(thumbUrl) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.f(z16) ? 32 : 16;
        }
        if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i17 |= y0Var.e(onClick) ? 256 : 128;
        }
        if ((i17 & 731) == 146 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            g(q1.i.b(y0Var, -2128693989, true, new l(thumbUrl, onClick, z16)), y0Var, 6);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new m(thumbUrl, z16, onClick, i16);
        }
    }

    public static final void e(q84 q84Var, boolean z16, di5.a onClick, j1.o oVar, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(984927840);
        Object obj = j1.e1.f275590a;
        if (q84Var == null) {
            e4 e4VarQ = y0Var.q();
            if (e4VarQ != null) {
                ((k3) e4VarQ).f275697d = new n(q84Var, z16, onClick, i16);
                return;
            }
            return;
        }
        g(q1.i.b(y0Var, -700982151, true, new o(onClick, q84Var, z16)), y0Var, 6);
        e4 e4VarQ2 = y0Var.q();
        if (e4VarQ2 != null) {
            ((k3) e4VarQ2).f275697d = new p(q84Var, z16, onClick, i16);
        }
    }

    public static final void f(String snsId, List mediaList, di5.l imagePreviewCb, j1.o oVar, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(snsId, "snsId");
        kotlin.jvm.internal.o.g(mediaList, "mediaList");
        kotlin.jvm.internal.o.g(imagePreviewCb, "imagePreviewCb");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-2040483500);
        Object obj = j1.e1.f275590a;
        y0Var.U(773894976);
        y0Var.U(-492369756);
        Object objY = y0Var.y();
        int i17 = j1.o.f275753a;
        if (objY == j1.n.f275719a) {
            j1.o1 o1Var = new j1.o1(c2.h(th5.m.f364638d, y0Var));
            y0Var.g0(o1Var);
            objY = o1Var;
        }
        y0Var.o(false);
        ((j1.o1) objY).getClass();
        y0Var.o(false);
        g(q1.i.b(y0Var, 208307757, true, new u(mediaList, snsId, imagePreviewCb)), y0Var, 6);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new v(snsId, mediaList, imagePreviewCb, i16);
        }
    }

    public static final void g(di5.q qVar, j1.o oVar, int i16) throws Resources.NotFoundException {
        int i17;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(917588970);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(qVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i17 & 11) == 2 && y0Var.v()) {
            y0Var.O();
        } else {
            Object obj = j1.e1.f275590a;
            v1.p pVar = v1.p.f377778d;
            float f16 = 1 * 8;
            v1.t tVarA = x1.d.a(a3.g(pVar, is4.a.c(com.tencent.mm.sdk.platformtools.a3.f181960a, is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aa9))), e1.f.a(f16));
            y0Var.U(733328855);
            o2.s0 s0VarC = z0.y.c(v1.a.f377748a, false, y0Var, 0);
            y0Var.U(-1323940314);
            i3.f fVar = (i3.f) y0Var.i(m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(m2.f6326k);
            q4 q4Var = (q4) y0Var.i(m2.f6330o);
            q2.g.P0.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(tVarA);
            if (!(y0Var.f275858b instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var.X();
            if (y0Var.L) {
                y0Var.j(aVar);
            } else {
                y0Var.i0();
            }
            y0Var.f275881y = false;
            h5.a(y0Var, s0VarC, q2.f.f332390e);
            h5.a(y0Var, fVar, q2.f.f332389d);
            h5.a(y0Var, sVar, q2.f.f332391f);
            h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-2137368960);
            Object obj2 = z0.a0.f440726a;
            v1.t tVarF = a3.f(pVar, 0.0f, 1, null);
            kotlin.jvm.internal.o.g(tVarF, "<this>");
            v1.t border = tVarF.p(a3.f440729b);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            long jB = ct0.a.b(R.color.FG_3, context);
            e1.e eVarA = e1.f.a(f16);
            kotlin.jvm.internal.o.g(border, "$this$border");
            y1.a(w0.j.b(border, (float) 0.5d, new a2.e1(jB, null), eVarA), null, 0L, 0L, null, 0.0f, c.f182953b, y0Var, 1572864, 62);
            qVar.invoke(obj2, y0Var, Integer.valueOf(((i17 << 3) & 112) | 6));
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
            y0Var.o(false);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new w(qVar, i16);
        }
    }

    public static final void h(q84 q84Var, String title, String str, di5.a onClick, j1.o oVar, int i16, int i17) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1238230768);
        String str2 = (i17 & 4) != 0 ? null : str;
        Object obj = j1.e1.f275590a;
        if (q84Var == null) {
            e4 e4VarQ = y0Var.q();
            if (e4VarQ != null) {
                ((k3) e4VarQ).f275697d = new x(q84Var, title, str2, onClick, i16, i17);
                return;
            }
            return;
        }
        int i18 = v1.t.f377779a1;
        v1.t tVarD = w0.d0.d(x1.d.a(a3.f(v1.p.f377778d, 0.0f, 1, null), e1.f.a(1 * 8)), false, null, null, onClick, 7, null);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String str3 = str2;
        y1.a(tVarD, null, ct0.a.b(R.color.f35330a, context), 0L, null, 0.0f, q1.i.b(y0Var, -137931724, true, new y(q84Var, title, str2)), y0Var, 1572864, 58);
        e4 e4VarQ2 = y0Var.q();
        if (e4VarQ2 != null) {
            ((k3) e4VarQ2).f275697d = new z(q84Var, title, str3, onClick, i16, i17);
        }
    }

    public static final void i(String text, di5.a onClick, j1.o oVar, int i16) {
        int i17;
        j1.y0 y0Var;
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(1309967799);
        if ((i16 & 14) == 0) {
            i17 = (y0Var2.e(text) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var2.e(onClick) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var2.v()) {
            y0Var2.O();
            y0Var = y0Var2;
        } else {
            Object obj = j1.e1.f275590a;
            int i18 = v1.t.f377779a1;
            v1.t tVarD = w0.d0.d(x1.d.a(a3.f(v1.p.f377778d, 0.0f, 1, null), e1.f.a(1 * 8)), false, null, null, onClick, 7, null);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y0Var = y0Var2;
            y1.a(tVarD, null, ct0.a.b(R.color.f35330a, context), 0L, null, 0.0f, q1.i.b(y0Var2, 888256243, true, new a0(text)), y0Var, 1572864, 58);
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new b0(text, onClick, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void j(java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, di5.a r29, j1.o r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sns_compose.page.s0.j(java.lang.String, java.lang.String, java.lang.String, java.lang.String, di5.a, j1.o, int, int):void");
    }

    public static final void k(iu4.s item, LifecycleScope scope, di5.a isPlay, di5.a onClick, j1.o oVar, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(isPlay, "isPlay");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-1954122084);
        Object obj = j1.e1.f275590a;
        y0Var.U(-258636785);
        Object objY = y0Var.y();
        Object obj2 = j1.n.f275719a;
        if (objY == obj2) {
            objY = r4.a(new j0(isPlay));
            y0Var.g0(objY);
        }
        d5 d5Var = (d5) objY;
        y0Var.o(false);
        Context context = (Context) y0Var.i(androidx.compose.ui.platform.a1.f6187b);
        y0Var.U(-258636676);
        boolean zE = y0Var.e(item);
        Object objY2 = y0Var.y();
        if (zE || objY2 == obj2) {
            lu4.g gVar = new lu4.g(context, item.f272583d, item.f272584e, item.f272579l, item.f272582c, scope);
            y0Var.g0(gVar);
            objY2 = gVar;
        }
        lu4.g gVar2 = (lu4.g) objY2;
        y0Var.o(false);
        androidx.lifecycle.y yVar = (androidx.lifecycle.y) y0Var.i(androidx.compose.ui.platform.a1.f6189d);
        c2.a(yVar, new f0(yVar, gVar2), y0Var, 8);
        c2.c(Boolean.valueOf(((Boolean) d5Var.getValue()).booleanValue()), new g0(gVar2, d5Var, null), y0Var, 64);
        g(q1.i.b(y0Var, 1208155125, true, new h0(onClick, gVar2, d5Var)), y0Var, 6);
        e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((k3) e4VarQ).f275697d = new i0(item, scope, isPlay, onClick, i16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void l(com.tencent.mm.sns_compose.page.p1 r18, a1.f1 r19, int r20, iu4.t r21, androidx.paging.compose.e r22, com.tencent.mm.sdk.coroutines.LifecycleScope r23, j1.o r24, int r25) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sns_compose.page.s0.l(com.tencent.mm.sns_compose.page.p1, a1.f1, int, iu4.t, androidx.paging.compose.e, com.tencent.mm.sdk.coroutines.LifecycleScope, j1.o, int):void");
    }

    public static final iu4.e m(String mediaId, androidx.paging.compose.e lazyDemoItem) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(lazyDemoItem, "lazyDemoItem");
        ArrayList arrayList = new ArrayList();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        ph5.x0 it = ji5.p.l(0, lazyDemoItem.c()).iterator();
        while (((ji5.j) it).f280347f) {
            iu4.t tVar = (iu4.t) ((z4.u0) ((p4) lazyDemoItem.f7392b).getValue()).get(it.b());
            if (tVar instanceof iu4.n) {
                iu4.n nVar = (iu4.n) tVar;
                Iterator it5 = nVar.f272572l.iterator();
                while (it5.hasNext()) {
                    n(mediaId, f0Var, f0Var2, arrayList, (q84) it5.next(), nVar.f272584e, nVar.f272582c);
                }
            } else if (tVar instanceof iu4.s) {
                iu4.s sVar = (iu4.s) tVar;
                n(mediaId, f0Var, f0Var2, arrayList, sVar.f272579l, sVar.f272584e, sVar.f272582c);
            }
        }
        return new iu4.e(arrayList, f0Var.f292775d);
    }

    public static final void n(String str, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, ArrayList arrayList, q84 q84Var, int i16, int i17) {
        if (kotlin.jvm.internal.o.b(str, q84Var.f408099d)) {
            f0Var.f292775d = f0Var2.f292775d;
        }
        nu2 nu2Var = new nu2();
        nu2Var.f406016d = q84Var;
        nu2Var.f406017e = "sns_table_" + i16;
        nu2Var.f406018f = i17;
        int i18 = f0Var2.f292775d + 1;
        f0Var2.f292775d = i18;
        nu2Var.f406019g = i18;
        arrayList.add(nu2Var);
    }

    public static final void o(Context context, p1 withTaViewModel, kotlinx.coroutines.x0 rememberScope, iu4.t item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(withTaViewModel, "withTaViewModel");
        kotlin.jvm.internal.o.g(rememberScope, "rememberScope");
        kotlin.jvm.internal.o.g(item, "item");
        r1 r1Var = new r1(context);
        r1Var.g(context.getString(R.string.jhq));
        r1Var.n(com.tencent.mm.sdk.platformtools.a3.j(R.string.jhv));
        r1Var.l(new r0(context, rememberScope, item, withTaViewModel));
        r1Var.f198587a.f198396b.V = com.tencent.mm.sdk.platformtools.a3.a(R.color.f35572fp);
        r1Var.j(com.tencent.mm.sdk.platformtools.a3.j(R.string.f46425vi));
        r1Var.o();
    }
}
