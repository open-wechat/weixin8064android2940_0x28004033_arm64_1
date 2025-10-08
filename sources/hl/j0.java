package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262710a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f262711b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f262712c;

    public j0(View view) {
        this.f262710a = view;
    }

    public ImageView a() {
        if (this.f262712c == null) {
            this.f262712c = (ImageView) this.f262710a.findViewById(R.id.r_n);
        }
        return this.f262712c;
    }
}
