package xs0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.mj_template.maas.uic.MaasSdkUIC;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b2 f427387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(b2 b2Var) {
        super(0);
        this.f427387d = b2Var;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f427387d;
        kotlinx.coroutines.x0 mainScope = b2Var.getMainScope();
        Activity context = b2Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MaasSdkUIC maasSdkUIC = (MaasSdkUIC) ((os0.l) zVar.a((AppCompatActivity) context).c(os0.l.class));
        com.tencent.mm.mj_template.sns.compose.widget.c1 c1Var = new com.tencent.mm.mj_template.sns.compose.widget.c1(mainScope, maasSdkUIC.D, b2Var.d4(), ((Boolean) ((oh5.n) b2Var.f427305q).getValue()).booleanValue());
        c1Var.f65774g = new h0(b2Var);
        c1Var.f65775h = b2Var.a4();
        c1Var.f65776i = new i0(b2Var);
        c1Var.f65793z = b2Var.U3();
        return c1Var;
    }
}
