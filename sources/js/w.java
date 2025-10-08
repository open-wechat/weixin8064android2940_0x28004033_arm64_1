package js;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes7.dex */
public final class w extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f283381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i73.r f283382e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var, i73.r rVar, Continuation continuation) {
        super(1, continuation);
        this.f283381d = a0Var;
        this.f283382e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new w(this.f283381d, this.f283382e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((w) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0223  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: js.w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
