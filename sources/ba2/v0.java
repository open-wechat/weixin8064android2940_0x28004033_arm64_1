package ba2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f13877d;

    /* renamed from: e */
    public int f13878e;

    /* renamed from: f */
    public final /* synthetic */ w0 f13879f;

    /* renamed from: g */
    public final /* synthetic */ int f13880g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(w0 w0Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f13879f = w0Var;
        this.f13880g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f13879f, this.f13880g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x015f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.v0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
