package si3;

import android.view.Surface;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f356583d;

    /* renamed from: e */
    public final /* synthetic */ boolean f356584e;

    /* renamed from: f */
    public final /* synthetic */ Surface f356585f;

    /* renamed from: g */
    public final /* synthetic */ n0 f356586g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(boolean z16, Surface surface, n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f356584e = z16;
        this.f356585f = surface;
        this.f356586g = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f356584e, this.f356585f, this.f356586g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0082 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: si3.l0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
