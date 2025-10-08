package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final View f262606a;

    /* renamed from: b, reason: collision with root package name */
    public MMTextView f262607b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f262608c;

    /* renamed from: d, reason: collision with root package name */
    public MMTextView f262609d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f262610e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f262611f;

    public f(View view) {
        this.f262606a = view;
    }

    public ImageView a() {
        if (this.f262611f == null) {
            this.f262611f = (ImageView) this.f262606a.findViewById(R.id.f39834sd2);
        }
        return this.f262611f;
    }
}
