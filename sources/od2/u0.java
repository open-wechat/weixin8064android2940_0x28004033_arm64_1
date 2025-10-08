package od2;

import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class u0 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f318593d;

    /* renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f318594e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f318595f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f318596g;

    /* renamed from: h, reason: collision with root package name */
    public final EditText f318597h;

    /* renamed from: i, reason: collision with root package name */
    public final FrameLayout f318598i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f318599m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(g1 g1Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318593d = (ConstraintLayout) itemView.findViewById(R.id.jxy);
        this.f318594e = (ConstraintLayout) itemView.findViewById(R.id.rab);
        this.f318595f = (WeImageView) itemView.findViewById(R.id.jzi);
        this.f318596g = (WeImageView) itemView.findViewById(R.id.jz8);
        this.f318597h = (EditText) itemView.findViewById(R.id.jzh);
        this.f318598i = (FrameLayout) itemView.findViewById(R.id.mx5);
        this.f318599m = (TextView) itemView.findViewById(R.id.f43163rb3);
    }
}
