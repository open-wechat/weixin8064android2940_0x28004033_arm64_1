package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g3 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f318190d;

    /* renamed from: e */
    public final TextView f318191e;

    /* renamed from: f */
    public final TextView f318192f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(i3 i3Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318190d = (TextView) itemView.findViewById(R.id.nyy);
        this.f318191e = (TextView) itemView.findViewById(R.id.nyk);
        this.f318192f = (TextView) itemView.findViewById(R.id.nys);
    }
}
