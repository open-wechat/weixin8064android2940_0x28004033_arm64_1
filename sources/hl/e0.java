package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;

/* loaded from: classes7.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262585a;

    /* renamed from: b, reason: collision with root package name */
    public RoundLinearLayout f262586b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f262587c;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f262588d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f262589e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f262590f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f262591g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f262592h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f262593i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f262594j;

    /* renamed from: k, reason: collision with root package name */
    public LinearLayout f262595k;

    /* renamed from: l, reason: collision with root package name */
    public ImageIndicatorView f262596l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f262597m;

    public e0(View view) {
        this.f262585a = view;
    }

    public RoundLinearLayout a() {
        if (this.f262586b == null) {
            this.f262586b = (RoundLinearLayout) this.f262585a.findViewById(R.id.bkg);
        }
        return this.f262586b;
    }

    public LinearLayout b() {
        if (this.f262595k == null) {
            this.f262595k = (LinearLayout) this.f262585a.findViewById(R.id.qza);
        }
        return this.f262595k;
    }
}
