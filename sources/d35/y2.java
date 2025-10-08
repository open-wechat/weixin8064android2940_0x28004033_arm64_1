package d35;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class y2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f208011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(z2 z2Var) {
        super(1);
        this.f208011d = z2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x25.l0 state = (x25.l0) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof x25.a0)) {
            x25.a0 a0Var = (x25.a0) dVar;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactResultUIC", "onCreate: SelectConfirmAction  usernameList.size:" + a0Var.f419579b.size(), null);
            Intent intent = new Intent();
            intent.putExtra("Select_Conv_User", x8.c1(a0Var.f419579b, ","));
            z2 z2Var = this.f208011d;
            z2Var.getActivity().setResult(-1, intent);
            z2Var.getActivity().finish();
        }
        return oh5.f0.f319900a;
    }
}
