package k83;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class r5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f287603d;

    /* renamed from: e, reason: collision with root package name */
    public final View f287604e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a9m);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f287603d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.gz8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f287604e = viewFindViewById2;
    }
}
