package rp0;

import androidx.lifecycle.b1;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import lo0.h;
import lo0.i;
import lo0.k;
import op0.g;
import ph5.n0;
import ph5.p0;
import rq0.n5;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final n5 f347686a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f347687b;

    /* renamed from: c, reason: collision with root package name */
    public final g0 f347688c;

    public e(n5 materialService) {
        o.g(materialService, "materialService");
        this.f347686a = materialService;
        j0 j0Var = new j0(new h(new op0.d(null, null, null, 7, null)));
        this.f347687b = j0Var;
        this.f347688c = b1.a(j0Var, new d());
    }

    public final h a(qo0.d dVar) {
        h hVar;
        int iOrdinal = dVar.ordinal();
        j0 j0Var = this.f347687b;
        if (iOrdinal != 9) {
            return (iOrdinal == 12 && (hVar = (h) j0Var.getValue()) != null) ? hVar : new h(new op0.d(null, null, null, 7, null));
        }
        h hVar2 = (h) j0Var.getValue();
        return hVar2 == null ? new h(new op0.d(null, null, null, 7, null)) : hVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(int r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof rp0.a
            if (r0 == 0) goto L13
            r0 = r6
            rp0.a r0 = (rp0.a) r0
            int r1 = r0.f347673f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f347673f = r1
            goto L18
        L13:
            rp0.a r0 = new rp0.a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f347671d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f347673f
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
            r0.f347673f = r3
            rq0.n5 r6 = r4.f347686a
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
        throw new UnsupportedOperationException("Method not decompiled: rp0.e.b(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r5, com.tencent.maas.moviecomposing.segments.Segment r6, qo0.d r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof rp0.b
            if (r0 == 0) goto L13
            r0 = r8
            rp0.b r0 = (rp0.b) r0
            int r1 = r0.f347678h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f347678h = r1
            goto L18
        L13:
            rp0.b r0 = new rp0.b
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f347676f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f347678h
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r5 = r0.f347675e
            r7 = r5
            qo0.d r7 = (qo0.d) r7
            java.lang.Object r5 = r0.f347674d
            rp0.e r5 = (rp0.e) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L49
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.f347674d = r4
            r0.f347675e = r7
            r0.f347678h = r3
            java.lang.Object r8 = r4.d(r7, r5, r6, r0)
            if (r8 != r1) goto L48
            return r1
        L48:
            r5 = r4
        L49:
            java.util.List r8 = (java.util.List) r8
            java.util.List r6 = ph5.n0.T0(r8)
            r8 = r6
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            java.util.Iterator r8 = r8.iterator()
            r0 = 0
        L57:
            boolean r1 = r8.hasNext()
            r2 = -1
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r8.next()
            op0.c r1 = (op0.c) r1
            boolean r1 = r1.f321278d
            if (r1 == 0) goto L69
            goto L6d
        L69:
            int r0 = r0 + 1
            goto L57
        L6c:
            r0 = r2
        L6d:
            boolean r8 = r6.isEmpty()
            r8 = r8 ^ r3
            if (r8 == 0) goto L99
            op0.e r8 = new op0.e
            r8.<init>(r2, r0)
            r5.getClass()
            lo0.k r0 = new lo0.k
            int r1 = r7.f338341d
            lo0.h r7 = r5.a(r7)
            java.lang.Object r7 = r7.f298884a
            op0.d r7 = (op0.d) r7
            op0.h r2 = op0.h.f321285a
            op0.d r6 = r7.a(r6, r8, r2)
            lo0.h r7 = new lo0.h
            r7.<init>(r6)
            r0.<init>(r1, r7)
            r5.e(r0)
        L99:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: rp0.e.c(java.lang.String, com.tencent.maas.moviecomposing.segments.Segment, qo0.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(qo0.d r9, java.lang.String r10, com.tencent.maas.moviecomposing.segments.Segment r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rp0.e.d(qo0.d, java.lang.String, com.tencent.maas.moviecomposing.segments.Segment, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(k kVar) {
        int i16 = kVar.f298892a;
        int i17 = qo0.d.f338336o.f338341d;
        j0 j0Var = this.f347687b;
        h hVar = kVar.f298893b;
        if (i16 == i17) {
            j0Var.setValue(hVar);
            return;
        }
        if (i16 == qo0.d.f338338q.f338341d) {
            j0Var.setValue(hVar);
            return;
        }
        m2.e("TimbreMaterialViewModel", "notify: Incorrect sceneValue " + kVar.f298892a + ' ', null);
        p0 infoList = (7 & 1) != 0 ? p0.f327427d : null;
        op0.e selectedIndexPack = (7 & 2) != 0 ? new op0.e(-1, -1) : null;
        g updateState = (7 & 4) != 0 ? g.f321284a : null;
        o.g(infoList, "infoList");
        o.g(selectedIndexPack, "selectedIndexPack");
        o.g(updateState, "updateState");
    }

    public final void f(op0.c timbreInfo) {
        o.g(timbreInfo, "timbreInfo");
        MJMaterialInfo mJMaterialInfo = timbreInfo.f321275a;
        com.tencent.maas.material.g gVar = mJMaterialInfo.f29673a;
        o.f(gVar, "getMaterialScene(...)");
        qo0.d dVarC = qo0.e.c(gVar);
        op0.d dVar = (op0.d) a(dVarC).f298884a;
        List listT0 = n0.T0(dVar.f321279a);
        ArrayList arrayList = (ArrayList) listT0;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (o.b(((op0.c) it.next()).f321275a.f29674b, mJMaterialInfo.f29674b)) {
                break;
            } else {
                i16++;
            }
        }
        int i17 = dVar.f321280b.f321283b;
        if (i17 >= 0) {
            arrayList.set(i17, op0.c.a((op0.c) arrayList.get(i17), null, null, null, false, 7, null));
        }
        if (i16 >= 0) {
            arrayList.set(i16, op0.c.a((op0.c) arrayList.get(i16), null, null, null, true, 7, null));
        }
        h hVar = new h(dVar.a(listT0, new op0.e(i17, i16), op0.k.f321290a));
        int i18 = dVarC.f338341d;
        e(new k(i18, hVar));
        e(new k(i18, new h(qo0.e.a((op0.d) a(dVarC).f298884a, timbreInfo, i.f298886e))));
    }
}
