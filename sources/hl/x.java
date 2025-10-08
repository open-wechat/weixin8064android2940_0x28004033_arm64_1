package hl;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes9.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public final View f263036a;

    /* renamed from: b, reason: collision with root package name */
    public WeImageView f263037b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f263038c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f263039d;

    public x(View view) {
        this.f263036a = view;
    }

    public LinearLayout a() {
        if (this.f263038c == null) {
            this.f263038c = (LinearLayout) this.f263036a.findViewById(R.id.qak);
        }
        return this.f263038c;
    }
}
