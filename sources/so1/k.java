package so1;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class k implements po1.c {

    /* renamed from: a, reason: collision with root package name */
    public final th5.l f357710a;

    /* renamed from: b, reason: collision with root package name */
    public final uo1.e f357711b;

    /* renamed from: c, reason: collision with root package name */
    public final yo1.j f357712c;

    /* renamed from: d, reason: collision with root package name */
    public final List f357713d;

    /* renamed from: e, reason: collision with root package name */
    public final zo1.a f357714e;

    /* renamed from: f, reason: collision with root package name */
    public final xo1.d f357715f;

    /* renamed from: g, reason: collision with root package name */
    public final vo1.d f357716g;

    public k(th5.l glCoroutineContext, uo1.e renderTargetHolder, yo1.j textureManager) {
        kotlin.jvm.internal.o.g(glCoroutineContext, "glCoroutineContext");
        kotlin.jvm.internal.o.g(renderTargetHolder, "renderTargetHolder");
        kotlin.jvm.internal.o.g(textureManager, "textureManager");
        this.f357710a = glCoroutineContext;
        this.f357711b = renderTargetHolder;
        this.f357712c = textureManager;
        ArrayList arrayList = new ArrayList();
        this.f357713d = arrayList;
        zo1.a aVar = new zo1.a();
        arrayList.add(aVar);
        this.f357714e = aVar;
        xo1.d dVar = new xo1.d();
        arrayList.add(dVar);
        this.f357715f = dVar;
        vo1.d dVar2 = new vo1.d();
        arrayList.add(dVar2);
        this.f357716g = dVar2;
        arrayList.add(new wo1.a());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // po1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof so1.h
            if (r0 == 0) goto L13
            r0 = r8
            so1.h r0 = (so1.h) r0
            int r1 = r0.f357702g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f357702g = r1
            goto L18
        L13:
            so1.h r0 = new so1.h
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f357700e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f357702g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r2 = r0.f357699d
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5a
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            java.lang.Object r2 = r0.f357699d
            so1.k r2 = (so1.k) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L53
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 0
            java.lang.String r2 = "MicroMsg.MTR.GLDispatchMTRTask"
            java.lang.String r6 = "init: "
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r8)
            r0.f357699d = r7
            r0.f357702g = r5
            if (r3 != r1) goto L52
            return r1
        L52:
            r2 = r7
        L53:
            java.util.List r8 = r2.f357713d
            java.util.Iterator r8 = r8.iterator()
            r2 = r8
        L5a:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L71
            java.lang.Object r8 = r2.next()
            po1.c r8 = (po1.c) r8
            r0.f357699d = r2
            r0.f357702g = r4
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L5a
            return r1
        L71:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: so1.k.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // po1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof so1.i
            if (r0 == 0) goto L13
            r0 = r8
            so1.i r0 = (so1.i) r0
            int r1 = r0.f357706g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f357706g = r1
            goto L18
        L13:
            so1.i r0 = new so1.i
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f357704e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f357706g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L38
            if (r2 != r4) goto L30
            java.lang.Object r2 = r0.f357703d
            java.util.Iterator r2 = (java.util.Iterator) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5b
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L38:
            java.lang.Object r2 = r0.f357703d
            so1.k r2 = (so1.k) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L54
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 0
            java.lang.String r2 = "MicroMsg.MTR.GLDispatchMTRTask"
            java.lang.String r6 = "release: "
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r8)
            r0.f357703d = r7
            r0.f357706g = r5
            if (r3 != r1) goto L53
            return r1
        L53:
            r2 = r7
        L54:
            java.util.List r8 = r2.f357713d
            java.util.Iterator r8 = r8.iterator()
            r2 = r8
        L5b:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L72
            java.lang.Object r8 = r2.next()
            po1.c r8 = (po1.c) r8
            r0.f357703d = r2
            r0.f357706g = r4
            java.lang.Object r8 = r8.b(r0)
            if (r8 != r1) goto L5b
            return r1
        L72:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: so1.k.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // po1.c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(so1.o r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: so1.k.c(so1.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object e(String str, di5.p pVar, Continuation continuation) {
        uo1.b bVarA = this.f357711b.a(str);
        if (bVarA == null) {
            return null;
        }
        to1.l lVar = to1.m.f366161e;
        return kotlinx.coroutines.l.g(this.f357710a.plus(new to1.m(new to1.i(bVarA))), new j(pVar, bVarA, null), continuation);
    }
}
