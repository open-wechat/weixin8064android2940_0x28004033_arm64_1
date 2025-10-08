package jr0;

import com.tencent.maas.model.MJMusicInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class b7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f282471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f282472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJMusicInfo f282473f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f282474g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f282475h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f282476i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ AudioCacheInfo f282477m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(z7 z7Var, MJMusicInfo mJMusicInfo, kotlin.jvm.internal.h0 h0Var, di5.l lVar, o oVar, AudioCacheInfo audioCacheInfo, Continuation continuation) {
        super(2, continuation);
        this.f282472e = z7Var;
        this.f282473f = mJMusicInfo;
        this.f282474g = h0Var;
        this.f282475h = lVar;
        this.f282476i = oVar;
        this.f282477m = audioCacheInfo;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b7(this.f282472e, this.f282473f, this.f282474g, this.f282475h, this.f282476i, this.f282477m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f282471d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L8a
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3b
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            jr0.z7 r7 = r6.f282472e
            com.tencent.maas.model.MJMusicInfo r1 = r6.f282473f
            java.util.concurrent.locks.ReentrantLock r5 = jr0.z7.P1
            com.tencent.maas.camstudio.MJCamMusicDesc r7 = r7.p0(r1)
            jr0.z7 r1 = r6.f282472e
            zj0.p0 r1 = r1.H
            if (r1 == 0) goto L42
            r6.f282471d = r4
            java.lang.Object r7 = r1.r(r7, r6)
            if (r7 != r0) goto L3b
            return r0
        L3b:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L43
        L42:
            r7 = 0
        L43:
            r1 = 0
            if (r7 != 0) goto L73
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "switchMusic >> but setMusic is error "
            r7.<init>(r0)
            kotlin.jvm.internal.h0 r0 = r6.f282474g
            java.lang.Object r0 = r0.f292782d
            java.lang.String r0 = (java.lang.String) r0
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "MicroMsg.ShootComposingCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r1)
            jr0.z7 r7 = r6.f282472e
            jr0.v r0 = jr0.v.f282944f
            java.util.concurrent.locks.ReentrantLock r1 = jr0.z7.P1
            r7.j0(r0)
            di5.l r7 = r6.f282475h
            if (r7 == 0) goto L72
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.invoke(r0)
        L72:
            return r2
        L73:
            jr0.z7 r7 = r6.f282472e
            zj0.p0 r4 = r7.H
            if (r4 == 0) goto L7d
            com.tencent.maas.camstudio.MJCamMusicDesc r1 = r4.k()
        L7d:
            r7.Q = r1
            jr0.z7 r7 = r6.f282472e
            r6.f282471d = r3
            java.lang.Object r7 = jr0.z7.m(r7, r6)
            if (r7 != r0) goto L8a
            return r0
        L8a:
            jr0.z7 r7 = r6.f282472e
            jr0.o r0 = r6.f282476i
            jr0.o r1 = jr0.o.f282767d
            if (r0 != r1) goto L95
            jr0.r r0 = jr0.r.f282859a
            goto L9f
        L95:
            jr0.s r1 = new jr0.s
            com.tencent.maas.model.MJMusicInfo r3 = r6.f282473f
            com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r4 = r6.f282477m
            r1.<init>(r3, r0, r4)
            r0 = r1
        L9f:
            r7.R = r0
            jr0.z7 r7 = r6.f282472e
            jr0.v r0 = jr0.v.f282944f
            r7.j0(r0)
            di5.l r7 = r6.f282475h
            if (r7 == 0) goto Lb1
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.invoke(r0)
        Lb1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.b7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
