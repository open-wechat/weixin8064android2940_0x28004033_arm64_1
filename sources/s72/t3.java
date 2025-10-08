package s72;

import android.view.View;
import kotlin.coroutines.Continuation;
import wq4.n95;
import wq4.q36;
import wq4.v85;

/* loaded from: classes2.dex */
public final class t3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f353332d;

    /* renamed from: e */
    public final /* synthetic */ q36 f353333e;

    /* renamed from: f */
    public final /* synthetic */ v3 f353334f;

    /* renamed from: g */
    public final /* synthetic */ v85 f353335g;

    /* renamed from: h */
    public final /* synthetic */ n95 f353336h;

    /* renamed from: i */
    public final /* synthetic */ View f353337i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3(q36 q36Var, v3 v3Var, v85 v85Var, n95 n95Var, View view, Continuation continuation) {
        super(2, continuation);
        this.f353333e = q36Var;
        this.f353334f = v3Var;
        this.f353335g = v85Var;
        this.f353336h = n95Var;
        this.f353337i = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t3(this.f353333e, this.f353334f, this.f353335g, this.f353336h, this.f353337i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0164  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.t3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
