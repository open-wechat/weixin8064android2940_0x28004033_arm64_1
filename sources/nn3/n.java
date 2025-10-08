package nn3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f312880d;

    /* renamed from: e */
    public final /* synthetic */ xm3.o f312881e;

    /* renamed from: f */
    public final /* synthetic */ s f312882f;

    /* renamed from: g */
    public final /* synthetic */ r f312883g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(xm3.o oVar, s sVar, r rVar, Continuation continuation) {
        super(2, continuation);
        this.f312881e = oVar;
        this.f312882f = sVar;
        this.f312883g = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f312881e, this.f312882f, this.f312883g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0105  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nn3.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
