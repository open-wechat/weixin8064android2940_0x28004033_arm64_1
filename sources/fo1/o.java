package fo1;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes13.dex */
public class o extends h3 {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f232302s = 0;

    /* renamed from: d, reason: collision with root package name */
    public final View f232303d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f232304e;

    /* renamed from: f, reason: collision with root package name */
    public final MMPinProgressBtn f232305f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f232306g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f232307h;

    /* renamed from: i, reason: collision with root package name */
    public final View f232308i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f232309m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f232310n;

    /* renamed from: o, reason: collision with root package name */
    public final CheckBox f232311o;

    /* renamed from: p, reason: collision with root package name */
    public final View f232312p;

    /* renamed from: q, reason: collision with root package name */
    public final ProgressBar f232313q;

    /* renamed from: r, reason: collision with root package name */
    public final ImageView f232314r;

    public o(View view) {
        super(view);
        this.f232303d = view.findViewById(R.id.cgc);
        ImageView imageView = (ImageView) view.findViewById(R.id.cl7);
        this.f232304e = imageView;
        this.f232305f = (MMPinProgressBtn) view.findViewById(R.id.d4_);
        this.f232313q = (ProgressBar) view.findViewById(R.id.imb);
        this.f232308i = view.findViewById(R.id.f43703p05);
        this.f232309m = (TextView) view.findViewById(R.id.p0p);
        this.f232306g = (TextView) view.findViewById(R.id.e2k);
        this.f232307h = (TextView) view.findViewById(R.id.e2m);
        this.f232310n = (ImageView) view.findViewById(R.id.jc6);
        this.f232311o = (CheckBox) view.findViewById(R.id.mie);
        View viewFindViewById = view.findViewById(R.id.mke);
        this.f232312p = viewFindViewById;
        this.f232314r = (ImageView) view.findViewById(R.id.dhh);
        imageView.setOnClickListener(new m(this));
        viewFindViewById.setOnClickListener(new n(this));
    }
}
