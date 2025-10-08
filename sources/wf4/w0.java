package wf4;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class w0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f391758d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f391759e;

    /* renamed from: f, reason: collision with root package name */
    public final LinearLayout f391760f;

    /* renamed from: g, reason: collision with root package name */
    public final u f391761g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f391758d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.pyn);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391759e = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.pyl);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f391760f = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.q2m);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f391761g = new u(context, (LinearLayout) viewFindViewById3);
    }
}
