package dt;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes15.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f215929d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f215930e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ rs.b f215931f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(View view, rs.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f215930e = view;
        this.f215931f = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f215930e, this.f215931f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b4 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f215929d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lb5
        L10:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L18:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Class<ox.o1> r14 = ox.o1.class
            bv4.m r14 = bv4.n0.c(r14)
            ox.o1 r14 = (ox.o1) r14
            android.view.View r1 = r13.f215930e
            android.content.Context r5 = r1.getContext()
            java.lang.String r1 = "getContext(...)"
            kotlin.jvm.internal.o.f(r5, r1)
            rs.b r1 = r13.f215931f
            java.lang.String r8 = r1.f348871f
            xn4.h r1 = r1.f348870e
            r13.f215929d = r3
            nx.l r14 = (nx.l) r14
            r14.getClass()
            qx.l r4 = new qx.l
            r4.<init>()
            xn4.q r14 = r1.A()
            if (r14 == 0) goto La5
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            wq4.vi2 r9 = new wq4.vi2
            r9.<init>()
            java.lang.String r1 = r14.K()
            r10 = 7
            r9.set(r10, r1)
            java.lang.String r1 = r14.getFinderUsername()
            r9.set(r3, r1)
            java.lang.String r1 = r14.J()
            r3 = 33
            r9.set(r3, r1)
            java.lang.String r1 = r14.C()
            r3 = 6
            r9.set(r3, r1)
            java.lang.String r1 = r14.z()
            r3 = 28
            r9.set(r3, r1)
            java.lang.String r1 = r14.p()
            r3 = 0
            r9.set(r3, r1)
            java.lang.String r1 = r14.s()
            r3 = 2
            r9.set(r3, r1)
            java.lang.String r1 = r14.r()
            r3 = 3
            r9.set(r3, r1)
            java.lang.String r14 = r14.M()
            r1 = 30
            r9.set(r1, r14)
            java.lang.String r10 = ""
            java.lang.String r11 = ""
            r12 = r13
            java.lang.Object r14 = r4.a(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto Lad
            goto Lae
        La5:
            java.lang.String r14 = "open product card from detail, shareObject is null"
            r1 = 0
            java.lang.String r3 = "ProductCardJumpDelegate"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r14, r1)
        Lad:
            r14 = r2
        Lae:
            if (r14 != r0) goto Lb1
            goto Lb2
        Lb1:
            r14 = r2
        Lb2:
            if (r14 != r0) goto Lb5
            return r0
        Lb5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: dt.z.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
