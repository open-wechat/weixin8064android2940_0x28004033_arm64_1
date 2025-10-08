package f12;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f225492d;

    /* renamed from: e, reason: collision with root package name */
    public int f225493e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f225494f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j2 f225495g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(j2 j2Var, Continuation continuation) {
        super(2, continuation);
        this.f225495g = j2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g2 g2Var = new g2(this.f225495g, continuation);
        g2Var.f225494f = obj;
        return g2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0190 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0191  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0191 -> B:14:0x0067). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f12.g2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
