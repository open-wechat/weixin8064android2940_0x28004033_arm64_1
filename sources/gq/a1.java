package gq;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class a1 extends r0 {

    /* renamed from: f */
    public final ImageView f255175f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(View itemView, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a50);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f255175f = (ImageView) viewFindViewById;
    }

    @Override // gq.r0
    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        dq.a1 a1Var = (dq.a1) this.f255256e;
        if (a1Var != null) {
            com.tencent.mm.smiley.d1 d1VarB = com.tencent.mm.smiley.d1.b();
            bq.c0 c0Var = a1Var.f215309b;
            Drawable drawableC = d1VarB.c(c0Var.f17319a);
            ImageView imageView = this.f255175f;
            imageView.setImageDrawable(drawableC);
            String strD = com.tencent.mm.smiley.d1.b().d(c0Var.f17319a);
            if (x8.K0(strD)) {
                strD = this.itemView.getContext().getString(R.string.bzu);
            }
            imageView.setContentDescription(strD);
        }
    }
}
