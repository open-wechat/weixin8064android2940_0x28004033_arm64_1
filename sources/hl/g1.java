package hl;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262637a;

    /* renamed from: b, reason: collision with root package name */
    public WeImageView f262638b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f262639c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f262640d;

    /* renamed from: e, reason: collision with root package name */
    public View f262641e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f262642f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f262643g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f262644h;

    public g1(View view) {
        this.f262637a = view;
    }

    public WeImageView a() {
        if (this.f262638b == null) {
            this.f262638b = (WeImageView) this.f262637a.findViewById(R.id.h6y);
        }
        return this.f262638b;
    }

    public TextView b() {
        if (this.f262640d == null) {
            this.f262640d = (TextView) this.f262637a.findViewById(R.id.omr);
        }
        return this.f262640d;
    }
}
