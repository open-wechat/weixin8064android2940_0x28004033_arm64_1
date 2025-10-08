package cz4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class b2 extends xy4.k {

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f207076m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f207077n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.gfu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f207076m = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.gfq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f207077n = (TextView) viewFindViewById2;
    }
}
