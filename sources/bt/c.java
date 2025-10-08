package bt;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes4.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f17742d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f17743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f17744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb3.c f17745g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h2 f17746h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, qb3.c cVar, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f17744f = dVar;
        this.f17745g = cVar;
        this.f17746h = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f17744f, this.f17745g, this.f17746h, continuation);
        cVar.f17743e = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f17742d
            oh5.f0 r3 = oh5.f0.f319900a
            kotlinx.coroutines.flow.h2 r4 = r0.f17746h
            qb3.c r5 = r0.f17745g
            r7 = 2
            r8 = 1
            if (r2 == 0) goto L29
            if (r2 == r8) goto L21
            if (r2 != r7) goto L19
            kotlin.ResultKt.throwOnFailure(r17)
            goto L9d
        L19:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L21:
            java.lang.Object r2 = r0.f17743e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            kotlin.ResultKt.throwOnFailure(r17)
            goto L86
        L29:
            kotlin.ResultKt.throwOnFailure(r17)
            java.lang.Object r2 = r0.f17743e
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            bt.d r9 = r0.f17744f
            xn4.w r10 = r9.f17747d
            if (r10 == 0) goto L88
            java.util.LinkedList r11 = r10.k()
            int r11 = r11.size()
            bt.b r12 = new bt.b
            r12.<init>(r10, r9, r2)
            java.lang.String r9 = "request"
            kotlin.jvm.internal.o.g(r5, r9)
            qb3.d r9 = new qb3.d
            r9.<init>(r5)
            r10 = 0
            int r13 = r5.f335199b
            if (r11 <= r13) goto L79
            r14 = r10
        L54:
            java.util.ArrayList r15 = r9.f335204c
            int r7 = r5.f335200c
            if (r14 >= r7) goto L6f
            int r7 = r13 + r14
            int r6 = r13 + r14
            if (r6 >= r11) goto L6b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            java.lang.Object r6 = r12.invoke(r6)
            r15.add(r6)
        L6b:
            int r14 = r14 + 1
            r7 = 2
            goto L54
        L6f:
            int r6 = r15.size()
            if (r6 < r7) goto L76
            r10 = r8
        L76:
            r9.f335203b = r10
            goto L7b
        L79:
            r9.f335203b = r10
        L7b:
            r0.f17743e = r2
            r0.f17742d = r8
            java.lang.Object r2 = r4.emit(r9, r0)
            if (r2 != r1) goto L86
            return r1
        L86:
            r2 = r3
            goto L89
        L88:
            r2 = 0
        L89:
            if (r2 != 0) goto L9d
            qb3.d r2 = new qb3.d
            r2.<init>(r5)
            r5 = 0
            r0.f17743e = r5
            r5 = 2
            r0.f17742d = r5
            java.lang.Object r2 = r4.emit(r2, r0)
            if (r2 != r1) goto L9d
            return r1
        L9d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: bt.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
