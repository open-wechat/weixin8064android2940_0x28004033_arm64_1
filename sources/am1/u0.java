package am1;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f4427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.o3b);
        kotlin.jvm.internal.o.d(viewFindViewById);
        this.f4427d = (TextView) viewFindViewById;
    }
}
