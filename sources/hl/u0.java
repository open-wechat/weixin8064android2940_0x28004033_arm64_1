package hl;

import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262977a;

    /* renamed from: b, reason: collision with root package name */
    public RelativeLayout f262978b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f262979c;

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f262980d;

    /* renamed from: e, reason: collision with root package name */
    public CheckBox f262981e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f262982f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f262983g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f262984h;

    public u0(View view) {
        this.f262977a = view;
    }

    public CheckBox a() {
        if (this.f262981e == null) {
            this.f262981e = (CheckBox) this.f262977a.findViewById(R.id.mie);
        }
        return this.f262981e;
    }
}
