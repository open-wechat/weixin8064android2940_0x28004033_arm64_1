package ki3;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes10.dex */
public final class d3 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f290002d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290003e;

    /* renamed from: f, reason: collision with root package name */
    public final hn0.q f290004f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f290005g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f290006h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f290007i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f290008m;

    public d3(WeImageView view, ui3.z status, hn0.q qVar) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290002d = view;
        this.f290003e = status;
        this.f290004f = qVar;
        this.f290006h = true;
        this.f290008m = true;
        view.setOnClickListener(new b3(this));
        if (vs4.c.a()) {
            view.setOnLongClickListener(new c3(this));
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }

    public final void a(boolean z16) {
        yi3.h.f437076a.n("KEY_RECORD_IS_BEAUTIFY", Boolean.valueOf(z16));
        WeImageView weImageView = this.f290002d;
        weImageView.setIconColor(z16 ? weImageView.getContext().getResources().getColor(R.color.a0m) : -1);
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_BEAUTIFY_ENABLE", z16);
        this.f290003e.l(ui3.y.f373247u, bundle);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f290005g) {
            this.f290002d.setVisibility(i16);
        }
    }
}
