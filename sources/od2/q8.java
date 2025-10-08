package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class q8 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final ImageView f318498d;

    /* renamed from: e */
    public final TextView f318499e;

    /* renamed from: f */
    public final TextView f318500f;

    /* renamed from: g */
    public final WeImageView f318501g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(v8 v8Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.p3u);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f318498d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.p49);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f318499e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.p48);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f318500f = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.p3v);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f318501g = (WeImageView) viewFindViewById4;
    }
}
