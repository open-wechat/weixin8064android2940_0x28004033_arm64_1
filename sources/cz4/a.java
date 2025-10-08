package cz4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class a extends xy4.k {

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f207037m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f207038n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f207039o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.gfu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f207037m = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.gfv);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.f207038n = imageView;
        View viewFindViewById3 = itemView.findViewById(R.id.gfq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f207039o = (TextView) viewFindViewById3;
        imageView.setVisibility(8);
    }
}
