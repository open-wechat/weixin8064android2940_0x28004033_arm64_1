package ep1;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f222713d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f222714e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f222715f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f222716g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f222717h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f222713d = root;
        View viewFindViewById = this.itemView.findViewById(R.id.guw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f222713d = viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.f41670gv1);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f222714e = (TextView) viewFindViewById2;
        View viewFindViewById3 = this.itemView.findViewById(R.id.guy);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.f222715f = (TextView) viewFindViewById3;
        View viewFindViewById4 = this.itemView.findViewById(R.id.f41669gv0);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.f222716g = (TextView) viewFindViewById4;
        View viewFindViewById5 = this.itemView.findViewById(R.id.guz);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.f222717h = (TextView) viewFindViewById5;
    }
}
