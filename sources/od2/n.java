package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class n extends m {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f318391d;

    /* renamed from: e, reason: collision with root package name */
    public final View f318392e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar, View itemView) {
        super(rVar, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318391d = (TextView) itemView.findViewById(R.id.jyf);
        this.f318392e = itemView.findViewById(R.id.qg6);
    }
}
