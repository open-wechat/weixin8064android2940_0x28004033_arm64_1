package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f334815d;

    /* renamed from: e, reason: collision with root package name */
    public Object f334816e;

    /* renamed from: f, reason: collision with root package name */
    public int f334817f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f334818g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z52.h f334819h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f334820i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(z52.h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f334819h = hVar;
        this.f334820i = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.lang.String r9, di5.l r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof qb2.p6
            if (r0 == 0) goto L13
            r0 = r11
            qb2.p6 r0 = (qb2.p6) r0
            int r1 = r0.f334779f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f334779f = r1
            goto L18
        L13:
            qb2.p6 r0 = new qb2.p6
            r0.<init>(r11)
        L18:
            r4 = r0
            java.lang.Object r11 = r4.f334778e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f334779f
            r7 = 0
            r8 = 1
            if (r1 == 0) goto L36
            if (r1 != r8) goto L2e
            java.lang.Object r9 = r4.f334777d
            r10 = r9
            di5.l r10 = (di5.l) r10
            kotlin.ResultKt.throwOnFailure(r11)
            goto L75
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            kotlin.ResultKt.throwOnFailure(r11)
            qb2.w6 r11 = qb2.w6.f335063a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r1 = "syncGiftResourceFromMsg download "
            r11.<init>(r1)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            r1 = 0
            java.lang.String r2 = "Finder.FinderLiveGiftLoader"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r11, r1)
            if (r9 == 0) goto L5a
            int r11 = r9.length()
            if (r11 != 0) goto L58
            goto L5a
        L58:
            r11 = r7
            goto L5b
        L5a:
            r11 = r8
        L5b:
            if (r11 == 0) goto L60
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        L60:
            pe2.d r11 = pe2.d.f326752a
            yi.j r1 = r11.c()
            r3 = 0
            r5 = 2
            r6 = 0
            r4.f334777d = r10
            r4.f334779f = r8
            r2 = r9
            java.lang.Object r11 = yi.j.b(r1, r2, r3, r4, r5, r6)
            if (r11 != r0) goto L75
            return r0
        L75:
            org.libpag.PAGFile r11 = (org.libpag.PAGFile) r11
            if (r11 == 0) goto L7e
            if (r10 == 0) goto L7e
            r10.invoke(r11)
        L7e:
            if (r11 == 0) goto L81
            r7 = r8
        L81:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.q6.a(java.lang.String, di5.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object f(String str, di5.l lVar, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        return a(str, lVar, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q6 q6Var = new q6(this.f334819h, this.f334820i, continuation);
        q6Var.f334818g = obj;
        return q6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00e0 -> B:22:0x00e4). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.q6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
