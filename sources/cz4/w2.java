package cz4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class w2 extends xy4.k {

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f207275m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f207276n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f207277o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.gfu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f207275m = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.gfq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f207276n = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.gg_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        this.f207277o = textView;
        textView.setVisibility(0);
    }
}
