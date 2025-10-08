package k82;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287258d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(e1 e1Var) {
        super(0);
        this.f287258d = e1Var;
    }

    @Override // di5.a
    public Object invoke() {
        e1 e1Var = this.f287258d;
        View viewFindViewById = e1Var.f287138e.findViewById(R.id.cpg);
        viewFindViewById.setOnClickListener(new x0(e1Var));
        return viewFindViewById;
    }
}
