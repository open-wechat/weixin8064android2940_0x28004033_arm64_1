package y62;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ix extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430941d;

    /* renamed from: e, reason: collision with root package name */
    public int f430942e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f430943f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f430944g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ sx f430945h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix(List list, sx sxVar, Continuation continuation) {
        super(2, continuation);
        this.f430944g = list;
        this.f430945h = sxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        ix ixVar = new ix(this.f430944g, this.f430945h, continuation);
        ixVar.f430943f = obj;
        return ixVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ix) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x007b -> B:19:0x0081). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f430942e
            r2 = 1
            if (r1 == 0) goto L22
            if (r1 != r2) goto L1a
            java.lang.Object r1 = r11.f430941d
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r3 = r11.f430943f
            kotlin.jvm.internal.c0 r3 = (kotlin.jvm.internal.c0) r3
            kotlin.ResultKt.throwOnFailure(r12)
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r11
            goto L81
        L1a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L22:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.f430943f
            kotlinx.coroutines.x0 r12 = (kotlinx.coroutines.x0) r12
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r3 = r11.f430944g
            java.util.Iterator r9 = r3.iterator()
        L34:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L55
            java.lang.Object r3 = r9.next()
            wq4.jr4 r3 = (wq4.jr4) r3
            r4 = 0
            r5 = 0
            y62.hx r6 = new y62.hx
            r7 = 0
            y62.sx r8 = r11.f430945h
            r6.<init>(r3, r8, r7)
            r7 = 3
            r8 = 0
            r3 = r12
            kotlinx.coroutines.e1 r3 = kotlinx.coroutines.l.b(r3, r4, r5, r6, r7, r8)
            r1.add(r3)
            goto L34
        L55:
            kotlin.jvm.internal.c0 r12 = new kotlin.jvm.internal.c0
            r12.<init>()
            r12.f292771d = r2
            java.util.Iterator r1 = r1.iterator()
            r3 = r12
            r12 = r11
        L62:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L8b
            java.lang.Object r4 = r1.next()
            kotlinx.coroutines.e1 r4 = (kotlinx.coroutines.e1) r4
            r12.f430943f = r3
            r12.f430941d = r1
            r12.f430942e = r2
            java.lang.Object r4 = r4.f(r12)
            if (r4 != r0) goto L7b
            return r0
        L7b:
            r10 = r0
            r0 = r12
            r12 = r4
            r4 = r3
            r3 = r1
            r1 = r10
        L81:
            if (r12 != 0) goto L86
            r12 = 0
            r4.f292771d = r12
        L86:
            r12 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            goto L62
        L8b:
            boolean r12 = r3.f292771d
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ix.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
