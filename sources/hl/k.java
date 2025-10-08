package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;

/* loaded from: classes7.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final View f262738a;

    /* renamed from: b, reason: collision with root package name */
    public RoundLinearLayout f262739b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f262740c;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f262741d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f262742e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f262743f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f262744g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f262745h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f262746i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f262747j;

    /* renamed from: k, reason: collision with root package name */
    public LinearLayout f262748k;

    /* renamed from: l, reason: collision with root package name */
    public ImageIndicatorView f262749l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f262750m;

    public k(View view) {
        this.f262738a = view;
    }

    public RoundLinearLayout a() {
        if (this.f262739b == null) {
            this.f262739b = (RoundLinearLayout) this.f262738a.findViewById(R.id.bkg);
        }
        return this.f262739b;
    }

    public LinearLayout b() {
        if (this.f262748k == null) {
            this.f262748k = (LinearLayout) this.f262738a.findViewById(R.id.qza);
        }
        return this.f262748k;
    }
}
