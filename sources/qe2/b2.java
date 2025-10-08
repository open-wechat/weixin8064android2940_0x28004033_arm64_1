package qe2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f336096d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f336097e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f336096d = (ImageView) itemView.findViewById(R.id.q6q);
        this.f336097e = (TextView) itemView.findViewById(R.id.q6a);
    }
}
