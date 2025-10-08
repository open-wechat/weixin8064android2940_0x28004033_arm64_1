package a5;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class i extends k0 {

    /* renamed from: e */
    public final a f1050e;

    /* renamed from: f */
    public g0 f1051f;

    /* renamed from: g */
    public boolean f1052g;

    /* renamed from: h */
    public kotlinx.coroutines.z f1053h;

    /* renamed from: i */
    public final List f1054i;

    /* renamed from: j */
    public final /* synthetic */ r f1055j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(r rVar) {
        super(rVar.f1074b);
        this.f1055j = rVar;
        int i16 = rVar.f1075c;
        this.f1050e = i16 > 0 ? new b(i16) : new a0();
        this.f1054i = new ArrayList();
    }

    public final void c() {
        if (this.f1051f == null) {
            r rVar = this.f1055j;
            g0 g0Var = new g0(rVar.f1074b, rVar.f1079g, new h(this));
            this.f1051f = g0Var;
            this.f1052g = false;
            kotlinx.coroutines.l.d(g0Var.f1044b, null, null, new f0(g0Var, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(a5.j r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.i.d(a5.j, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(a5.k r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof a5.d
            if (r0 == 0) goto L13
            r0 = r8
            a5.d r0 = (a5.d) r0
            int r1 = r0.f1023e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1023e = r1
            goto L18
        L13:
            a5.d r0 = new a5.d
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f1022d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f1023e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r7 = r0.f1025g
            a5.i r7 = (a5.i) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4c
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            a5.j r8 = new a5.j
            zk5.y0 r7 = r7.f1063a
            r2 = 2
            r4 = 0
            r5 = 0
            r8.<init>(r7, r5, r2, r4)
            r0.f1025g = r6
            r0.f1023e = r3
            java.lang.Object r7 = r6.d(r8, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            r7 = r6
        L4c:
            r7.c()
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.i.e(a5.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x009e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(a5.n r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof a5.e
            if (r0 == 0) goto L13
            r0 = r9
            a5.e r0 = (a5.e) r0
            int r1 = r0.f1028e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1028e = r1
            goto L18
        L13:
            a5.e r0 = new a5.e
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f1027d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f1028e
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L46
            if (r2 == r3) goto L3a
            if (r2 != r4) goto L32
            java.lang.Object r8 = r0.f1031h
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r2 = r0.f1030g
            a5.n r2 = (a5.n) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7a
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            java.lang.Object r8 = r0.f1031h
            a5.n r8 = (a5.n) r8
            java.lang.Object r2 = r0.f1030g
            a5.i r2 = (a5.i) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5d
        L46:
            kotlin.ResultKt.throwOnFailure(r9)
            a5.r r9 = r7.f1055j
            di5.p r9 = r9.f1077e
            java.lang.Object r2 = r8.f1070a
            r0.f1030g = r7
            r0.f1031h = r8
            r0.f1028e = r3
            java.lang.Object r9 = r9.invoke(r2, r0)
            if (r9 != r1) goto L5c
            return r1
        L5c:
            r2 = r7
        L5d:
            a5.a r9 = r2.f1050e
            r9.a(r8)
            r2.f1052g = r3
            a5.a r9 = r2.f1050e
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L70
            kotlinx.coroutines.z r9 = r8.f1071b
            r2.f1053h = r9
        L70:
            java.util.List r9 = r2.f1054i
            java.util.ArrayList r9 = (java.util.ArrayList) r9
            java.util.Iterator r9 = r9.iterator()
            r2 = r8
            r8 = r9
        L7a:
            boolean r9 = r8.hasNext()
            oh5.f0 r5 = oh5.f0.f319900a
            if (r9 == 0) goto L9e
            java.lang.Object r9 = r8.next()
            a5.j r9 = (a5.j) r9
            r0.f1030g = r2
            r0.f1031h = r8
            r0.f1028e = r4
            r9.f1058b = r3
            zk5.y0 r9 = r9.f1057a
            java.lang.Object r9 = r9.p(r2, r0)
            uh5.a r6 = uh5.a.f373049d
            if (r9 != r6) goto L9b
            r5 = r9
        L9b:
            if (r5 != r1) goto L7a
            return r1
        L9e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.i.f(a5.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(zk5.y0 r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof a5.f
            if (r0 == 0) goto L13
            r0 = r11
            a5.f r0 = (a5.f) r0
            int r1 = r0.f1035e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1035e = r1
            goto L18
        L13:
            a5.f r0 = new a5.f
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f1034d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f1035e
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r11)
            goto L95
        L2a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L32:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.List r11 = r9.f1054i
            r2 = r11
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
            r5 = 0
            r6 = r5
        L40:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L69
            java.lang.Object r7 = r2.next()
            a5.j r7 = (a5.j) r7
            r7.getClass()
            java.lang.String r8 = "channel"
            kotlin.jvm.internal.o.g(r10, r8)
            zk5.y0 r7 = r7.f1057a
            if (r7 != r10) goto L5a
            r7 = r4
            goto L5b
        L5a:
            r7 = r5
        L5b:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L66
            goto L6a
        L66:
            int r6 = r6 + 1
            goto L40
        L69:
            r6 = -1
        L6a:
            if (r6 < 0) goto L95
            r10 = r11
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            r10.remove(r6)
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            boolean r10 = r11.isEmpty()
            if (r10 == 0) goto L95
            a5.r r10 = r9.f1055j
            boolean r10 = r10.f1078f
            if (r10 != 0) goto L95
            a5.g0 r10 = r9.f1051f
            if (r10 == 0) goto L95
            r0.f1035e = r4
            kotlinx.coroutines.q2 r10 = r10.f1043a
            java.lang.Object r10 = kotlinx.coroutines.u2.d(r10, r0)
            uh5.a r11 = uh5.a.f373049d
            if (r10 != r11) goto L91
            goto L92
        L91:
            r10 = r3
        L92:
            if (r10 != r1) goto L95
            return r1
        L95:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.i.g(zk5.y0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object h(a5.q r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a5.i.h(a5.q, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
