package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final View f262517a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f262518b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f262519c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f262520d;

    public c(View view) {
        this.f262517a = view;
    }

    public ImageView a() {
        if (this.f262519c == null) {
            this.f262519c = (ImageView) this.f262517a.findViewById(R.id.u1u);
        }
        return this.f262519c;
    }

    public TextView b() {
        if (this.f262518b == null) {
            this.f262518b = (TextView) this.f262517a.findViewById(R.id.u1z);
        }
        return this.f262518b;
    }
}
