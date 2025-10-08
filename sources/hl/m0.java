package hl;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262791a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f262792b;

    /* renamed from: c, reason: collision with root package name */
    public RelativeLayout f262793c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f262794d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f262795e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f262796f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f262797g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f262798h;

    public m0(View view) {
        this.f262791a = view;
    }

    public TextView a() {
        if (this.f262794d == null) {
            this.f262794d = (TextView) this.f262791a.findViewById(R.id.bjp);
        }
        return this.f262794d;
    }

    public FrameLayout b() {
        if (this.f262797g == null) {
            this.f262797g = (FrameLayout) this.f262791a.findViewById(R.id.jts);
        }
        return this.f262797g;
    }

    public ImageView c() {
        if (this.f262795e == null) {
            this.f262795e = (ImageView) this.f262791a.findViewById(R.id.jtt);
        }
        return this.f262795e;
    }

    public ImageView d() {
        if (this.f262792b == null) {
            this.f262792b = (ImageView) this.f262791a.findViewById(R.id.jtx);
        }
        return this.f262792b;
    }

    public ImageView e() {
        if (this.f262798h == null) {
            this.f262798h = (ImageView) this.f262791a.findViewById(R.id.lgx);
        }
        return this.f262798h;
    }
}
