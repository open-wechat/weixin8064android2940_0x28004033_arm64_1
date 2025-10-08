package cc2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ga extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f22280d;

    /* renamed from: e */
    public int f22281e;

    /* renamed from: f */
    public final /* synthetic */ p8 f22282f;

    /* renamed from: g */
    public final /* synthetic */ ha f22283g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ga(p8 p8Var, ha haVar, Continuation continuation) {
        super(2, continuation);
        this.f22282f = p8Var;
        this.f22283g = haVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ga(this.f22282f, this.f22283g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ga) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.ga.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
