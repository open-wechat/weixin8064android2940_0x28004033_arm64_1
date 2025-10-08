package lp0;

import androidx.lifecycle.b1;
import androidx.lifecycle.g0;
import androidx.lifecycle.j0;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import lo0.h;
import oh5.j;
import rq0.n5;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final n5 f299026a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f299027b;

    /* renamed from: c, reason: collision with root package name */
    public final j0 f299028c;

    /* renamed from: d, reason: collision with root package name */
    public final g0 f299029d;

    public f(n5 materialService) {
        o.g(materialService, "materialService");
        this.f299026a = materialService;
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f299027b = y0.a(((b3) objA).plus(b0.f293133a));
        j0 j0Var = new j0(new h(new gp0.c(null, null, null, 7, null)));
        this.f299028c = j0Var;
        this.f299029d = b1.a(j0Var, new e());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(lp0.f r11, gp0.b r12, kotlin.coroutines.Continuation r13) {
        /*
            r11.getClass()
            boolean r0 = r13 instanceof lp0.b
            if (r0 == 0) goto L16
            r0 = r13
            lp0.b r0 = (lp0.b) r0
            int r1 = r0.f299018h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f299018h = r1
            goto L1b
        L16:
            lp0.b r0 = new lp0.b
            r0.<init>(r11, r13)
        L1b:
            java.lang.Object r13 = r0.f299016f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299018h
            r3 = 1
            r4 = 5
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r11 = r0.f299015e
            r12 = r11
            gp0.b r12 = (gp0.b) r12
            java.lang.Object r11 = r0.f299014d
            lp0.f r11 = (lp0.f) r11
            kotlin.ResultKt.throwOnFailure(r13)
            goto L77
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3c:
            kotlin.ResultKt.throwOnFailure(r13)
            r0.f299014d = r11
            r0.f299015e = r12
            r0.f299018h = r3
            java.lang.String r13 = "<this>"
            kotlin.jvm.internal.o.g(r12, r13)
            com.tencent.maas.material.g[] r13 = com.tencent.maas.material.g.values()
            int r2 = r13.length
            r5 = 0
            r6 = r5
        L51:
            r7 = 0
            if (r6 >= r2) goto L63
            r8 = r13[r6]
            int r9 = r8.f29698d
            if (r9 != r4) goto L5c
            r9 = r3
            goto L5d
        L5c:
            r9 = r5
        L5d:
            if (r9 == 0) goto L60
            goto L64
        L60:
            int r6 = r6 + 1
            goto L51
        L63:
            r8 = r7
        L64:
            if (r8 != 0) goto L67
            goto L6c
        L67:
            r13 = -1
            int r2 = r8.f29698d
            if (r13 != r2) goto L6e
        L6c:
            r13 = r7
            goto L74
        L6e:
            rq0.n5 r13 = r11.f299026a
            java.lang.Object r13 = r13.R3(r2, r0)
        L74:
            if (r13 != r1) goto L77
            goto L95
        L77:
            r6 = r13
            com.tencent.maas.material.MJMaterialPack r6 = (com.tencent.maas.material.MJMaterialPack) r6
            lo0.k r1 = new lo0.k
            r12.getClass()
            r11.b(r12)
            gp0.c r11 = new gp0.c
            r7 = 0
            gp0.g r8 = gp0.g.f255107a
            r9 = 2
            r10 = 0
            r5 = r11
            r5.<init>(r6, r7, r8, r9, r10)
            lo0.h r12 = new lo0.h
            r12.<init>(r11)
            r1.<init>(r4, r12)
        L95:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: lp0.f.a(lp0.f, gp0.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final h b(gp0.b bVar) {
        if (a.f299013a[bVar.ordinal()] != 1) {
            throw new j();
        }
        h hVar = (h) this.f299028c.getValue();
        return hVar == null ? new h(new gp0.c(null, null, null, 7, null)) : hVar;
    }

    public final void c(gp0.b scene, ConcurrentHashMap initFilterInfoMap) {
        o.g(scene, "scene");
        o.g(initFilterInfoMap, "initFilterInfoMap");
        this.f299028c.setValue(new h(gp0.c.a((gp0.c) b(scene).f298884a, null, null, new gp0.f(initFilterInfoMap), 3, null)));
    }
}
