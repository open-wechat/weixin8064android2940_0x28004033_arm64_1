package p44;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f324392d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f324393e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f324394f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(View itemView) {
        super(itemView);
        o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.p1k);
        o.f(viewFindViewById, "findViewById(...)");
        this.f324392d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.b2w);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f324393e = (ImageView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.k3s);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f324394f = (TextView) viewFindViewById3;
    }
}
