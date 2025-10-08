package j52;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f277314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(v1 v1Var) {
        super(0);
        this.f277314d = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        v1 v1Var = this.f277314d;
        View viewFindViewById = v1Var.findViewById(R.id.f41330fk0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        qc2.f0 f0Var = new qc2.f0(viewFindViewById);
        f0Var.f335462i = new x(v1Var);
        f0Var.f335463j = new y(v1Var);
        return f0Var;
    }
}
