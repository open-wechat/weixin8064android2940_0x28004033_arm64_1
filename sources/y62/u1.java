package y62;

import android.content.Context;
import com.tencent.mm.R;
import wq4.cz3;

/* loaded from: classes.dex */
public final class u1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f431874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(y1 y1Var) {
        super(0);
        this.f431874d = y1Var;
    }

    @Override // di5.a
    public Object invoke() {
        y1 y1Var = this.f431874d;
        cz3 cz3Var = ((zd2.v0) y1Var.business(zd2.v0.class)).M5;
        if (cz3Var != null) {
            y1.N3(y1Var, cz3Var);
        }
        String string = y1Var.B3().getString(R.string.nhe);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Context contextB3 = y1Var.B3();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextB3);
        b4Var.f198353c = string;
        b4Var.c();
        return oh5.f0.f319900a;
    }
}
