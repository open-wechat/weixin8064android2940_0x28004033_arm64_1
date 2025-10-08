package wf4;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class o0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f391703d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f391704e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f391705f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f391706g;

    /* renamed from: h, reason: collision with root package name */
    public final View f391707h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f391703d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.pyg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391704e = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.pyh);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f391705f = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.pye);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f391706g = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.pyf);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f391707h = viewFindViewById4;
    }
}
