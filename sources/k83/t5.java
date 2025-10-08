package k83;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f287623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.n0j);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.f287623d = (RelativeLayout) viewFindViewById;
    }
}
