package cb1;

import java.util.List;
import java.util.Objects;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class v2 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final g2 f21696a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f21697b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f21698c;

    /* renamed from: d, reason: collision with root package name */
    public final List f21699d;

    public v2(g2 stateOwner) {
        kotlin.jvm.internal.o.g(stateOwner, "stateOwner");
        this.f21696a = stateOwner;
        this.f21697b = oh5.h.a(s2.f21669d);
        this.f21698c = oh5.h.a(u2.f21682d);
        this.f21699d = ph5.c0.k(1, 0);
    }

    @Override // cb1.e2
    public Object a(j0 j0Var, Continuation continuation) {
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (j0Var != null) {
            if (d(j0Var)) {
                com.tencent.mm.sdk.platformtools.m2.j("TipsAnimatorConsumer", "tips transToTargetState but is same,ignore", null);
                return f0Var;
            }
            g2 g2Var = this.f21696a;
            if (g2Var.getCurrentState().f21535a == 0) {
                oh5.g gVar = this.f21698c;
                ((f2) ((oh5.n) gVar).getValue()).f21536b = j0Var;
                com.tencent.mm.sdk.platformtools.m2.j("TipsAnimatorConsumer", "tips adjustState: transTo expandedState", null);
                Object objA = g2Var.a((f2) ((oh5.n) gVar).getValue(), continuation);
                if (objA == uh5.a.f373049d) {
                    return objA;
                }
            }
        }
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // cb1.e2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof cb1.t2
            if (r0 == 0) goto L13
            r0 = r6
            cb1.t2 r0 = (cb1.t2) r0
            int r1 = r0.f21676f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21676f = r1
            goto L18
        L13:
            cb1.t2 r0 = new cb1.t2
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f21674d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f21676f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            cb1.g2 r6 = r5.f21696a
            cb1.f2 r2 = r6.getCurrentState()
            int r2 = r2.f21535a
            r4 = 2
            if (r2 != r4) goto L58
            oh5.g r2 = r5.f21697b
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            cb1.f2 r2 = (cb1.f2) r2
            r0.f21676f = r3
            java.lang.Object r6 = r6.a(r2, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            r6 = 0
            java.lang.String r0 = "TipsAnimatorConsumer"
            java.lang.String r1 = "tips dismiss"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r6)
        L58:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.v2.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // cb1.e2
    public List c() {
        return this.f21699d;
    }

    @Override // cb1.e2
    public boolean d(j0 j0Var) {
        if (j0Var == null) {
            return true;
        }
        f2 currentState = this.f21696a.getCurrentState();
        Objects.toString(currentState);
        if (currentState.f21535a == 2) {
            j0 j0Var2 = (j0) currentState.f21536b;
            if (kotlin.jvm.internal.o.b(j0Var.f21571g, j0Var2 != null ? j0Var2.f21571g : null)) {
                return true;
            }
        }
        return false;
    }

    @Override // cb1.e2
    public boolean isShow() {
        return this.f21696a.getCurrentState().f21535a != 0;
    }
}
