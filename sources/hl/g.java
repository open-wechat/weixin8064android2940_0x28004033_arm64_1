package hl;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final View f262619a;

    /* renamed from: b, reason: collision with root package name */
    public RoundLinearLayout f262620b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f262621c;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f262622d;

    /* renamed from: e, reason: collision with root package name */
    public MMTextView f262623e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f262624f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f262625g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f262626h;

    /* renamed from: i, reason: collision with root package name */
    public MMTextView f262627i;

    /* renamed from: j, reason: collision with root package name */
    public MMTextView f262628j;

    /* renamed from: k, reason: collision with root package name */
    public ImageView f262629k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f262630l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f262631m;

    /* renamed from: n, reason: collision with root package name */
    public LinearLayout f262632n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f262633o;

    /* renamed from: p, reason: collision with root package name */
    public MMTextView f262634p;

    /* renamed from: q, reason: collision with root package name */
    public FrameLayout f262635q;

    public g(View view) {
        this.f262619a = view;
    }

    public FrameLayout a() {
        if (this.f262624f == null) {
            this.f262624f = (FrameLayout) this.f262619a.findViewById(R.id.tmk);
        }
        return this.f262624f;
    }

    public ImageView b() {
        if (this.f262621c == null) {
            this.f262621c = (ImageView) this.f262619a.findViewById(R.id.tml);
        }
        return this.f262621c;
    }

    public LinearLayout c() {
        if (this.f262631m == null) {
            this.f262631m = (LinearLayout) this.f262619a.findViewById(R.id.tmm);
        }
        return this.f262631m;
    }

    public ImageView d() {
        if (this.f262625g == null) {
            this.f262625g = (ImageView) this.f262619a.findViewById(R.id.tmp);
        }
        return this.f262625g;
    }

    public FrameLayout e() {
        if (this.f262635q == null) {
            this.f262635q = (FrameLayout) this.f262619a.findViewById(R.id.u48);
        }
        return this.f262635q;
    }

    public ImageView f() {
        if (this.f262626h == null) {
            this.f262626h = (ImageView) this.f262619a.findViewById(R.id.u49);
        }
        return this.f262626h;
    }

    public ImageView g() {
        if (this.f262629k == null) {
            this.f262629k = (ImageView) this.f262619a.findViewById(R.id.u4_);
        }
        return this.f262629k;
    }

    public LinearLayout h() {
        if (this.f262632n == null) {
            this.f262632n = (LinearLayout) this.f262619a.findViewById(R.id.u4h);
        }
        return this.f262632n;
    }
}
