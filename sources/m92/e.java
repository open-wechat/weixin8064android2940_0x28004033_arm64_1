package m92;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e extends a {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f303625d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f303626e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f303627f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f303628g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageView f303629h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f303630i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f303631m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f303632n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        this.f303625d = (TextView) itemView.findViewById(R.id.iaz);
        this.f303626e = (TextView) itemView.findViewById(R.id.f42018ib3);
        this.f303627f = (WeImageView) itemView.findViewById(R.id.enz);
        this.f303628g = (WeImageView) itemView.findViewById(R.id.ehp);
        this.f303629h = (ImageView) itemView.findViewById(R.id.mqa);
        this.f303630i = (TextView) itemView.findViewById(R.id.gsc);
        this.f303631m = (ImageView) itemView.findViewById(R.id.qz7);
        this.f303632n = (TextView) itemView.findViewById(R.id.f42019ib4);
    }
}
