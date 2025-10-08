package wf4;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class n0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f391694d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f391695e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f391696f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f391697g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f391694d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.py9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391695e = (ImageView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.py_);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f391696f = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.py8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f391697g = (TextView) viewFindViewById3;
    }
}
