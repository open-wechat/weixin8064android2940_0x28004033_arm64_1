package jr0;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282483e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oh5.l f282484f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f282485g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f282486h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(z7 z7Var, oh5.l lVar, boolean z16, List list, Continuation continuation) {
        super(2, continuation);
        this.f282483e = z7Var;
        this.f282484f = lVar;
        this.f282485g = z16;
        this.f282486h = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c2(this.f282483e, this.f282484f, this.f282485g, this.f282486h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f282482d
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r13)
            goto L96
        L15:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1d:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L82
        L21:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L51
        L25:
            kotlin.ResultKt.throwOnFailure(r13)
            jr0.z7 r13 = r12.f282483e
            xq0.z r13 = r13.f283094d
            oh5.l r1 = r12.f282484f
            if (r1 == 0) goto L32
            r1 = r4
            goto L33
        L32:
            r1 = 0
        L33:
            com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout r13 = (com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout) r13
            r13.T0(r1)
            jr0.z7 r13 = r12.f282483e
            oh5.l r1 = r12.f282484f
            if (r1 == 0) goto L43
            java.lang.Object r1 = r1.f319907d
            com.tencent.maas.camstudio.MJCamMusicDesc r1 = (com.tencent.maas.camstudio.MJCamMusicDesc) r1
            goto L44
        L43:
            r1 = r5
        L44:
            r13.Q = r1
            jr0.z7 r13 = r12.f282483e
            r12.f282482d = r4
            java.lang.Object r13 = jr0.z7.m(r13, r12)
            if (r13 != r0) goto L51
            return r0
        L51:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r1 = "executeSwitchToEmptyTemplate >> "
            r13.<init>(r1)
            boolean r1 = r12.f282485g
            r13.append(r1)
            java.lang.String r13 = r13.toString()
            java.lang.String r1 = "MicroMsg.ShootComposingCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r5)
            jr0.z7 r13 = r12.f282483e
            r13.M = r5
            jr0.z7 r13 = r12.f282483e
            cr0.e r1 = cr0.e.f205477a
            r13.P = r1
            jr0.z7 r13 = r12.f282483e
            jr0.v r1 = jr0.v.f282944f
            r13.j0(r1)
            jr0.z7 r13 = r12.f282483e
            r12.f282482d = r3
            java.lang.Object r13 = jr0.z7.c(r13, r12)
            if (r13 != r0) goto L82
            return r0
        L82:
            jr0.z7 r6 = r12.f282483e
            r7 = 0
            oh5.l r8 = r12.f282484f
            r9 = 0
            java.util.List r10 = r12.f282486h
            r12.f282482d = r2
            java.util.concurrent.locks.ReentrantLock r13 = jr0.z7.P1
            r11 = r12
            java.lang.Object r13 = r6.o0(r7, r8, r9, r10, r11)
            if (r13 != r0) goto L96
            return r0
        L96:
            jr0.z7 r13 = r12.f282483e
            di5.l r13 = r13.f283107q
            if (r13 == 0) goto La3
            java.lang.String r0 = "kEmptyTemplateId"
            r13.invoke(r0)
            oh5.f0 r5 = oh5.f0.f319900a
        La3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.c2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
