package hl;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262847a;

    /* renamed from: b, reason: collision with root package name */
    public MMTextView f262848b;

    /* renamed from: c, reason: collision with root package name */
    public MMTextView f262849c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f262850d;

    /* renamed from: e, reason: collision with root package name */
    public MMTextView f262851e;

    public p0(View view) {
        this.f262847a = view;
    }

    public MMTextView a() {
        if (this.f262851e == null) {
            this.f262851e = (MMTextView) this.f262847a.findViewById(R.id.brd);
        }
        return this.f262851e;
    }
}
