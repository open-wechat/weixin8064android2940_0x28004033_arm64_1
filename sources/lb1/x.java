package lb1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class x extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final y f297306d;

    /* renamed from: e */
    public final ImageView f297307e;

    /* renamed from: f */
    public final TextView f297308f;

    /* renamed from: g */
    public final TextView f297309g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y adapter, View view) {
        super(view);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        this.f297306d = adapter;
        View viewFindViewById = view.findViewById(R.id.kun);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f297307e = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.kuo);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f297308f = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.kup);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f297309g = (TextView) viewFindViewById3;
    }
}
