package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262654a;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f262655b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f262656c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f262657d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f262658e;

    public h0(View view) {
        this.f262654a = view;
    }

    public TextView a() {
        if (this.f262657d == null) {
            this.f262657d = (TextView) this.f262654a.findViewById(R.id.g4e);
        }
        return this.f262657d;
    }

    public ImageView b() {
        if (this.f262655b == null) {
            this.f262655b = (ImageView) this.f262654a.findViewById(R.id.t5u);
        }
        return this.f262655b;
    }
}
