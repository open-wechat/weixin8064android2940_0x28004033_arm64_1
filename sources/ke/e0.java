package ke;

import io.flutter.embedding.android.RenderMode;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;

/* loaded from: classes12.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288587d;

    /* renamed from: e */
    public /* synthetic */ Object f288588e;

    /* renamed from: f */
    public final /* synthetic */ RenderMode f288589f;

    /* renamed from: g */
    public final /* synthetic */ long f288590g;

    /* renamed from: h */
    public final /* synthetic */ q2 f288591h;

    /* renamed from: i */
    public final /* synthetic */ m0 f288592i;

    /* renamed from: m */
    public final /* synthetic */ boolean f288593m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(RenderMode renderMode, long j16, q2 q2Var, m0 m0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f288589f = renderMode;
        this.f288590g = j16;
        this.f288591h = q2Var;
        this.f288592i = m0Var;
        this.f288593m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e0 e0Var = new e0(this.f288589f, this.f288590g, this.f288591h, this.f288592i, this.f288593m, continuation);
        e0Var.f288588e = obj;
        return e0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e3 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ke.e0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
