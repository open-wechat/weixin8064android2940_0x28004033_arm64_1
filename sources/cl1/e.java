package cl1;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class e extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f24620d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f24621e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f24622f;

    /* renamed from: g, reason: collision with root package name */
    public final View f24623g;

    /* renamed from: h, reason: collision with root package name */
    public final View f24624h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f24620d = (TextView) itemView.findViewById(R.id.obc);
        this.f24621e = (WeImageView) itemView.findViewById(R.id.h5n);
        this.f24622f = (ImageView) itemView.findViewById(R.id.f41748h62);
        this.f24623g = itemView.findViewById(R.id.k_2);
        this.f24624h = itemView.findViewById(R.id.lqk);
    }
}
