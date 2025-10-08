package od2;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.EllipsizeTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class z2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f318747d;

    /* renamed from: e, reason: collision with root package name */
    public final EllipsizeTextView f318748e;

    /* renamed from: f, reason: collision with root package name */
    public final CheckBox f318749f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f318750g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(f3 f3Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318747d = (ImageView) itemView.findViewById(R.id.jbf);
        this.f318748e = (EllipsizeTextView) itemView.findViewById(R.id.jbl);
        this.f318749f = (CheckBox) itemView.findViewById(R.id.jbg);
        this.f318750g = (WeImageView) itemView.findViewById(R.id.jbj);
    }
}
