package kb2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f288106d;

    /* renamed from: e */
    public int f288107e;

    /* renamed from: f */
    public final /* synthetic */ s f288108f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(s sVar, Continuation continuation) {
        super(2, continuation);
        this.f288108f = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f288108f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0096  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f288107e
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            kb2.s r6 = r10.f288108f
            if (r1 == 0) goto L2f
            if (r1 == r5) goto L2b
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r10.f288106d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lae
        L1b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L23:
            java.lang.Object r1 = r10.f288106d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L92
        L2b:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L73
        L2f:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r1 = "closeMicIntercom "
            r11.<init>(r1)
            java.lang.String r1 = r6.f288135v
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            java.lang.String r1 = "FinderLiveMicIntercomBo"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r11, r4)
            jb2.a r11 = r6.f288136w
            jb2.e r1 = new jb2.e
            java.lang.Class<zd2.v0> r7 = zd2.v0.class
            androidx.lifecycle.c1 r8 = r6.P0(r7)
            zd2.v0 r8 = (zd2.v0) r8
            java.lang.String r8 = r8.k5()
            if (r8 != 0) goto L5b
            java.lang.String r8 = ""
        L5b:
            androidx.lifecycle.c1 r7 = r6.P0(r7)
            zd2.v0 r7 = (zd2.v0) r7
            java.lang.String r7 = r7.f444185n
            java.lang.String r9 = r6.f288135v
            r1.<init>(r5, r8, r7, r9)
            r10.f288107e = r5
            jb2.f r11 = (jb2.f) r11
            java.lang.Object r11 = r11.a(r1, r10)
            if (r11 != r0) goto L73
            return r0
        L73:
            r1 = r11
            m82.h r1 = (m82.h) r1
            boolean r11 = r1 instanceof m82.i
            if (r11 == 0) goto L92
            th5.l r11 = r1.f303344a
            if (r11 != 0) goto L82
            th5.l r11 = r10.getContext()
        L82:
            kb2.d r5 = new kb2.d
            r5.<init>(r1, r4, r6)
            r10.f288106d = r1
            r10.f288107e = r3
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r5, r10)
            if (r11 != r0) goto L92
            return r0
        L92:
            boolean r11 = r1 instanceof m82.b
            if (r11 == 0) goto Lae
            th5.l r11 = r1.f303344a
            if (r11 != 0) goto L9e
            th5.l r11 = r10.getContext()
        L9e:
            kb2.c r3 = new kb2.c
            r3.<init>(r1, r4)
            r10.f288106d = r1
            r10.f288107e = r2
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r3, r10)
            if (r11 != r0) goto Lae
            return r0
        Lae:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kb2.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
