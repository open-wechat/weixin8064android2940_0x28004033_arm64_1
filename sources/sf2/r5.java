package sf2;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f355571d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f355572e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f355573f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w5 f355574g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k5 f355575h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(String str, w5 w5Var, k5 k5Var, Continuation continuation) {
        super(2, continuation);
        this.f355573f = str;
        this.f355574g = w5Var;
        this.f355575h = k5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r5 r5Var = new r5(this.f355573f, this.f355574g, this.f355575h, continuation);
        r5Var.f355572e = obj;
        return r5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f4  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sf2.r5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
