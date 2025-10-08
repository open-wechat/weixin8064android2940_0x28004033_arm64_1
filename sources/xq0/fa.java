package xq0;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;

/* loaded from: classes6.dex */
public final class fa extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public String f426361d;

    /* renamed from: e, reason: collision with root package name */
    public final MMRoundCornerImageView f426362e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f426363f;

    /* renamed from: g, reason: collision with root package name */
    public final ProgressBar f426364g;

    /* renamed from: h, reason: collision with root package name */
    public final View f426365h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f426361d = "kEmptyTemplateId";
        View viewFindViewById = itemView.findViewById(R.id.f43439o14);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f426362e = (MMRoundCornerImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.o1a);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f426363f = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.d3u);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f426364g = (ProgressBar) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.q4i);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f426365h = viewFindViewById4;
    }
}
