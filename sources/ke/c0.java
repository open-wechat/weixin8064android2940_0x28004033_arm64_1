package ke;

import io.flutter.embedding.android.RenderMode;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f288571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RenderMode f288572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f288573g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m0 m0Var, RenderMode renderMode, long j16, Continuation continuation) {
        super(2, continuation);
        this.f288571e = m0Var;
        this.f288572f = renderMode;
        this.f288573g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f288571e, this.f288572f, this.f288573g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f288570d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4a
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            ke.m0 r6 = r5.f288571e
            ke.w r6 = r6.f288651a
            r5.f288570d = r3
            io.flutter.embedding.engine.renderer.RenderSurface r1 = r6.f288714f
            boolean r1 = r1.isAvailableForRendering()
            if (r1 == 0) goto L29
            goto L46
        L29:
            kotlinx.coroutines.r r1 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r4 = uh5.f.b(r5)
            r1.<init>(r4, r3)
            r1.j()
            ke.l0 r3 = new ke.l0
            r3.<init>(r1, r6)
            java.util.concurrent.CopyOnWriteArraySet r6 = r6.f288717i
            r6.add(r3)
            java.lang.Object r6 = r1.i()
            if (r6 != r0) goto L46
            goto L47
        L46:
            r6 = r2
        L47:
            if (r6 != r0) goto L4a
            return r0
        L4a:
            io.flutter.embedding.android.RenderMode r6 = r5.f288572f
            java.util.Objects.toString(r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ke.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
