package su3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class y0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f359211d;

    /* renamed from: e, reason: collision with root package name */
    public final FrameLayout f359212e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f359213f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f359214g;

    /* renamed from: h, reason: collision with root package name */
    public final FrameLayout f359215h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f359216i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f359217m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f359218n;

    /* renamed from: o, reason: collision with root package name */
    public final LinearLayout f359219o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f359220p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f359221q;

    /* renamed from: r, reason: collision with root package name */
    public final FrameLayout f359222r;

    /* renamed from: s, reason: collision with root package name */
    public final ImageView f359223s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f359224t;

    public y0(View view, w0 w0Var) {
        super(view);
        this.f359211d = (ImageView) view.findViewById(R.id.n5i);
        this.f359212e = (FrameLayout) view.findViewById(R.id.n5m);
        this.f359213f = (ImageView) view.findViewById(R.id.n5k);
        this.f359214g = (ImageView) view.findViewById(R.id.n5l);
        this.f359215h = (FrameLayout) view.findViewById(R.id.n5n);
        this.f359216i = (ViewGroup) view.findViewById(R.id.n1u);
        this.f359217m = (TextView) view.findViewById(R.id.obc);
        this.f359218n = (TextView) view.findViewById(R.id.f40666cu2);
        this.f359219o = (LinearLayout) view.findViewById(R.id.f41756h75);
        this.f359220p = (ImageView) view.findViewById(R.id.f43209n41);
        this.f359221q = (TextView) view.findViewById(R.id.f43210n42);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.b0r);
        this.f359222r = frameLayout;
        this.f359223s = (ImageView) view.findViewById(R.id.b0p);
        this.f359224t = (TextView) view.findViewById(R.id.b1m);
        frameLayout.setOnClickListener(w0Var);
    }

    public void h(int i16) {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardSubItemViewHolder");
        bv3.y0.o(this.f359211d, false);
        bv3.y0.o(this.f359213f, false);
        bv3.y0.o(this.f359216i, false);
        bv3.y0.o(this.f359217m, false);
        bv3.y0.o(this.f359218n, false);
        bv3.y0.o(this.f359220p, false);
        bv3.y0.o(this.f359221q, false);
        FrameLayout frameLayout = this.f359222r;
        bv3.y0.o(frameLayout, false);
        bv3.y0.o(this.f359223s, false);
        bv3.y0.o(this.f359224t, false);
        frameLayout.setTag(Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardSubItemViewHolder");
    }
}
