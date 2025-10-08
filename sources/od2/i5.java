package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i5 extends e5 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f318266d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f318267e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(f6 f6Var, View itemView) {
        super(f6Var, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318266d = (TextView) itemView.findViewById(R.id.e1f);
        this.f318267e = (TextView) itemView.findViewById(R.id.e1g);
    }
}
