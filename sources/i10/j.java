package i10;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import ph5.n0;
import x25.a0;
import x25.l0;

/* loaded from: classes.dex */
public final class j extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f266192d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(1);
        this.f266192d = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 state = (l0) obj;
        o.g(state, "state");
        a0 a0Var = (a0) state.a(a0.class);
        if (a0Var != null) {
            m2.j("MicroMsg.SelectOnlyUIC", "SelectConfirmAction usernameList:" + a0Var.f419579b + ": ", null);
            Intent intentPutExtra = new Intent().putExtra("Select_Conv_User", n0.e0(a0Var.f419579b, ",", null, null, 0, null, null, 62, null));
            o.f(intentPutExtra, "putExtra(...)");
            k kVar = this.f266192d;
            kVar.getActivity().setResult(-1, intentPutExtra);
            kVar.getActivity().finish();
        }
        return f0.f319900a;
    }
}
