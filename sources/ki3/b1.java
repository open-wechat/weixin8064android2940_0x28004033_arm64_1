package ki3;

import android.content.Context;
import android.content.pm.PackageManager;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ c1 f289947d;

    /* renamed from: e */
    public final /* synthetic */ kk3.o0 f289948e;

    /* renamed from: f */
    public final /* synthetic */ kk3.k0 f289949f;

    /* renamed from: g */
    public final /* synthetic */ Integer f289950g;

    /* renamed from: h */
    public final /* synthetic */ String f289951h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, kk3.o0 o0Var, kk3.k0 k0Var, Integer num, String str, Continuation continuation) {
        super(2, continuation);
        this.f289947d = c1Var;
        this.f289948e = o0Var;
        this.f289949f = k0Var;
        this.f289950g = num;
        this.f289951h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f289947d, this.f289948e, this.f289949f, this.f289950g, this.f289951h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        b1 b1Var = (b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kk3.u0 u0Var = kk3.u0.f291005a;
        c1 c1Var = this.f289947d;
        Context context = c1Var.f289976f.getContext();
        a1 a1Var = new a1(c1Var, null);
        int iB = kk3.j0.f290940a.b();
        kk3.l0 l0Var = new kk3.l0(null, c1Var.f289985r, this.f289948e, this.f289949f, this.f289950g, 1, null);
        kotlin.jvm.internal.o.d(context);
        u0Var.f(context, a1Var, this.f289951h, iB, l0Var, null);
        return oh5.f0.f319900a;
    }
}
