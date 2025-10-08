package uw0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f376330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(p1 p1Var) {
        super(0);
        this.f376330d = p1Var;
    }

    @Override // di5.a
    public Object invoke() {
        p1 p1Var = this.f376330d;
        View view = new View(p1Var.f376352d);
        view.setBackgroundColor(p1Var.f376352d.getResources().getColor(R.color.f35723k0));
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, 1));
        return view;
    }
}
