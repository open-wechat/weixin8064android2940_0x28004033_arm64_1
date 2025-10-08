package ig3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class u extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f269991d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.an6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269991d = (TextView) viewFindViewById;
    }
}
