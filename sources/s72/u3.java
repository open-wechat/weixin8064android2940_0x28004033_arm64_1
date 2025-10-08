package s72;

import android.view.View;
import kotlin.coroutines.Continuation;
import wq4.n95;
import wq4.q36;
import wq4.vn3;

/* loaded from: classes2.dex */
public final class u3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353371d;

    /* renamed from: e */
    public final /* synthetic */ q36 f353372e;

    /* renamed from: f */
    public final /* synthetic */ v3 f353373f;

    /* renamed from: g */
    public final /* synthetic */ vn3 f353374g;

    /* renamed from: h */
    public final /* synthetic */ n95 f353375h;

    /* renamed from: i */
    public final /* synthetic */ View f353376i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(q36 q36Var, v3 v3Var, vn3 vn3Var, n95 n95Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f353372e = q36Var;
        this.f353373f = v3Var;
        this.f353374g = vn3Var;
        this.f353375h = n95Var;
        this.f353376i = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u3(this.f353372e, this.f353373f, this.f353374g, this.f353375h, this.f353376i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0171  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.u3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
