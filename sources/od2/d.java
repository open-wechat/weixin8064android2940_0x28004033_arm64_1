package od2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class d extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f318060d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f318061e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f318062f;

    /* renamed from: g, reason: collision with root package name */
    public final View f318063g;

    /* renamed from: h, reason: collision with root package name */
    public qd2.k f318064h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f318060d = (TextView) itemView.findViewById(R.id.gpb);
        this.f318061e = (TextView) itemView.findViewById(R.id.gjf);
        this.f318062f = (ImageView) itemView.findViewById(R.id.gln);
        this.f318063g = itemView.findViewById(R.id.ofy);
    }
}
