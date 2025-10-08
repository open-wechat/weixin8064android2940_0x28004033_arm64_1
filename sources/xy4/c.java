package xy4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f428406d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.obc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f428406d = (TextView) viewFindViewById;
    }
}
