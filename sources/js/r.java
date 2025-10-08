package js;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class r extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f283356d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f283357e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i73.l f283358f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(a0 a0Var, i73.l lVar, Continuation continuation) {
        super(1, continuation);
        this.f283357e = a0Var;
        this.f283358f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new r(this.f283357e, this.f283358f, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((r) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x025a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 643
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
