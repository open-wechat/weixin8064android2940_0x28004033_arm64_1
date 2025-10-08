package bg2;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class a1 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f15486d;

    /* renamed from: e, reason: collision with root package name */
    public final View f15487e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f15486d = (TextView) itemView.findViewById(R.id.nqn);
        this.f15487e = itemView.findViewById(R.id.nqm);
    }
}
