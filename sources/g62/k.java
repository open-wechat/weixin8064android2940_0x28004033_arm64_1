package g62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f236203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinearBubbleAnimateContainer f236204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FrameBubbleContentLayout f236205f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(LinearBubbleAnimateContainer linearBubbleAnimateContainer, FrameBubbleContentLayout frameBubbleContentLayout, Continuation continuation) {
        super(2, continuation);
        this.f236204e = linearBubbleAnimateContainer;
        this.f236205f = frameBubbleContentLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f236204e, this.f236205f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f236203d
            r2 = 0
            java.lang.String r3 = "LinearBubbleAnimateContainer"
            r4 = 3
            r5 = 2
            r6 = 1
            com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout r7 = r11.f236205f
            com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer r8 = r11.f236204e
            if (r1 == 0) goto L2a
            if (r1 == r6) goto L26
            if (r1 == r5) goto L22
            if (r1 != r4) goto L1a
            kotlin.ResultKt.throwOnFailure(r12)
            goto L89
        L1a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L22:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L80
        L26:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6c
        L2a:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "runBubbleShow isNeedAnimateShow: "
            r12.<init>(r1)
            boolean r1 = r8.f105679h
            r12.append(r1)
            java.lang.String r1 = " size = "
            r12.append(r1)
            java.util.LinkedList r1 = r8.f105675d
            int r1 = r1.size()
            r12.append(r1)
            java.lang.String r1 = " curContent = "
            r12.append(r1)
            r12.append(r7)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r12, r2)
            boolean r12 = r8.f105679h
            r8.e(r12, r7)
            boolean r12 = r8.f105679h
            if (r12 == 0) goto L89
            long r9 = com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer.a(r8)
            r11.f236203d = r6
            java.lang.Object r12 = kotlinx.coroutines.j1.b(r9, r11)
            if (r12 != r0) goto L6c
            return r0
        L6c:
            java.lang.String r12 = "runBubbleShow delay end "
            com.tencent.mm.sdk.platformtools.m2.j(r3, r12, r2)
            g62.h r12 = r7.getSceneStateListener()
            if (r12 == 0) goto L80
            r11.f236203d = r5
            java.lang.Object r12 = r12.l(r11)
            if (r12 != r0) goto L80
            return r0
        L80:
            r11.f236203d = r4
            java.lang.Object r12 = r7.g(r11)
            if (r12 != r0) goto L89
            return r0
        L89:
            java.util.LinkedList r12 = r8.f105676e
            r12.remove(r7)
            com.tencent.mm.plugin.finder.live.bubble.LinearBubbleAnimateContainer.c(r8)
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: g62.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
