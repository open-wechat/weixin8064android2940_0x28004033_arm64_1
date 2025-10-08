package kb3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class i0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f288216d;

    /* renamed from: e, reason: collision with root package name */
    public final View f288217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.o7i);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f288216d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.d2f);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f288217e = viewFindViewById2;
    }
}
