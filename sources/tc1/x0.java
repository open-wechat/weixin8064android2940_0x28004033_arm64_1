package tc1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public final class x0 extends y0 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f363576d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f363577e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f363578f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f363579g;

    /* renamed from: h, reason: collision with root package name */
    public final LinearLayout f363580h;

    /* renamed from: i, reason: collision with root package name */
    public final Button f363581i;

    /* JADX WARN: Illegal instructions before constructor call */
    public x0(ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ha, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        super(viewInflate, null);
        this.f363576d = (ImageView) this.itemView.findViewById(R.id.ouo);
        this.f363577e = (TextView) this.itemView.findViewById(R.id.our);
        this.f363578f = (TextView) this.itemView.findViewById(R.id.q26);
        this.f363579g = (TextView) this.itemView.findViewById(R.id.out);
        this.f363580h = (LinearLayout) this.itemView.findViewById(R.id.qxo);
        this.f363581i = (Button) this.itemView.findViewById(R.id.ct6);
    }
}
