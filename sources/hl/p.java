package hl;

import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public final View f262843a;

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f262844b;

    /* renamed from: c, reason: collision with root package name */
    public WeImageView f262845c;

    /* renamed from: d, reason: collision with root package name */
    public MMTextView f262846d;

    public p(View view) {
        this.f262843a = view;
    }

    public LinearLayout a() {
        if (this.f262844b == null) {
            this.f262844b = (LinearLayout) this.f262843a.findViewById(R.id.sk7);
        }
        return this.f262844b;
    }

    public WeImageView b() {
        if (this.f262845c == null) {
            this.f262845c = (WeImageView) this.f262843a.findViewById(R.id.sk8);
        }
        return this.f262845c;
    }

    public MMTextView c() {
        if (this.f262846d == null) {
            this.f262846d = (MMTextView) this.f262843a.findViewById(R.id.sk9);
        }
        return this.f262846d;
    }
}
