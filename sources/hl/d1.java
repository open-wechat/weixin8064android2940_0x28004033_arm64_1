package hl;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.media.view.gesture.PreviewGestureContainer;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes3.dex */
public class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f262558a;

    /* renamed from: b, reason: collision with root package name */
    public RelativeLayout f262559b;

    /* renamed from: c, reason: collision with root package name */
    public RelativeLayout f262560c;

    /* renamed from: d, reason: collision with root package name */
    public RelativeLayout f262561d;

    /* renamed from: e, reason: collision with root package name */
    public MMPinProgressBtn f262562e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f262563f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f262564g;

    /* renamed from: h, reason: collision with root package name */
    public PreviewGestureContainer f262565h;

    public d1(View view) {
        this.f262558a = view;
    }

    public PreviewGestureContainer a() {
        if (this.f262565h == null) {
            this.f262565h = (PreviewGestureContainer) this.f262558a.findViewById(R.id.f42715to4);
        }
        return this.f262565h;
    }

    public MMPinProgressBtn b() {
        if (this.f262562e == null) {
            this.f262562e = (MMPinProgressBtn) this.f262558a.findViewById(R.id.oyq);
        }
        return this.f262562e;
    }

    public RelativeLayout c() {
        if (this.f262560c == null) {
            this.f262560c = (RelativeLayout) this.f262558a.findViewById(R.id.oyy);
        }
        return this.f262560c;
    }

    public ImageView d() {
        if (this.f262564g == null) {
            this.f262564g = (ImageView) this.f262558a.findViewById(R.id.oz7);
        }
        return this.f262564g;
    }

    public RelativeLayout e() {
        if (this.f262561d == null) {
            this.f262561d = (RelativeLayout) this.f262558a.findViewById(R.id.p0y);
        }
        return this.f262561d;
    }
}
