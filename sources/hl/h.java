package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    public final View f262647a;

    /* renamed from: b, reason: collision with root package name */
    public MMTextView f262648b;

    /* renamed from: c, reason: collision with root package name */
    public MMTextView f262649c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f262650d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f262651e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f262652f;

    /* renamed from: g, reason: collision with root package name */
    public MMTextView f262653g;

    public h(View view) {
        this.f262647a = view;
    }

    public ImageView a() {
        if (this.f262651e == null) {
            this.f262651e = (ImageView) this.f262647a.findViewById(R.id.f40329bk2);
        }
        return this.f262651e;
    }

    public MMTextView b() {
        if (this.f262648b == null) {
            this.f262648b = (MMTextView) this.f262647a.findViewById(R.id.bpv);
        }
        return this.f262648b;
    }

    public MMTextView c() {
        if (this.f262649c == null) {
            this.f262649c = (MMTextView) this.f262647a.findViewById(R.id.br9);
        }
        return this.f262649c;
    }

    public MMTextView d() {
        if (this.f262653g == null) {
            this.f262653g = (MMTextView) this.f262647a.findViewById(R.id.brd);
        }
        return this.f262653g;
    }
}
