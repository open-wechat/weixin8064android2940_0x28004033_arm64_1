package xs0;

import com.tencent.mm.mj_template.sns.compose.widget.l7;
import java.util.List;

/* loaded from: classes6.dex */
public final class y0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ b2 f427491d;

    public y0(b2 b2Var) {
        this.f427491d = b2Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        List list = (List) obj;
        b2 b2Var = this.f427491d;
        l7 l7VarB4 = b2Var.b4();
        kotlin.jvm.internal.o.d(list);
        l7VarB4.d(list);
        b2Var.m4();
    }
}
