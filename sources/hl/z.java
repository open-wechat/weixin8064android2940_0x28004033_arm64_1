package hl;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public final View f263065a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f263066b;

    /* renamed from: c, reason: collision with root package name */
    public MMTextView f263067c;

    /* renamed from: d, reason: collision with root package name */
    public MMTextView f263068d;

    /* renamed from: e, reason: collision with root package name */
    public MMTextView f263069e;

    public z(View view) {
        this.f263065a = view;
    }

    public MMTextView a() {
        if (this.f263069e == null) {
            this.f263069e = (MMTextView) this.f263065a.findViewById(R.id.sdg);
        }
        return this.f263069e;
    }
}
