package ii3;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f270431d;

    /* renamed from: e */
    public Object f270432e;

    /* renamed from: f */
    public int f270433f;

    /* renamed from: g */
    public final /* synthetic */ z0 f270434g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(z0 z0Var, Continuation continuation) {
        super(2, continuation);
        this.f270434g = z0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f270434g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d0  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01c3 -> B:70:0x01c6). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ii3.y0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
