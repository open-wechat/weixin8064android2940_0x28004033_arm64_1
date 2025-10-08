package xf4;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public final class u0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f423181d;

    /* renamed from: e, reason: collision with root package name */
    public final RelativeLayout f423182e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f423183f;

    /* renamed from: g, reason: collision with root package name */
    public final View f423184g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f423185h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f423181d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.q2_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f423182e = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.q2a);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f423183f = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.q29);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f423184g = viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.q28);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f423185h = (TextView) viewFindViewById4;
    }
}
