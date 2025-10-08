package cz4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class v1 extends xy4.k {

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f207253m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f207254n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.gfu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f207253m = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.gg_);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f207254n = textView;
        View viewFindViewById3 = itemView.findViewById(R.id.gfv);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        imageView.setImageResource(R.drawable.as8);
        imageView.setVisibility(0);
        textView.setVisibility(0);
    }
}
