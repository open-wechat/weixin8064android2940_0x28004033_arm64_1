package ir0;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes6.dex */
public final class q extends r {

    /* renamed from: d, reason: collision with root package name */
    public final MMRoundCornerImageView f272141d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f272142e;

    /* renamed from: f, reason: collision with root package name */
    public final ProgressBar f272143f;

    /* renamed from: g, reason: collision with root package name */
    public final View f272144g;

    /* renamed from: h, reason: collision with root package name */
    public final View f272145h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.f43439o14);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f272141d = (MMRoundCornerImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.o1a);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f272142e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.d3u);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f272143f = (ProgressBar) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.q4i);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f272144g = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.o1h);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f272145h = viewFindViewById5;
    }
}
