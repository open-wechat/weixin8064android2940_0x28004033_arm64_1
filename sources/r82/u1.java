package r82;

import kotlin.coroutines.Continuation;
import wq4.sq1;

/* loaded from: classes3.dex */
public final class u1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f343322d;

    /* renamed from: e */
    public final /* synthetic */ o2 f343323e;

    /* renamed from: f */
    public final /* synthetic */ sq1 f343324f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f343325g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(o2 o2Var, sq1 sq1Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f343323e = o2Var;
        this.f343324f = sq1Var;
        this.f343325g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u1(this.f343323e, this.f343324f, this.f343325g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x004d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f343322d
            r2 = 0
            r3 = 1
            r82.o2 r4 = r6.f343323e
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r7)
            goto L31
        L10:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L18:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Class<k72.r0> r7 = k72.r0.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r7 = r4.controller(r7)
            k72.r0 r7 = (k72.r0) r7
            if (r7 == 0) goto L34
            r6.f343322d = r3
            r1 = 4
            wq4.sq1 r5 = r6.f343324f
            java.lang.Object r7 = r7.X3(r1, r5, r3, r6)
            if (r7 != r0) goto L31
            return r0
        L31:
            wq4.gq1 r7 = (wq4.gq1) r7
            goto L35
        L34:
            r7 = r2
        L35:
            r0 = 0
            di5.l r1 = r6.f343325g
            if (r1 == 0) goto L45
            if (r7 == 0) goto L3d
            goto L3e
        L3d:
            r3 = r0
        L3e:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            r1.invoke(r7)
        L45:
            ae2.g r7 = r4.e4()
            ae2.i r7 = r7.f2613n
            if (r7 == 0) goto L60
            ei0.v0 r1 = r4.D3()
            if (r1 == 0) goto L5c
            gi0.e r1 = r1.f221491m
            if (r1 == 0) goto L5c
            int r1 = r1.b()
            goto L5d
        L5c:
            r1 = -1
        L5d:
            r7.e(r1)
        L60:
            p82.a r7 = r4.X3()
            if (r7 == 0) goto L7a
            s82.v r7 = (s82.v) r7
            p82.b r7 = r7.f353805i
            if (r7 == 0) goto L7a
            s82.z r7 = (s82.z) r7
            java.lang.String r1 = r7.f353821d
            java.lang.String r3 = "resume"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            q82.c r7 = r7.f353828k
            r7.resume()
        L7a:
            ae2.g r7 = r4.e4()
            ae2.a r1 = new ae2.a
            r1.<init>(r0)
            r7.B3(r1)
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: r82.u1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
