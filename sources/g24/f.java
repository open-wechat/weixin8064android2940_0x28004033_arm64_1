package g24;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class f extends h3 {

    /* renamed from: d */
    public final View f235253d;

    /* renamed from: e */
    public final TextView f235254e;

    /* renamed from: f */
    public final ImageView f235255f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.nnv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f235253d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.cqs);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f235254e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.a4f);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f235255f = (ImageView) viewFindViewById3;
    }
}
