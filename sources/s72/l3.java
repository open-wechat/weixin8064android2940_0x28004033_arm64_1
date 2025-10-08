package s72;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f353100d;

    /* renamed from: e */
    public Object f353101e;

    /* renamed from: f */
    public Object f353102f;

    /* renamed from: g */
    public int f353103g;

    /* renamed from: h */
    public long f353104h;

    /* renamed from: i */
    public int f353105i;

    /* renamed from: m */
    public final /* synthetic */ n3 f353106m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(n3 n3Var, Continuation continuation) {
        super(2, continuation);
        this.f353106m = n3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l3(this.f353106m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0188  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.l3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
