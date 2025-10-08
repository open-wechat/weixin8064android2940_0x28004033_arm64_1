package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class z4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f292577d;

    /* renamed from: e */
    public final /* synthetic */ a5 f292578e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(a5 a5Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f292578e = a5Var;
        View viewFindViewById = itemView.findViewById(R.id.obc);
        kotlin.jvm.internal.o.d(viewFindViewById);
        this.f292577d = (TextView) viewFindViewById;
    }
}
