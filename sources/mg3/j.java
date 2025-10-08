package mg3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f304899d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f304900e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f304901f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.f41436fz0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f304899d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.f42768lb1);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f304900e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f42767lb0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f304901f = (TextView) viewFindViewById3;
    }
}
