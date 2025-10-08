package hl;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final View f262783a;

    /* renamed from: b, reason: collision with root package name */
    public FrameLayout f262784b;

    /* renamed from: c, reason: collision with root package name */
    public ProgressBar f262785c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f262786d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f262787e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f262788f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f262789g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f262790h;

    public m(View view) {
        this.f262783a = view;
    }

    public FrameLayout a() {
        if (this.f262784b == null) {
            this.f262784b = (FrameLayout) this.f262783a.findViewById(R.id.bkg);
        }
        return this.f262784b;
    }

    public ImageView b() {
        if (this.f262786d == null) {
            this.f262786d = (ImageView) this.f262783a.findViewById(R.id.bkm);
        }
        return this.f262786d;
    }

    public ImageView c() {
        if (this.f262789g == null) {
            this.f262789g = (ImageView) this.f262783a.findViewById(R.id.bko);
        }
        return this.f262789g;
    }

    public ProgressBar d() {
        if (this.f262787e == null) {
            this.f262787e = (ProgressBar) this.f262783a.findViewById(R.id.ott);
        }
        return this.f262787e;
    }

    public TextView e() {
        if (this.f262788f == null) {
            this.f262788f = (TextView) this.f262783a.findViewById(R.id.otu);
        }
        return this.f262788f;
    }

    public LinearLayout f() {
        if (this.f262790h == null) {
            this.f262790h = (LinearLayout) this.f262783a.findViewById(R.id.otv);
        }
        return this.f262790h;
    }
}
