package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.ui.widget.progress.RoundProgressBtn;

/* loaded from: classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final View f262698a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f262699b;

    /* renamed from: c, reason: collision with root package name */
    public RelativeLayout f262700c;

    /* renamed from: d, reason: collision with root package name */
    public MMTextView f262701d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f262702e;

    /* renamed from: f, reason: collision with root package name */
    public MMNeat7extView f262703f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f262704g;

    /* renamed from: h, reason: collision with root package name */
    public MMImageView f262705h;

    /* renamed from: i, reason: collision with root package name */
    public RoundProgressBtn f262706i;

    /* renamed from: j, reason: collision with root package name */
    public View f262707j;

    /* renamed from: k, reason: collision with root package name */
    public LinearLayout f262708k;

    /* renamed from: l, reason: collision with root package name */
    public ProgressBar f262709l;

    public j(View view) {
        this.f262698a = view;
    }

    public TextView a() {
        if (this.f262702e == null) {
            this.f262702e = (TextView) this.f262698a.findViewById(R.id.f40322bj1);
        }
        return this.f262702e;
    }

    public MMTextView b() {
        if (this.f262701d == null) {
            this.f262701d = (MMTextView) this.f262698a.findViewById(R.id.f40323bj2);
        }
        return this.f262701d;
    }

    public WeImageView c() {
        if (this.f262704g == null) {
            this.f262704g = (WeImageView) this.f262698a.findViewById(R.id.bj_);
        }
        return this.f262704g;
    }

    public View d() {
        if (this.f262707j == null) {
            this.f262707j = this.f262698a.findViewById(R.id.bjl);
        }
        return this.f262707j;
    }

    public MMImageView e() {
        if (this.f262705h == null) {
            this.f262705h = (MMImageView) this.f262698a.findViewById(R.id.bjs);
        }
        return this.f262705h;
    }

    public RoundProgressBtn f() {
        if (this.f262706i == null) {
            this.f262706i = (RoundProgressBtn) this.f262698a.findViewById(R.id.bl6);
        }
        return this.f262706i;
    }
}
