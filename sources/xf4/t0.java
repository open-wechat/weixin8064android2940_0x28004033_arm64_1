package xf4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class t0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f423177d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f423178e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f423179f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f423177d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.q2z);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f423178e = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f43801q30);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f423179f = (TextView) viewFindViewById2;
    }
}
