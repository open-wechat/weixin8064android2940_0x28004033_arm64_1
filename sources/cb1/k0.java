package cb1;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f21579d;

    /* renamed from: e */
    public int f21580e;

    /* renamed from: f */
    public final /* synthetic */ m0 f21581f;

    /* renamed from: g */
    public final /* synthetic */ j0 f21582g;

    /* renamed from: h */
    public final /* synthetic */ long f21583h;

    /* renamed from: i */
    public final /* synthetic */ j0 f21584i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(m0 m0Var, j0 j0Var, long j16, j0 j0Var2, Continuation continuation) {
        super(2, continuation);
        this.f21581f = m0Var;
        this.f21582g = j0Var;
        this.f21583h = j16;
        this.f21584i = j0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f21581f, this.f21582g, this.f21583h, this.f21584i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00ca A[Catch: all -> 0x007c, Exception -> 0x007f, TRY_ENTER, TryCatch #0 {Exception -> 0x007f, blocks: (B:157:0x0108, B:154:0x00f7, B:144:0x00d5, B:146:0x00d9, B:147:0x00dc, B:149:0x00e6, B:151:0x00ea, B:136:0x00b5, B:137:0x00b7, B:141:0x00ca, B:120:0x0082, B:122:0x0087, B:128:0x0094, B:132:0x00a9, B:111:0x0069, B:113:0x0071), top: B:166:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00d9 A[Catch: all -> 0x007c, Exception -> 0x007f, TryCatch #0 {Exception -> 0x007f, blocks: (B:157:0x0108, B:154:0x00f7, B:144:0x00d5, B:146:0x00d9, B:147:0x00dc, B:149:0x00e6, B:151:0x00ea, B:136:0x00b5, B:137:0x00b7, B:141:0x00ca, B:120:0x0082, B:122:0x0087, B:128:0x0094, B:132:0x00a9, B:111:0x0069, B:113:0x0071), top: B:166:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0107 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
