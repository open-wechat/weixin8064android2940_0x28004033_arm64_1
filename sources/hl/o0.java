package hl;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262831a;

    /* renamed from: b, reason: collision with root package name */
    public MMTextView f262832b;

    /* renamed from: c, reason: collision with root package name */
    public MMTextView f262833c;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f262834d;

    /* renamed from: e, reason: collision with root package name */
    public MMTextView f262835e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f262836f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f262837g;

    /* renamed from: h, reason: collision with root package name */
    public MMImageView f262838h;

    public o0(View view) {
        this.f262831a = view;
    }

    public LinearLayout a() {
        if (this.f262837g == null) {
            this.f262837g = (LinearLayout) this.f262831a.findViewById(R.id.txy);
        }
        return this.f262837g;
    }

    public WeImageView b() {
        if (this.f262834d == null) {
            this.f262834d = (WeImageView) this.f262831a.findViewById(R.id.ne8);
        }
        return this.f262834d;
    }

    public MMTextView c() {
        if (this.f262832b == null) {
            this.f262832b = (MMTextView) this.f262831a.findViewById(R.id.nec);
        }
        return this.f262832b;
    }

    public MMImageView d() {
        if (this.f262838h == null) {
            this.f262838h = (MMImageView) this.f262831a.findViewById(R.id.f43475o70);
        }
        return this.f262838h;
    }

    public MMTextView e() {
        if (this.f262835e == null) {
            this.f262835e = (MMTextView) this.f262831a.findViewById(R.id.odf);
        }
        return this.f262835e;
    }
}
