package f74;

import android.content.Context;
import gf5.jx;
import gf5.vc0;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class t6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226985d;

    /* renamed from: e, reason: collision with root package name */
    public int f226986e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f226987f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226988g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f226989h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f226990i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u7 f226991m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ jx f226992n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ vc0 f226993o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f226994p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Context f226995q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ di5.a f226996r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(boolean z16, int i16, String str, String str2, u7 u7Var, jx jxVar, vc0 vc0Var, boolean z17, Context context, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f226987f = z16;
        this.f226988g = i16;
        this.f226989h = str;
        this.f226990i = str2;
        this.f226991m = u7Var;
        this.f226992n = jxVar;
        this.f226993o = vc0Var;
        this.f226994p = z17;
        this.f226995q = context;
        this.f226996r = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t6(this.f226987f, this.f226988g, this.f226989h, this.f226990i, this.f226991m, this.f226992n, this.f226993o, this.f226994p, this.f226995q, this.f226996r, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0133 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0138  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.t6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
