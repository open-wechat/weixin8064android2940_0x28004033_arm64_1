package l3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f295428d;

    /* renamed from: e */
    public /* synthetic */ Object f295429e;

    /* renamed from: f */
    public final /* synthetic */ b0 f295430f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(b0 b0Var, Continuation continuation) {
        super(2, continuation);
        this.f295430f = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f295430f, continuation);
        hVar.f295429e = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Path cross not found for [B:37:0x0057, B:39:0x005b], limit reached: 21 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0042 -> B:35:0x0045). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f295428d
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            java.lang.Object r1 = r9.f295429e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            goto L45
        L12:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1a:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f295429e
            kotlinx.coroutines.x0 r10 = (kotlinx.coroutines.x0) r10
            r1 = r10
            r10 = r9
        L23:
            boolean r3 = kotlinx.coroutines.y0.h(r1)
            if (r3 == 0) goto L5f
            l3.g r3 = l3.g.f295421d
            r10.f295429e = r1
            r10.f295428d = r2
            th5.l r4 = r10.getContext()
            int r5 = androidx.compose.ui.platform.b3.f6199c0
            androidx.compose.ui.platform.a3 r5 = androidx.compose.ui.platform.a3.f6193d
            th5.i r4 = r4.get(r5)
            s.e.a(r4)
            java.lang.Object r3 = j1.r2.b(r3, r10)
            if (r3 != r0) goto L45
            return r0
        L45:
            l3.b0 r3 = r10.f295430f
            int[] r4 = r3.D
            r5 = 0
            r6 = r4[r5]
            r7 = r4[r2]
            android.view.View r8 = r3.f295399q
            r8.getLocationOnScreen(r4)
            r5 = r4[r5]
            if (r6 != r5) goto L5b
            r4 = r4[r2]
            if (r7 == r4) goto L23
        L5b:
            r3.m()
            goto L23
        L5f:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: l3.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
