package gq;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class d0 extends r0 {

    /* renamed from: f, reason: collision with root package name */
    public final View f255187f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(View itemView, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.dci);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = itemView.findViewById(R.id.dch);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f255187f = viewFindViewById2;
    }

    @Override // gq.r0
    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        s.e.a(this.f255256e);
    }
}
