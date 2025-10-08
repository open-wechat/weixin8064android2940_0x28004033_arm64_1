package rc2;

import android.content.Context;
import kotlin.coroutines.Continuation;
import wq4.nt2;

/* loaded from: classes.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f344312d;

    /* renamed from: e */
    public int f344313e;

    /* renamed from: f */
    public final /* synthetic */ Context f344314f;

    /* renamed from: g */
    public final /* synthetic */ String f344315g;

    /* renamed from: h */
    public final /* synthetic */ nt2 f344316h;

    /* renamed from: i */
    public final /* synthetic */ f0 f344317i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, String str, nt2 nt2Var, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f344314f = context;
        this.f344315g = str;
        this.f344316h = nt2Var;
        this.f344317i = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f344314f, this.f344315g, this.f344316h, this.f344317i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0130  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rc2.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
