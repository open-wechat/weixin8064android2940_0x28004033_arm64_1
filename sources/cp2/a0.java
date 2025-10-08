package cp2;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import wq4.n62;
import zd2.v0;
import zd2.x0;

/* loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ k0 f205143d;

    /* renamed from: e */
    public final /* synthetic */ ViewGroup f205144e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(k0 k0Var, ViewGroup viewGroup) {
        super(2);
        this.f205143d = k0Var;
        this.f205144e = viewGroup;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String string;
        List choiceList = (List) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(choiceList, "choiceList");
        k0 k0Var = this.f205143d;
        if (((v0) k0Var.P0(v0.class)).P5) {
            k0Var.A.a();
            x0 x0Var = (x0) k0Var.P0(x0.class);
            long j16 = x0Var.f444317q.getLong(0);
            long j17 = x0Var.f444313m;
            String str = x0Var.f444321u;
            n62 n62Var = ((v0) k0Var.P0(v0.class)).O5;
            if (n62Var == null || (string = n62Var.getString(5)) == null) {
                string = "";
            }
            ma5.g gVarJ = new bp2.a(j16, j17, str, choiceList, string, x0Var.f444314n).j();
            ViewGroup viewGroup = this.f205144e;
            gVarJ.K(new z(k0Var, iIntValue, viewGroup));
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context);
        }
        return oh5.f0.f319900a;
    }
}
