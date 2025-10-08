package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final View f262823a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f262824b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f262825c;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f262826d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f262827e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressBar f262828f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f262829g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f262830h;

    public o(View view) {
        this.f262823a = view;
    }

    public TextView a() {
        if (this.f262830h == null) {
            this.f262830h = (TextView) this.f262823a.findViewById(R.id.bp6);
        }
        return this.f262830h;
    }

    public TextView b() {
        if (this.f262824b == null) {
            this.f262824b = (TextView) this.f262823a.findViewById(R.id.bp8);
        }
        return this.f262824b;
    }
}
