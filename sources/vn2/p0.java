package vn2;

import com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f385067d;

    /* renamed from: e */
    public final /* synthetic */ LivePkCritDoingView f385068e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(LivePkCritDoingView livePkCritDoingView, Continuation continuation) {
        super(2, continuation);
        this.f385068e = livePkCritDoingView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f385068e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0024 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0022 -> B:25:0x0025). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f385067d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
            goto L25
        Le:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L16:
            kotlin.ResultKt.throwOnFailure(r6)
            r6 = r5
        L1a:
            r6.f385067d = r2
            r3 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r1 = kotlinx.coroutines.j1.b(r3, r6)
            if (r1 != r0) goto L25
            return r0
        L25:
            com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView r1 = r6.f385068e
            com.tencent.mm.plugin.finder.view.crit.LivePkCritDoingView.g(r1)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: vn2.p0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
