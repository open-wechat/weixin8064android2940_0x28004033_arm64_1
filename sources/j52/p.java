package j52;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f277153d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f277154e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f277155f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f277156g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f277153d = (ImageView) itemView.findViewById(R.id.f2p);
        this.f277154e = (TextView) itemView.findViewById(R.id.grm);
        this.f277155f = (TextView) itemView.findViewById(R.id.f2_);
        this.f277156g = (TextView) itemView.findViewById(R.id.f41209f30);
    }
}
