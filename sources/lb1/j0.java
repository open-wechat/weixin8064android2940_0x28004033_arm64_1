package lb1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class j0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final l0 f297157d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f297158e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f297159f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f297160g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 adapter, View view) {
        super(view);
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        this.f297157d = adapter;
        View viewFindViewById = view.findViewById(R.id.kuo);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f297158e = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.kup);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f297159f = (TextView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.kum);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f297160g = (ImageView) viewFindViewById3;
    }
}
