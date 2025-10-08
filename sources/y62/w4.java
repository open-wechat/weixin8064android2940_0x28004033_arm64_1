package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class w4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f432036d;

    /* renamed from: e, reason: collision with root package name */
    public int f432037e;

    /* renamed from: f, reason: collision with root package name */
    public long f432038f;

    /* renamed from: g, reason: collision with root package name */
    public long f432039g;

    /* renamed from: h, reason: collision with root package name */
    public Object f432040h;

    /* renamed from: i, reason: collision with root package name */
    public Object f432041i;

    /* renamed from: m, reason: collision with root package name */
    public Object f432042m;

    /* renamed from: n, reason: collision with root package name */
    public int f432043n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k5 f432044o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f432045p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ long f432046q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f432047r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(k5 k5Var, String str, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f432044o = k5Var;
        this.f432045p = str;
        this.f432046q = j16;
        this.f432047r = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w4(this.f432044o, this.f432045p, this.f432046q, this.f432047r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0127 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0128  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.w4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
