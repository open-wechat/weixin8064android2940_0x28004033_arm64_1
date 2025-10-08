package ol2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes11.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f320459d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f320460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f320461f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, Continuation continuation) {
        super(2, continuation);
        this.f320461f = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f320461f, continuation);
        cVar.f320460e = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0066 -> B:18:0x0069). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f320459d
            java.lang.String r2 = "AvgPowerConsumeCollector"
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            java.lang.Object r1 = r10.f320460e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r10
            goto L69
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.f320460e
            kotlinx.coroutines.x0 r11 = (kotlinx.coroutines.x0) r11
            r1 = r11
            r11 = r10
        L26:
            boolean r5 = kotlinx.coroutines.y0.h(r1)
            if (r5 == 0) goto L9f
            ug.c r5 = new ug.c
            java.lang.String r6 = "Live"
            r5.<init>(r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "new, profiler"
            r6.<init>(r7)
            ol2.f r7 = r11.f320461f
            ug.c r8 = r7.f320470d
            if (r8 == 0) goto L48
            java.lang.Integer r9 = new java.lang.Integer
            int r8 = r8.f372745b
            r9.<init>(r8)
            goto L49
        L48:
            r9 = r4
        L49:
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r4)
            r5.d()
            r7.f320470d = r5
            int r5 = r7.f320481o
            long r5 = (long) r5
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r7
            r11.f320460e = r1
            r11.f320459d = r3
            java.lang.Object r5 = kotlinx.coroutines.j1.b(r5, r11)
            if (r5 != r0) goto L69
            return r0
        L69:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "finish, profiler"
            r5.<init>(r6)
            ol2.f r6 = r11.f320461f
            ug.c r7 = r6.f320470d
            if (r7 == 0) goto L7e
            java.lang.Integer r8 = new java.lang.Integer
            int r7 = r7.f372745b
            r8.<init>(r7)
            goto L7f
        L7e:
            r8 = r4
        L7f:
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r4)
            ug.c r5 = r6.f320470d
            if (r5 == 0) goto L26
            yg.c1 r5 = r5.c()
            if (r5 == 0) goto L26
            java.lang.Class<bh.g> r7 = bh.g.class
            yg.o2 r7 = r5.t(r7)
            if (r7 == 0) goto L26
            ol2.f.c(r6, r5, r7)
            goto L26
        L9f:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: ol2.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
