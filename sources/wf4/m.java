package wf4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class m extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f391682d;

    /* renamed from: e, reason: collision with root package name */
    public final View f391683e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f391684f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f391685g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f391686h;

    /* renamed from: i, reason: collision with root package name */
    public final View f391687i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f391682d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.q2l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391683e = viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.pxt);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f391684f = (ImageView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.pxv);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f391685g = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.pxs);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f391686h = (TextView) viewFindViewById4;
        View viewFindViewById5 = this.itemView.findViewById(R.id.pxu);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f391687i = viewFindViewById5;
    }
}
