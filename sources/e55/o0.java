package e55;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c1 f218851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(c1 c1Var) {
        super(0);
        this.f218851d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f218851d;
        View viewFindViewById = c1Var.e().findViewById(R.id.b04);
        viewFindViewById.setOnClickListener(new n0(c1Var));
        return viewFindViewById;
    }
}
