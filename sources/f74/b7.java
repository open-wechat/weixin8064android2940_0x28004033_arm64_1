package f74;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226621d;

    /* renamed from: e, reason: collision with root package name */
    public int f226622e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f226623f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f226624g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f226625h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(u7 u7Var, byte[] bArr, Context context, Continuation continuation) {
        super(2, continuation);
        this.f226623f = u7Var;
        this.f226624g = bArr;
        this.f226625h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b7(this.f226623f, this.f226624g, this.f226625h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r11 = r15
            uh5.a r12 = uh5.a.f373049d
            int r0 = r11.f226622e
            r8 = 3
            r6 = 2
            oh5.f0 r13 = oh5.f0.f319900a
            r7 = 1
            if (r0 == 0) goto L2e
            if (r0 == r7) goto L28
            if (r0 == r6) goto L1f
            if (r0 != r8) goto L17
            kotlin.ResultKt.throwOnFailure(r16)
            goto La2
        L17:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1f:
            java.lang.Object r0 = r11.f226621d
            bd0.p1 r0 = (bd0.p1) r0
            kotlin.ResultKt.throwOnFailure(r16)
            r1 = r0
            goto L84
        L28:
            kotlin.ResultKt.throwOnFailure(r16)
            r0 = r16
            goto L4c
        L2e:
            kotlin.ResultKt.throwOnFailure(r16)
            f74.f6 r0 = f74.u7.f227023s
            f74.u7 r0 = r11.f226623f
            boolean r0 = r0.v()
            if (r0 != 0) goto L3c
            return r13
        L3c:
            f74.u7 r0 = r11.f226623f
            r1 = 0
            r2 = 0
            r4 = 3
            r5 = 0
            r11.f226622e = r7
            r3 = r15
            java.lang.Object r0 = f74.u7.m(r0, r1, r2, r3, r4, r5)
            if (r0 != r12) goto L4c
            return r12
        L4c:
            r9 = r0
            bd0.p1 r9 = (bd0.p1) r9
            oh5.l r0 = new oh5.l
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r7)
            java.lang.String r2 = "inAudio"
            r0.<init>(r2, r1)
            oh5.l r1 = new oh5.l
            java.lang.String r2 = "finderSleepModeJumpInfo"
            byte[] r3 = r11.f226624g
            r1.<init>(r2, r3)
            oh5.l[] r0 = new oh5.l[]{r0, r1}
            java.util.Map r3 = ph5.c1.k(r0)
            f74.u7 r0 = r11.f226623f
            java.lang.String r2 = "only_refresh"
            r4 = 0
            r7 = 4
            r10 = 0
            r11.f226621d = r9
            r11.f226622e = r6
            r1 = r9
            r5 = r15
            r6 = r7
            r7 = r10
            java.lang.Object r0 = f74.u7.J(r0, r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r12) goto L83
            return r12
        L83:
            r1 = r9
        L84:
            f74.u7 r0 = r11.f226623f
            android.content.Context r2 = r11.f226625h
            f74.f6 r3 = f74.u7.f227023s
            r3 = 0
            boolean r3 = r0.F(r3)
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 60
            r10 = 0
            r14 = 0
            r11.f226621d = r14
            r11.f226622e = r8
            r8 = r15
            f74.u7.O(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r13 != r12) goto La2
            return r12
        La2:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.b7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
