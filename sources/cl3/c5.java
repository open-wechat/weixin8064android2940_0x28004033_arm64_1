package cl3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class c5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f24783d;

    /* renamed from: e */
    public final TextView f24784e;

    /* renamed from: f */
    public final TextView f24785f;

    /* renamed from: g */
    public final TextView f24786g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(d5 d5Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.rap);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f24783d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.rar);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f24784e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.raq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f24785f = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.ras);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f24786g = (TextView) viewFindViewById4;
    }
}
