package f74;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class l7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226825d;

    /* renamed from: e, reason: collision with root package name */
    public int f226826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f226827f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f226828g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f226829h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ byte[] f226830i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f226831m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(u7 u7Var, byte[] bArr, String str, byte[] bArr2, Context context, Continuation continuation) {
        super(2, continuation);
        this.f226827f = u7Var;
        this.f226828g = bArr;
        this.f226829h = str;
        this.f226830i = bArr2;
        this.f226831m = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l7(this.f226827f, this.f226828g, this.f226829h, this.f226830i, this.f226831m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c5 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r9 = r19
            uh5.a r10 = uh5.a.f373049d
            int r0 = r9.f226826e
            oh5.f0 r11 = oh5.f0.f319900a
            r8 = 3
            r1 = 2
            r12 = 1
            if (r0 == 0) goto L34
            if (r0 == r12) goto L29
            if (r0 == r1) goto L20
            if (r0 != r8) goto L18
            kotlin.ResultKt.throwOnFailure(r20)
            goto Lc5
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L20:
            java.lang.Object r0 = r9.f226825d
            bd0.p1 r0 = (bd0.p1) r0
            kotlin.ResultKt.throwOnFailure(r20)
            goto La0
        L29:
            java.lang.Object r0 = r9.f226825d
            f74.u7 r0 = (f74.u7) r0
            kotlin.ResultKt.throwOnFailure(r20)
            r2 = r20
        L32:
            r13 = r0
            goto L4d
        L34:
            kotlin.ResultKt.throwOnFailure(r20)
            f74.f6 r0 = f74.u7.f227023s
            f74.u7 r0 = r9.f226827f
            boolean r2 = r0.v()
            if (r2 != 0) goto L42
            return r11
        L42:
            r9.f226825d = r0
            r9.f226826e = r12
            java.lang.Object r2 = r0.N(r9)
            if (r2 != r10) goto L32
            return r10
        L4d:
            r14 = r2
            bd0.q r14 = (bd0.q) r14
            r15 = 0
            r16 = 0
            r17 = 6
            r18 = 0
            bd0.p1 r13 = f74.u7.s(r13, r14, r15, r16, r17, r18)
            oh5.l[] r0 = new oh5.l[r8]
            oh5.l r2 = new oh5.l
            java.lang.String r3 = "discoverLineBuffer"
            byte[] r4 = r9.f226828g
            r2.<init>(r3, r4)
            r3 = 0
            r0[r3] = r2
            oh5.l r2 = new oh5.l
            java.lang.String r3 = "finderUsername"
            java.lang.String r4 = r9.f226829h
            r2.<init>(r3, r4)
            r0[r12] = r2
            oh5.l r2 = new oh5.l
            byte[] r3 = r9.f226830i
            if (r3 == 0) goto L7b
            goto L7d
        L7b:
            java.lang.String r3 = ""
        L7d:
            java.lang.String r4 = "sessionBuffer"
            r2.<init>(r4, r3)
            r0[r1] = r2
            java.util.Map r3 = ph5.c1.k(r0)
            f74.u7 r0 = r9.f226827f
            java.lang.String r2 = "profile_music_tab_more"
            r4 = 0
            r6 = 4
            r7 = 0
            r9.f226825d = r13
            r9.f226826e = r1
            r1 = r13
            r5 = r19
            java.lang.Object r0 = f74.u7.J(r0, r1, r2, r3, r4, r5, r6, r7)
            if (r0 != r10) goto L9f
            return r10
        L9f:
            r0 = r13
        La0:
            v84.b r1 = new v84.b
            r1.<init>(r12)
            java.util.List r1 = ph5.b0.c(r1)
            r0.a(r1)
            android.content.Context r1 = r9.f226831m
            com.tencent.mm.flutter.ui.FlutterPageStyle r2 = f74.u7.f227024t
            r3 = 0
            r4 = 0
            r5 = 0
            r7 = 28
            r12 = 0
            r6 = 0
            r9.f226825d = r6
            r9.f226826e = r8
            r6 = r19
            r8 = r12
            java.lang.Object r0 = bd0.p1.u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r10) goto Lc5
            return r10
        Lc5:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.l7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
