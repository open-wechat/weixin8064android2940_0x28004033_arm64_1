package e55;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c1 f218903d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(c1 c1Var) {
        super(0);
        this.f218903d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f218903d;
        View viewFindViewById = c1Var.e().findViewById(R.id.bm0);
        viewFindViewById.setOnTouchListener(new u0(viewFindViewById, c1Var));
        viewFindViewById.setOnClickListener(new v0(c1Var));
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = eo.j0.a(viewFindViewById.getContext(), -1);
            viewFindViewById.setLayoutParams(marginLayoutParams);
        }
        return viewFindViewById;
    }
}
