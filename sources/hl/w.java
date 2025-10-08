package hl;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public final View f263018a;

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f263019b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f263020c;

    /* renamed from: d, reason: collision with root package name */
    public WeImageView f263021d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f263022e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f263023f;

    /* renamed from: g, reason: collision with root package name */
    public View f263024g;

    public w(View view) {
        this.f263018a = view;
    }

    public LinearLayout a() {
        if (this.f263023f == null) {
            this.f263023f = (LinearLayout) this.f263018a.findViewById(R.id.ltc);
        }
        return this.f263023f;
    }

    public LinearLayout b() {
        if (this.f263019b == null) {
            this.f263019b = (LinearLayout) this.f263018a.findViewById(R.id.lto);
        }
        return this.f263019b;
    }
}
