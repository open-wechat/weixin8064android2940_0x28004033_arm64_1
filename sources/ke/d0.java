package ke;

import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f288577e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RenderMode f288578f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f288579g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m0 f288580h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FlutterRenderer f288581i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(boolean z16, RenderMode renderMode, long j16, m0 m0Var, FlutterRenderer flutterRenderer, Continuation continuation) {
        super(2, continuation);
        this.f288577e = z16;
        this.f288578f = renderMode;
        this.f288579g = j16;
        this.f288580h = m0Var;
        this.f288581i = flutterRenderer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f288577e, this.f288578f, this.f288579g, this.f288580h, this.f288581i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f288576d
            io.flutter.embedding.android.RenderMode r2 = r6.f288578f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r1 == 0) goto L19
            if (r1 != r4) goto L11
            kotlin.ResultKt.throwOnFailure(r7)
            goto L53
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L19:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r6.f288577e
            if (r7 == 0) goto L24
            java.util.Objects.toString(r2)
            goto L56
        L24:
            r6.f288576d = r4
            ke.m0 r7 = r6.f288580h
            r7.getClass()
            io.flutter.embedding.engine.renderer.FlutterRenderer r7 = r6.f288581i
            boolean r1 = r7.isDisplayingFlutterUi()
            if (r1 == 0) goto L34
            goto L4f
        L34:
            kotlinx.coroutines.r r1 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r5 = uh5.f.b(r6)
            r1.<init>(r5, r4)
            r1.j()
            ke.i0 r4 = new ke.i0
            r4.<init>(r1, r7)
            r7.addIsDisplayingFlutterUiListener(r4)
            java.lang.Object r7 = r1.i()
            if (r7 != r0) goto L4f
            goto L50
        L4f:
            r7 = r3
        L50:
            if (r7 != r0) goto L53
            return r0
        L53:
            java.util.Objects.toString(r2)
        L56:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ke.d0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
