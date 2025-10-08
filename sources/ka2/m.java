package ka2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f287957d;

    /* renamed from: e */
    public int f287958e;

    /* renamed from: f */
    public final /* synthetic */ w f287959f;

    /* renamed from: g */
    public final /* synthetic */ int f287960g;

    /* renamed from: h */
    public final /* synthetic */ int f287961h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f287962i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(w wVar, int i16, int i17, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f287959f = wVar;
        this.f287960g = i16;
        this.f287961h = i17;
        this.f287962i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f287959f, this.f287960g, this.f287961h, this.f287962i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00c7  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f287958e
            di5.l r3 = r0.f287962i
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L34
            if (r2 == r7) goto L2e
            if (r2 == r5) goto L25
            if (r2 != r4) goto L1d
            java.lang.Object r1 = r0.f287957d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r19)
            goto Le1
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            java.lang.Object r2 = r0.f287957d
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r19)
            goto Lbf
        L2e:
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L9b
        L34:
            kotlin.ResultKt.throwOnFailure(r19)
            wq4.fa2 r2 = new wq4.fa2
            r2.<init>()
            wq4.hu1 r8 = new wq4.hu1
            r8.<init>()
            int r9 = r0.f287960g
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r10 = 0
            r8.set(r10, r9)
            int r9 = r0.f287961h
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.set(r7, r9)
            r2.set(r10, r8)
            wq4.ms0 r8 = new wq4.ms0
            r8.<init>()
            r9 = 18
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.set(r10, r9)
            byte[] r2 = r2.toByteArray()
            com.tencent.mm.protobuf.g r2 = com.tencent.mm.protobuf.g.b(r2)
            r8.set(r7, r2)
            rb2.f1 r2 = new rb2.f1
            ka2.w r9 = r0.f287959f
            java.lang.Class<zd2.x0> r11 = zd2.x0.class
            androidx.lifecycle.c1 r12 = r9.P0(r11)
            zd2.x0 r12 = (zd2.x0) r12
            wq4.jp1 r12 = r12.f444317q
            long r12 = r12.getLong(r10)
            androidx.lifecycle.c1 r9 = r9.P0(r11)
            zd2.x0 r9 = (zd2.x0) r9
            long r14 = r9.f444313m
            r16 = 1
            r11 = r2
            r17 = r8
            r11.<init>(r12, r14, r16, r17)
            r0.f287958e = r7
            java.lang.Object r2 = m82.g.c(r2, r6, r0, r7, r6)
            if (r2 != r1) goto L9b
            return r1
        L9b:
            m82.h r2 = (m82.h) r2
            kotlinx.coroutines.o0 r7 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r7 = kotlinx.coroutines.internal.b0.f293133a
            boolean r8 = r2 instanceof m82.i
            if (r8 == 0) goto Lbf
            if (r7 != 0) goto Laf
            th5.l r7 = r2.f303344a
            if (r7 != 0) goto Laf
            th5.l r7 = r18.getContext()
        Laf:
            ka2.l r8 = new ka2.l
            r8.<init>(r2, r6, r3)
            r0.f287957d = r2
            r0.f287958e = r5
            java.lang.Object r5 = kotlinx.coroutines.l.g(r7, r8, r0)
            if (r5 != r1) goto Lbf
            return r1
        Lbf:
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r5 = kotlinx.coroutines.internal.b0.f293133a
            boolean r7 = r2 instanceof m82.b
            if (r7 == 0) goto Le1
            if (r5 != 0) goto Ld1
            th5.l r5 = r2.f303344a
            if (r5 != 0) goto Ld1
            th5.l r5 = r18.getContext()
        Ld1:
            ka2.k r7 = new ka2.k
            r7.<init>(r2, r6, r3)
            r0.f287957d = r2
            r0.f287958e = r4
            java.lang.Object r2 = kotlinx.coroutines.l.g(r5, r7, r0)
            if (r2 != r1) goto Le1
            return r1
        Le1:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
