package cc2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class d6 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f22159d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f22160e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f22161f;

    /* renamed from: g, reason: collision with root package name */
    public final View f22162g;

    /* renamed from: h, reason: collision with root package name */
    public final View f22163h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f22159d = (TextView) itemView.findViewById(R.id.obc);
        this.f22160e = (WeImageView) itemView.findViewById(R.id.h5n);
        this.f22161f = (ImageView) itemView.findViewById(R.id.f41748h62);
        this.f22162g = itemView.findViewById(R.id.k_2);
        this.f22163h = itemView.findViewById(R.id.lqk);
    }
}
