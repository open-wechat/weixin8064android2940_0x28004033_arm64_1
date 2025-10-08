package t42;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f361066d;

    /* renamed from: e */
    public /* synthetic */ Object f361067e;

    /* renamed from: f */
    public final /* synthetic */ v5 f361068f;

    /* renamed from: g */
    public final /* synthetic */ View f361069g;

    /* renamed from: h */
    public final /* synthetic */ c75.s0 f361070h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(v5 v5Var, View view, c75.s0 s0Var, Continuation continuation) {
        super(2, continuation);
        this.f361068f = v5Var;
        this.f361069g = view;
        this.f361070h = s0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l5 l5Var = new l5(this.f361068f, this.f361069g, this.f361070h, continuation);
        l5Var.f361067e = obj;
        return l5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00cd  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t42.l5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
