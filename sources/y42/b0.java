package y42;

import java.util.HashSet;
import kotlin.coroutines.Continuation;
import wq4.ad2;
import wq4.ep0;

/* loaded from: classes2.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f429491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f429492e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f429493f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f429494g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashSet f429495h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ad2 f429496i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ep0 f429497m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f429498n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f429499o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(i0 i0Var, long j16, int i16, HashSet hashSet, ad2 ad2Var, ep0 ep0Var, int i17, String str, Continuation continuation) {
        super(2, continuation);
        this.f429492e = i0Var;
        this.f429493f = j16;
        this.f429494g = i16;
        this.f429495h = hashSet;
        this.f429496i = ad2Var;
        this.f429497m = ep0Var;
        this.f429498n = i17;
        this.f429499o = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        b0 b0Var = new b0(this.f429492e, this.f429493f, this.f429494g, this.f429495h, this.f429496i, this.f429497m, this.f429498n, this.f429499o, continuation);
        b0Var.f429491d = obj;
        return b0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b0 b0Var = (b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01aa  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
