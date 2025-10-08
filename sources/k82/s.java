package k82;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class s extends h3 {

    /* renamed from: d */
    public final ImageView f287234d;

    /* renamed from: e */
    public final TextView f287235e;

    /* renamed from: f */
    public final WeImageView f287236f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.ql_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f287234d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.qla);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f287235e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.qlb);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f287236f = (WeImageView) viewFindViewById3;
    }
}
