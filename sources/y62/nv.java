package y62;

import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class nv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431370d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f431371e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f431372f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LivePkCritDoingView f431373g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ cw f431374h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv(kotlin.jvm.internal.f0 f0Var, LivePkCritDoingView livePkCritDoingView, cw cwVar, Continuation continuation) {
        super(2, continuation);
        this.f431372f = f0Var;
        this.f431373g = livePkCritDoingView;
        this.f431374h = cwVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        nv nvVar = new nv(this.f431372f, this.f431373g, this.f431374h, continuation);
        nvVar.f431371e = obj;
        return nvVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((nv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0033 -> B:14:0x0036). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f431370d
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            java.lang.Object r1 = r5.f431371e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            goto L36
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r5.f431371e
            kotlinx.coroutines.x0 r6 = (kotlinx.coroutines.x0) r6
            r1 = r6
            r6 = r5
        L23:
            kotlin.jvm.internal.f0 r3 = r6.f431372f
            int r3 = r3.f292775d
            if (r3 <= 0) goto L44
            r6.f431371e = r1
            r6.f431370d = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r3 = kotlinx.coroutines.j1.b(r3, r6)
            if (r3 != r0) goto L36
            return r0
        L36:
            kotlin.jvm.internal.f0 r3 = r6.f431372f
            int r4 = r3.f292775d
            int r4 = r4 + (-1)
            r3.f292775d = r4
            com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView r3 = r6.f431373g
            r3.m(r4)
            goto L23
        L44:
            kotlinx.coroutines.y0.g(r1)
            y62.cw r6 = r6.f431374h
            java.lang.String r0 = r6.f430411m
            r1 = 0
            java.lang.String r2 = "onCritQuestInfoChanged STAGE_QUEST_PROCESSING countDown finish"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r1)
            r6.Y3()
            r0 = 3
            r6.f430412n = r0
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.nv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
