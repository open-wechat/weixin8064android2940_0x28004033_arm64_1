package fo1;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes13.dex */
public class r extends h3 {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f232316t = 0;

    /* renamed from: d, reason: collision with root package name */
    public final LinearLayout f232317d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f232318e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f232319f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f232320g;

    /* renamed from: h, reason: collision with root package name */
    public final CheckBox f232321h;

    /* renamed from: i, reason: collision with root package name */
    public final View f232322i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f232323m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f232324n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f232325o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f232326p;

    /* renamed from: q, reason: collision with root package name */
    public final ProgressBar f232327q;

    /* renamed from: r, reason: collision with root package name */
    public final MMPinProgressBtn f232328r;

    /* renamed from: s, reason: collision with root package name */
    public final View f232329s;

    public r(View view) {
        super(view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.cgc);
        this.f232317d = linearLayout;
        this.f232318e = (ImageView) view.findViewById(R.id.a_4);
        this.f232319f = (TextView) view.findViewById(R.id.k3s);
        this.f232320g = (TextView) view.findViewById(R.id.o7z);
        this.f232321h = (CheckBox) view.findViewById(R.id.mie);
        View viewFindViewById = view.findViewById(R.id.f43071mj2);
        this.f232322i = viewFindViewById;
        this.f232323m = (ImageView) view.findViewById(R.id.dhh);
        this.f232324n = (ImageView) view.findViewById(R.id.h6y);
        this.f232325o = (TextView) view.findViewById(R.id.odf);
        this.f232326p = (TextView) view.findViewById(R.id.cwk);
        this.f232328r = (MMPinProgressBtn) view.findViewById(R.id.d4_);
        this.f232327q = (ProgressBar) view.findViewById(R.id.imb);
        this.f232329s = view.findViewById(R.id.d0v);
        linearLayout.setOnClickListener(new p(this));
        viewFindViewById.setOnClickListener(new q(this));
    }
}
