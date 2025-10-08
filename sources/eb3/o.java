package eb3;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gif.MMAnimateView;

/* loaded from: classes7.dex */
public final class o extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f220127d;

    /* renamed from: e, reason: collision with root package name */
    public final View f220128e;

    /* renamed from: f, reason: collision with root package name */
    public final MMAnimateView f220129f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.k3f);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f220127d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.hc7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f220128e = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.m9f);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f220129f = (MMAnimateView) viewFindViewById3;
    }
}
