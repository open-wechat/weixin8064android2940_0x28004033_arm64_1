package cl3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f24762d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f24763e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f24764f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.pzr);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f24762d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.pzq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f24763e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.pzs);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f24764f = (TextView) viewFindViewById3;
    }
}
