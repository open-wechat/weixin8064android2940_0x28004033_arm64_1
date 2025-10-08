package h82;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;

/* loaded from: classes14.dex */
public final class x {

    /* renamed from: a */
    public static final x f259883a = new x();

    /* renamed from: b */
    public static final String f259884b = vj0.b.h() + "live/gestures_0/";

    /* renamed from: c */
    public static final oh5.g f259885c = oh5.h.a(c.f259816d);

    /* renamed from: d */
    public static final kotlinx.coroutines.sync.d f259886d = kotlinx.coroutines.sync.l.a(false, 1, null);

    /* renamed from: e */
    public static final Map f259887e;

    static {
        if (a3.q()) {
            ah0.v.J(null, f.f259823d);
        }
        f259887e = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(java.lang.String r12, java.lang.String r13, boolean r14, kotlin.coroutines.Continuation r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h82.x.a(java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r18, java.lang.String r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h82.x.b(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(wq4.rk1 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof h82.j
            if (r0 == 0) goto L13
            r0 = r10
            h82.j r0 = (h82.j) r0
            int r1 = r0.f259837h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f259837h = r1
            goto L18
        L13:
            h82.j r0 = new h82.j
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f259835f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f259837h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r9 = r0.f259834e
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r0 = r0.f259833d
            wq4.rk1 r0 = (wq4.rk1) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6f
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            java.lang.Object r9 = r0.f259834e
            wq4.rk1 r9 = (wq4.rk1) r9
            java.lang.Object r2 = r0.f259833d
            h82.x r2 = (h82.x) r2
            kotlin.ResultKt.throwOnFailure(r10)
            goto L5c
        L46:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 3
            java.lang.String r10 = r9.getString(r10)
            r0.f259833d = r8
            r0.f259834e = r9
            r0.f259837h = r4
            java.lang.Object r10 = r8.g(r10, r0)
            if (r10 != r1) goto L5b
            return r1
        L5b:
            r2 = r8
        L5c:
            java.lang.String r10 = (java.lang.String) r10
            r0.f259833d = r9
            r0.f259834e = r10
            r0.f259837h = r3
            java.lang.Object r0 = r2.h(r10, r0)
            if (r0 != r1) goto L6b
            return r1
        L6b:
            r7 = r0
            r0 = r9
            r9 = r10
            r10 = r7
        L6f:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r1 = 0
            if (r10 == 0) goto Lbe
            r10 = 11
            long r2 = r0.getLong(r10)
            int r10 = qa5.i.f334114a
            r4 = 2014100(0x1ebb94, float:2.822355E-39)
            if (r10 != 0) goto L87
            qa5.i.f334114a = r4
        L87:
            int r10 = qa5.i.f334114a
            long r5 = (long) r10
            int r10 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r10 > 0) goto Lb8
            int r10 = qa5.i.f334114a
            if (r10 != 0) goto L94
            qa5.i.f334114a = r4
        L94:
            int r10 = qa5.i.f334114a
            long r2 = (long) r10
            r10 = 12
            long r4 = r0.getLong(r10)
            int r10 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r10 > 0) goto Lb8
            h82.a r1 = new h82.a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            java.lang.String r9 = "/lua"
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r1.<init>(r9)
            goto Lbe
        Lb8:
            h82.a r9 = new h82.a
            r9.<init>(r1)
            r1 = r9
        Lbe:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: h82.x.c(wq4.rk1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(wq4.rk1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof h82.k
            if (r0 == 0) goto L13
            r0 = r8
            h82.k r0 = (h82.k) r0
            int r1 = r0.f259841g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f259841g = r1
            goto L18
        L13:
            h82.k r0 = new h82.k
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f259839e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f259841g
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L3e
            if (r2 == r3) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r7 = r0.f259838d
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            java.lang.Object r7 = r0.f259838d
            h82.x r7 = (h82.x) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L51
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.String r7 = r7.getString(r4)
            r0.f259838d = r6
            r0.f259841g = r3
            java.lang.Object r8 = r6.g(r7, r0)
            if (r8 != r1) goto L50
            return r1
        L50:
            r7 = r6
        L51:
            java.lang.String r8 = (java.lang.String) r8
            r0.f259838d = r8
            r0.f259841g = r4
            java.lang.Object r7 = r7.h(r8, r0)
            if (r7 != r1) goto L5e
            return r1
        L5e:
            r5 = r8
            r8 = r7
            r7 = r5
        L61:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto La2
            h82.b r8 = new h82.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r1 = "/color.png"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            java.lang.String r2 = "/darkmode.png"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r7)
            java.lang.String r7 = "/lightmode.png"
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r8.<init>(r0, r1, r7)
            goto La3
        La2:
            r8 = 0
        La3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: h82.x.d(wq4.rk1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c6 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(wq4.rk1 r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof h82.l
            if (r0 == 0) goto L13
            r0 = r9
            h82.l r0 = (h82.l) r0
            int r1 = r0.f259845g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f259845g = r1
            goto L18
        L13:
            h82.l r0 = new h82.l
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f259843e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f259845g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r8 = r0.f259842d
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L62
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            java.lang.Object r8 = r0.f259842d
            h82.x r8 = (h82.x) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L52
        L3e:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 6
            java.lang.String r8 = r8.getString(r9)
            r0.f259842d = r7
            r0.f259845g = r4
            java.lang.Object r9 = r7.g(r8, r0)
            if (r9 != r1) goto L51
            return r1
        L51:
            r8 = r7
        L52:
            java.lang.String r9 = (java.lang.String) r9
            r0.f259842d = r9
            r0.f259845g = r3
            java.lang.Object r8 = r8.h(r9, r0)
            if (r8 != r1) goto L5f
            return r1
        L5f:
            r6 = r9
            r9 = r8
            r8 = r6
        L62:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto Lc6
            h82.d r9 = new h82.d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r1 = "/gifting.pag"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r2 = "/primary.pag"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r3 = "/sound.mp3"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r4 = "/primary-lua"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            java.lang.String r8 = "/gifting-lua"
            r0.append(r8)
            java.lang.String r5 = r0.toString()
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            goto Lc7
        Lc6:
            r9 = 0
        Lc7:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: h82.x.e(wq4.rk1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0081 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(wq4.rk1 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof h82.m
            if (r0 == 0) goto L13
            r0 = r8
            h82.m r0 = (h82.m) r0
            int r1 = r0.f259849g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f259849g = r1
            goto L18
        L13:
            h82.m r0 = new h82.m
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f259847e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f259849g
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r7 = r0.f259846d
            java.lang.String r7 = (java.lang.String) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            java.lang.Object r7 = r0.f259846d
            h82.x r7 = (h82.x) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L52
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = 5
            java.lang.String r7 = r7.getString(r8)
            r0.f259846d = r6
            r0.f259849g = r4
            java.lang.Object r8 = r6.g(r7, r0)
            if (r8 != r1) goto L51
            return r1
        L51:
            r7 = r6
        L52:
            java.lang.String r8 = (java.lang.String) r8
            r0.f259846d = r8
            r0.f259849g = r3
            java.lang.Object r7 = r7.h(r8, r0)
            if (r7 != r1) goto L5f
            return r1
        L5f:
            r5 = r8
            r8 = r7
            r7 = r5
        L62:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L81
            h82.e r8 = new h82.e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = "/tips-icon.png"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r8.<init>(r7)
            goto L82
        L81:
            r8 = 0
        L82:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: h82.x.f(wq4.rk1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object g(String str, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new n(str, null), continuation);
    }

    public final Object h(String str, Continuation continuation) {
        return kotlinx.coroutines.l.g(p1.f293216c, new p(str, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0013  */
    /* JADX WARN: Type inference failed for: r8v13, types: [kotlinx.coroutines.sync.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(java.util.List r8, boolean r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r10 instanceof h82.q
            if (r0 == 0) goto L13
            r0 = r10
            h82.q r0 = (h82.q) r0
            int r1 = r0.f259858i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f259858i = r1
            goto L18
        L13:
            h82.q r0 = new h82.q
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f259856g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f259858i
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L34
            java.lang.Object r8 = r0.f259853d
            kotlinx.coroutines.sync.d r8 = (kotlinx.coroutines.sync.d) r8
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L31
            goto L96
        L31:
            r9 = move-exception
            goto La2
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3c:
            boolean r9 = r0.f259855f
            java.lang.Object r8 = r0.f259854e
            kotlinx.coroutines.sync.d r8 = (kotlinx.coroutines.sync.d) r8
            java.lang.Object r2 = r0.f259853d
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r8
            r8 = r2
            goto L62
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlinx.coroutines.sync.d r10 = h82.x.f259886d
            r0.f259853d = r8
            r0.f259854e = r10
            r0.f259855f = r9
            r0.f259858i = r5
            kotlinx.coroutines.sync.k r10 = (kotlinx.coroutines.sync.k) r10
            java.lang.Object r2 = r10.b(r6, r0)
            if (r2 != r1) goto L62
            return r1
        L62:
            if (r9 == 0) goto L65
            goto L66
        L65:
            r5 = 0
        L66:
            r0.f259853d = r10     // Catch: java.lang.Throwable -> La0
            r0.f259854e = r6     // Catch: java.lang.Throwable -> La0
            r0.f259858i = r4     // Catch: java.lang.Throwable -> La0
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "#refreshInner newGestures.size="
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L9e
            int r2 = r8.size()     // Catch: java.lang.Throwable -> L9e
            r9.append(r2)     // Catch: java.lang.Throwable -> L9e
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L9e
            java.lang.String r2 = "FinderGesturesFilesManager"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r6)     // Catch: java.lang.Throwable -> L9e
            kotlinx.coroutines.o0 r9 = kotlinx.coroutines.p1.f293216c     // Catch: java.lang.Throwable -> L9e
            h82.v r2 = new h82.v     // Catch: java.lang.Throwable -> L9e
            r2.<init>(r8, r5, r6)     // Catch: java.lang.Throwable -> L9e
            java.lang.Object r8 = kotlinx.coroutines.l.g(r9, r2, r0)     // Catch: java.lang.Throwable -> L9e
            if (r8 != r1) goto L91
            goto L92
        L91:
            r8 = r3
        L92:
            if (r8 != r1) goto L95
            return r1
        L95:
            r8 = r10
        L96:
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r6)
            return r3
        L9c:
            r9 = r8
            goto La1
        L9e:
            r8 = move-exception
            goto L9c
        La0:
            r9 = move-exception
        La1:
            r8 = r10
        La2:
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            r8.d(r6)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: h82.x.i(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
