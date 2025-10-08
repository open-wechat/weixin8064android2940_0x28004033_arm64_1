package vj2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f383446d;

    /* renamed from: e, reason: collision with root package name */
    public int f383447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f383448f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f383449g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f383450h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f383451i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f383452m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, int i16, int i17, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f383448f = str;
        this.f383449g = i16;
        this.f383450h = i17;
        this.f383451i = z16;
        this.f383452m = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f383448f, this.f383449g, this.f383450h, this.f383451i, this.f383452m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f383447e
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r9)
            goto La7
        L12:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1a:
            java.lang.Object r1 = r8.f383446d
            hi3.m r1 = (hi3.m) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3d
        L22:
            kotlin.ResultKt.throwOnFailure(r9)
            hi3.m r1 = new hi3.m
            java.lang.String r9 = r8.f383448f
            r1.<init>(r9, r4, r4)
            vj2.u r9 = vj2.u.f383463a
            int r5 = r8.f383449g
            int r6 = r8.f383450h
            r8.f383446d = r1
            r8.f383447e = r3
            java.lang.Object r9 = r9.g(r5, r6, r1, r8)
            if (r9 != r0) goto L3d
            return r0
        L3d:
            oh5.l r9 = (oh5.l) r9
            java.lang.Object r9 = r9.f319907d
            hi3.q r9 = (hi3.q) r9
            boolean r3 = r8.f383451i
            if (r3 == 0) goto La7
            java.util.Map r3 = vj2.u.f383470h
            int r5 = r8.f383449g
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            java.util.HashMap r3 = (java.util.HashMap) r3
            java.lang.Object r3 = r3.get(r6)
            java.util.Map r3 = (java.util.Map) r3
            if (r3 == 0) goto L70
            vj2.d r5 = new vj2.d
            long r6 = r9.f261971a
            r5.<init>(r6, r1)
            java.lang.Object r9 = r3.get(r5)
            vj2.a r9 = (vj2.a) r9
            if (r9 == 0) goto L70
            vj2.b r9 = r9.f383383b
            if (r9 == 0) goto L70
            java.util.List r9 = r9.f383386c
            goto L71
        L70:
            r9 = r4
        L71:
            if (r9 == 0) goto La4
            java.lang.String r1 = r8.f383448f
            java.util.Iterator r9 = r9.iterator()
        L79:
            boolean r3 = r9.hasNext()
            if (r3 == 0) goto L8f
            java.lang.Object r3 = r9.next()
            r5 = r3
            hi3.o r5 = (hi3.o) r5
            java.lang.String r5 = r5.f261957b
            boolean r5 = kotlin.jvm.internal.o.b(r5, r1)
            if (r5 == 0) goto L79
            goto L90
        L8f:
            r3 = r4
        L90:
            hi3.o r3 = (hi3.o) r3
            if (r3 != 0) goto L95
            goto La4
        L95:
            vj2.u r9 = vj2.u.f383463a
            boolean r1 = r8.f383452m
            r8.f383446d = r4
            r8.f383447e = r2
            java.lang.Object r9 = r9.e(r3, r1, r8)
            if (r9 != r0) goto La7
            return r0
        La4:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        La7:
            java.lang.Object r9 = vj2.u.f383465c
            java.lang.String r0 = r8.f383448f
            monitor-enter(r9)
            java.util.Map r1 = vj2.u.f383466d     // Catch: java.lang.Throwable -> Lb5
            r1.remove(r0)     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r9)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        Lb5:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vj2.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
