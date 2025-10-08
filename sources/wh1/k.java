package wh1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.view.CircleAnimateView;
import com.tencent.mm.plugin.ball.view.CircleImageView;

/* loaded from: classes13.dex */
public class k extends h3 {

    /* renamed from: d */
    public BallInfo f392034d;

    /* renamed from: e */
    public int f392035e;

    /* renamed from: f */
    public final CircleImageView f392036f;

    /* renamed from: g */
    public final CircleAnimateView f392037g;

    /* renamed from: h */
    public final ImageView f392038h;

    /* renamed from: i */
    public final FrameLayout f392039i;

    /* renamed from: m */
    public final TextView f392040m;

    /* renamed from: n */
    public final TextView f392041n;

    /* renamed from: o */
    public final LinearLayout f392042o;

    /* renamed from: p */
    public final ImageView f392043p;

    /* renamed from: q */
    public final ImageView f392044q;

    /* renamed from: r */
    public final LinearLayout f392045r;

    /* renamed from: s */
    public final LinearLayout f392046s;

    /* renamed from: t */
    public int f392047t;

    /* renamed from: u */
    public Drawable f392048u;

    /* renamed from: v */
    public final View f392049v;

    public k(b bVar, View view, View view2) {
        super(view);
        this.f392047t = -1;
        this.f392048u = null;
        this.f392036f = (CircleImageView) view.findViewById(R.id.h5v);
        this.f392037g = (CircleAnimateView) view.findViewById(R.id.h5s);
        this.f392038h = (ImageView) view.findViewById(R.id.lxg);
        this.f392039i = (FrameLayout) view.findViewById(R.id.lxf);
        this.f392040m = (TextView) view.findViewById(R.id.k3j);
        this.f392041n = (TextView) view.findViewById(R.id.k3i);
        this.f392042o = (LinearLayout) view.findViewById(R.id.k3g);
        this.f392043p = (ImageView) view.findViewById(R.id.a4n);
        this.f392044q = (ImageView) view.findViewById(R.id.u5j);
        this.f392045r = (LinearLayout) view.findViewById(R.id.jgf);
        this.f392046s = (LinearLayout) view.findViewById(R.id.jgh);
        this.f392049v = view2;
    }
}
