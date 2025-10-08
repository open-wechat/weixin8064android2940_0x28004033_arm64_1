package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class y1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final View f318708d;

    /* renamed from: e */
    public final TextView f318709e;

    /* renamed from: f */
    public final ImageView f318710f;

    /* renamed from: g */
    public final TextView f318711g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(z1 z1Var, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f318708d = view;
        View viewFindViewById = view.findViewById(R.id.a57);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f318709e = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.a55);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f318710f = (ImageView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.lcv);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f318711g = (TextView) viewFindViewById3;
    }
}
