package tc1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class u0 extends y0 {

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f363566d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f363567e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f363568f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f363569g;

    /* JADX WARN: Illegal instructions before constructor call */
    public u0(ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.h_, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        super(viewInflate, null);
        this.f363566d = (LinearLayout) this.itemView.findViewById(R.id.a1_);
        this.f363567e = (ImageView) this.itemView.findViewById(R.id.a18);
        this.f363568f = (TextView) this.itemView.findViewById(R.id.a1q);
        this.f363569g = (TextView) this.itemView.findViewById(R.id.ou5);
    }
}
