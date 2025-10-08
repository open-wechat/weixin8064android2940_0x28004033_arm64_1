package qi2;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import wq4.om2;

/* loaded from: classes7.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f337312d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ om2 f337313e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(j0 j0Var, om2 om2Var) {
        super(1);
        this.f337312d = j0Var;
        this.f337313e = om2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String userName = (String) obj;
        kotlin.jvm.internal.o.g(userName, "userName");
        j0 j0Var = this.f337312d;
        om2 om2Var = this.f337313e;
        e0 e0Var = new e0(j0Var, om2Var, userName);
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        rn0.q qVar = new rn0.q();
        qVar.f347435i = 119;
        qVar.f347423f = a3.f181960a.getString(R.string.giz);
        qVar.f347439j = a3.f181960a.getString(R.string.f48243gj0);
        pp2.g gVar = new pp2.g();
        kotlin.jvm.internal.o.g(om2Var, "<set-?>");
        gVar.f329451b = om2Var;
        qVar.f(gVar);
        ux4.b bVar = new ux4.b();
        bVar.m(rn0.q.t(qVar, null, null));
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        Activity context = j0Var.getContext();
        ds2.t tVar = new ds2.t();
        tVar.f215825a = e0Var;
        ((b45.b0) a0Var).aa(context, bVar, userName, tVar);
        return oh5.f0.f319900a;
    }
}
