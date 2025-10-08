package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262499a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f262500b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f262501c;

    public b0(View view) {
        this.f262499a = view;
    }

    public ImageView a() {
        if (this.f262500b == null) {
            this.f262500b = (ImageView) this.f262499a.findViewById(R.id.f41841rs0);
        }
        return this.f262500b;
    }

    public TextView b() {
        if (this.f262501c == null) {
            this.f262501c = (TextView) this.f262499a.findViewById(R.id.s9_);
        }
        return this.f262501c;
    }
}
