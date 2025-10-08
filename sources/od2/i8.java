package od2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class i8 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f318272d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f318273e;

    /* renamed from: f, reason: collision with root package name */
    public String f318274f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k8 f318275g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(k8 k8Var, View viewItem) {
        super(viewItem);
        kotlin.jvm.internal.o.g(viewItem, "viewItem");
        this.f318275g = k8Var;
        this.f318272d = viewItem;
        this.itemView.setOnTouchListener(e8.f318104d);
        this.itemView.setOnLongClickListener(new f8(this));
        View viewFindViewById = viewItem.findViewById(R.id.pnw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f318273e = (TextView) viewFindViewById;
        this.f318274f = "";
    }
}
