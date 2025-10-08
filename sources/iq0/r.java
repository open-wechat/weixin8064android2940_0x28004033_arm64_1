package iq0;

import androidx.lifecycle.b1;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import com.tencent.maas.material.MJMaterialInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ph5.c1;
import ph5.n0;
import ph5.p0;
import ph5.q0;
import rq0.n5;

/* loaded from: classes6.dex */
public final class r {

    /* renamed from: a */
    public final n5 f271969a;

    /* renamed from: b */
    public final Map f271970b;

    /* renamed from: c */
    public final x0 f271971c;

    /* renamed from: d */
    public final j0 f271972d;

    /* renamed from: e */
    public boolean f271973e;

    /* renamed from: f */
    public boolean f271974f;

    /* renamed from: g */
    public final MJMaterialInfo f271975g;

    /* renamed from: h */
    public final MJMaterialInfo f271976h;

    /* renamed from: i */
    public final MJMaterialInfo f271977i;

    /* renamed from: j */
    public final MJMaterialInfo f271978j;

    /* renamed from: k */
    public final MJMaterialInfo f271979k;

    /* renamed from: l */
    public final g0 f271980l;

    /* renamed from: m */
    public final j0 f271981m;

    /* renamed from: n */
    public final g0 f271982n;

    /* renamed from: o */
    public final j0 f271983o;

    /* renamed from: p */
    public final g0 f271984p;

    /* renamed from: q */
    public final j0 f271985q;

    /* renamed from: r */
    public final g0 f271986r;

    /* renamed from: s */
    public final j0 f271987s;

    /* renamed from: t */
    public final g0 f271988t;

    public r(n5 materialService) {
        kotlin.jvm.internal.o.g(materialService, "materialService");
        this.f271969a = materialService;
        this.f271970b = c1.j(new oh5.l(bg.m.Narration, "color_white_1"), new oh5.l(bg.m.Caption, "color_white_1"), new oh5.l(bg.m.ContentDesc, "color_white_1"));
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f271971c = y0.a(((b3) objA).plus(b0.f293133a));
        j0 j0Var = new j0(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271972d = j0Var;
        this.f271975g = materialService.f348177w;
        this.f271976h = materialService.f348178x;
        this.f271977i = materialService.f348179y;
        q0 q0Var = q0.f327432d;
        this.f271978j = new MJMaterialInfo(13, "EMPTY_ANIM_PRESET_ID", 0L, "", "", "", q0Var);
        this.f271979k = new MJMaterialInfo(13, "BUILTIN_ANIM_PRESET_ID", 0L, "", "", "", q0Var);
        this.f271980l = b1.a(j0Var, new l());
        j0 j0Var2 = new j0(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271981m = j0Var2;
        this.f271982n = b1.a(j0Var2, new m());
        j0 j0Var3 = new j0(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271983o = j0Var3;
        this.f271984p = b1.a(j0Var3, new n());
        j0 j0Var4 = new j0(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271985q = j0Var4;
        this.f271986r = b1.a(j0Var4, new o());
        j0 j0Var5 = new j0(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271987s = j0Var5;
        this.f271988t = b1.a(j0Var5, new p());
    }

    public static final lo0.k a(r rVar, qo0.d dVar, dq0.d dVar2) {
        rVar.getClass();
        int i16 = dVar.f338341d;
        dq0.e eVarB = (dq0.e) rVar.e(dVar).f298884a;
        List listT0 = n0.T0(eVarB.f215432a);
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(dVar2.f215428a.f29674b, ((dq0.d) it.next()).f215428a.f29674b)) {
                break;
            }
            i17++;
        }
        if (i17 >= 0) {
            dq0.d dVar3 = (dq0.d) arrayList.get(i17);
            lo0.i iVar = lo0.i.f298887f;
            arrayList.set(i17, dq0.d.a(dVar3, null, iVar, false, null, 13, null));
            eVarB = eVarB.f215433b.f215441b == i17 ? dq0.e.b(eVarB, listT0, null, new dq0.k(i17, iVar), 2, null) : dq0.e.b(eVarB, listT0, null, new dq0.j(i17, iVar), 2, null);
        }
        return new lo0.k(i16, new lo0.h(eVarB));
    }

    public static final lo0.k b(r rVar, qo0.d dVar, dq0.d dVar2) {
        rVar.getClass();
        int i16 = dVar.f338341d;
        dq0.e eVar = (dq0.e) rVar.e(dVar).f298884a;
        List listT0 = n0.T0(eVar.f215432a);
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(dVar2.f215428a.f29674b, ((dq0.d) it.next()).f215428a.f29674b)) {
                break;
            }
            i17++;
        }
        if (i17 >= 0) {
            arrayList.set(i17, dq0.d.a((dq0.d) arrayList.get(i17), null, lo0.i.f298886e, false, null, 13, null));
        }
        return new lo0.k(i16, new lo0.h(dq0.e.b(eVar, listT0, null, new dq0.j(i17, lo0.i.f298886e), 2, null)));
    }

    public static final lo0.k c(r rVar, qo0.d dVar, dq0.d dVar2) {
        rVar.getClass();
        int i16 = dVar.f338341d;
        dq0.e eVar = (dq0.e) rVar.e(dVar).f298884a;
        List listT0 = n0.T0(eVar.f215432a);
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            if (kotlin.jvm.internal.o.b(((dq0.d) it.next()).f215428a.f29674b, dVar2.f215428a.f29674b)) {
                break;
            }
            i17++;
        }
        int i18 = eVar.f215433b.f215441b;
        if (i18 >= 0) {
            arrayList.set(i18, dq0.d.a((dq0.d) arrayList.get(i18), null, null, false, null, 11, null));
        }
        if (i17 >= 0) {
            arrayList.set(i17, dq0.d.a((dq0.d) arrayList.get(i17), null, null, true, null, 11, null));
        }
        return new lo0.k(i16, new lo0.h(eVar.a(listT0, new dq0.g(i18, i17), dq0.l.f215448a)));
    }

    public static /* synthetic */ void m(r rVar, dq0.d dVar, String str, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        rVar.l(dVar, str, z16);
    }

    public static /* synthetic */ Object o(r rVar, String str, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = null;
        }
        return rVar.n(str, continuation);
    }

    public static /* synthetic */ Object q(r rVar, qo0.d dVar, String str, String str2, String str3, Continuation continuation, int i16, Object obj) {
        return rVar.p(dVar, str, (i16 & 4) != 0 ? null : str2, (i16 & 8) != 0 ? null : str3, continuation);
    }

    public final lo0.k d(qo0.d dVar, List list, dq0.g gVar) {
        return new lo0.k(dVar.f338341d, new lo0.h(((dq0.e) e(dVar).f298884a).a(list, gVar, dq0.i.f215443a)));
    }

    public final lo0.h e(qo0.d dVar) {
        switch (dVar.ordinal()) {
            case 4:
                lo0.h hVar = (lo0.h) this.f271972d.getValue();
                if (hVar == null) {
                    break;
                }
                break;
            case 5:
                lo0.h hVar2 = (lo0.h) this.f271981m.getValue();
                if (hVar2 == null) {
                    break;
                }
                break;
            case 6:
                lo0.h hVar3 = (lo0.h) this.f271983o.getValue();
                if (hVar3 == null) {
                    break;
                }
                break;
            case 7:
                lo0.h hVar4 = (lo0.h) this.f271985q.getValue();
                if (hVar4 == null) {
                    break;
                }
                break;
            case 8:
                lo0.h hVar5 = (lo0.h) this.f271987s.getValue();
                if (hVar5 == null) {
                    break;
                }
                break;
        }
        return new lo0.h(new dq0.e(null, null, null, 7, null));
    }

    public final String f(bg.m segmentType) {
        kotlin.jvm.internal.o.g(segmentType, "segmentType");
        return (String) this.f271970b.get(segmentType);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(java.lang.String r21, java.lang.String r22, java.lang.String r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iq0.r.g(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object h(String str, Continuation continuation) {
        n5 n5Var = this.f271969a;
        return n5Var.Q3(str) ? Boolean.TRUE : n5Var.S3(str, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(int r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof iq0.b
            if (r0 == 0) goto L13
            r0 = r6
            iq0.b r0 = (iq0.b) r0
            int r1 = r0.f271915f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f271915f = r1
            goto L18
        L13:
            iq0.b r0 = new iq0.b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f271913d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f271915f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3d
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f271915f = r3
            rq0.n5 r6 = r4.f271969a
            java.lang.Object r6 = r6.R3(r5, r0)
            if (r6 != r1) goto L3d
            return r1
        L3d:
            com.tencent.maas.material.MJMaterialPack r6 = (com.tencent.maas.material.MJMaterialPack) r6
            if (r6 == 0) goto L53
            java.util.List r5 = r6.a()
            r6 = 0
            java.lang.Object r5 = ph5.n0.Y(r5, r6)
            com.tencent.maas.material.MJMaterialCategory r5 = (com.tencent.maas.material.MJMaterialCategory) r5
            if (r5 == 0) goto L53
            java.util.List r5 = r5.a()
            goto L54
        L53:
            r5 = 0
        L54:
            if (r5 != 0) goto L58
            ph5.p0 r5 = ph5.p0.f327427d
        L58:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: iq0.r.i(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(java.lang.String r21, java.lang.String r22, java.lang.String r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iq0.r.j(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iq0.r.k(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(dq0.d r13, java.lang.String r14, boolean r15) {
        /*
            r12 = this;
            java.lang.String r0 = "selectedData"
            kotlin.jvm.internal.o.g(r13, r0)
            com.tencent.maas.material.MJMaterialInfo r13 = r13.f215428a
            java.lang.String r0 = r13.f29674b
            java.lang.String r1 = "getMaterialID(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            rq0.n5 r2 = r12.f271969a
            boolean r0 = r2.Q3(r0)
            if (r0 == 0) goto Lcb
            qo0.d r0 = qo0.d.f338334m
            java.lang.String r13 = r13.f29674b
            kotlin.jvm.internal.o.f(r13, r1)
            java.util.List r13 = r2.P3(r13)
            r2 = 1
            r3 = 0
            if (r14 == 0) goto L2f
            int r4 = r14.length()
            if (r4 != 0) goto L2d
            goto L2f
        L2d:
            r4 = r3
            goto L30
        L2f:
            r4 = r2
        L30:
            r5 = 0
            r6 = -1
            if (r4 != 0) goto L71
            java.util.Iterator r4 = r13.iterator()
            r7 = r3
        L39:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L51
            java.lang.Object r8 = r4.next()
            com.tencent.maas.material.MJMaterialInfo r8 = (com.tencent.maas.material.MJMaterialInfo) r8
            java.lang.String r8 = r8.f29674b
            boolean r8 = kotlin.jvm.internal.o.b(r14, r8)
            if (r8 == 0) goto L4e
            goto L52
        L4e:
            int r7 = r7 + 1
            goto L39
        L51:
            r7 = r6
        L52:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r7)
            int r4 = r14.intValue()
            if (r4 == r6) goto L5e
            r4 = r2
            goto L5f
        L5e:
            r4 = r3
        L5f:
            if (r4 == 0) goto L62
            goto L63
        L62:
            r14 = r5
        L63:
            if (r14 == 0) goto L6a
            int r14 = r14.intValue()
            goto L79
        L6a:
            if (r15 == 0) goto L78
            int r14 = ph5.c0.h(r13)
            goto L79
        L71:
            if (r15 == 0) goto L78
            int r14 = ph5.c0.h(r13)
            goto L79
        L78:
            r14 = r3
        L79:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            java.util.ArrayList r4 = new java.util.ArrayList
            r7 = 10
            int r7 = ph5.d0.q(r13, r7)
            r4.<init>(r7)
            java.util.Iterator r13 = r13.iterator()
            r7 = r3
        L8d:
            boolean r8 = r13.hasNext()
            if (r8 == 0) goto Lb7
            java.lang.Object r8 = r13.next()
            int r9 = r7 + 1
            if (r7 < 0) goto Lb3
            com.tencent.maas.material.MJMaterialInfo r8 = (com.tencent.maas.material.MJMaterialInfo) r8
            if (r14 != r7) goto La1
            r7 = r2
            goto La2
        La1:
            r7 = r3
        La2:
            java.lang.String r10 = r8.f29674b
            kotlin.jvm.internal.o.f(r10, r1)
            lo0.i r10 = lo0.i.f298887f
            dq0.d r11 = new dq0.d
            r11.<init>(r8, r10, r7, r5)
            r4.add(r11)
            r7 = r9
            goto L8d
        Lb3:
            ph5.c0.p()
            throw r5
        Lb7:
            java.util.List r4 = (java.util.List) r4
            dq0.g r13 = new dq0.g
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r13.<init>(r6, r14)
            lo0.k r13 = r12.d(r0, r4, r13)
            r12.r(r13)
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: iq0.r.l(dq0.d, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iq0.r.n(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object p(qo0.d r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: iq0.r.p(qo0.d, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void r(lo0.k kVar) {
        qo0.d.f338329e.a(kVar.f298892a).toString();
        int i16 = qo0.d.f338331g.f338341d;
        lo0.h hVar = kVar.f298893b;
        int i17 = kVar.f298892a;
        if (i17 == i16) {
            this.f271972d.setValue(hVar);
            return;
        }
        if (i17 == qo0.d.f338332h.f338341d) {
            this.f271981m.setValue(hVar);
            return;
        }
        if (i17 == qo0.d.f338333i.f338341d) {
            this.f271983o.setValue(hVar);
            return;
        }
        if (i17 == qo0.d.f338334m.f338341d) {
            this.f271985q.setValue(hVar);
            return;
        }
        if (i17 == qo0.d.f338335n.f338341d) {
            this.f271987s.setValue(hVar);
            return;
        }
        p0 infoList = (7 & 1) != 0 ? p0.f327427d : null;
        dq0.g selectedIndexPack = (7 & 2) != 0 ? new dq0.g(-1, -1) : null;
        dq0.h updateState = (7 & 4) != 0 ? dq0.h.f215442a : null;
        kotlin.jvm.internal.o.g(infoList, "infoList");
        kotlin.jvm.internal.o.g(selectedIndexPack, "selectedIndexPack");
        kotlin.jvm.internal.o.g(updateState, "updateState");
    }

    public final void s() {
        y0.d(this.f271971c, this + " onCleared.", null, 2, null);
    }

    public final void t() {
        this.f271972d.setValue(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271981m.setValue(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271985q.setValue(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271983o.setValue(new lo0.h(new dq0.e(null, null, null, 7, null)));
        this.f271987s.setValue(new lo0.h(new dq0.e(null, null, null, 7, null)));
    }

    public final void u(dq0.d selectedData) {
        kotlin.jvm.internal.o.g(selectedData, "selectedData");
        kotlinx.coroutines.l.d(this.f271971c, null, null, new i(this, selectedData, null), 3, null);
    }

    public final void v(dq0.d selectedData) {
        kotlin.jvm.internal.o.g(selectedData, "selectedData");
        kotlinx.coroutines.l.d(this.f271971c, null, null, new j(selectedData, this, null), 3, null);
    }

    public final void w(dq0.d selectedData, String str) {
        kotlin.jvm.internal.o.g(selectedData, "selectedData");
        kotlinx.coroutines.l.d(this.f271971c, null, null, new k(selectedData, this, str, null), 3, null);
    }
}
