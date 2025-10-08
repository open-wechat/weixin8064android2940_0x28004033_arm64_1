package ki3;

import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;

/* loaded from: classes7.dex */
public final class u3 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f290287d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290288e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f290289f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f290290g;

    public u3(ImageView view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290287d = view;
        this.f290288e = status;
        view.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_filters, -1));
        view.setOnClickListener(new t3(this));
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f290289f) {
            this.f290287d.setVisibility(i16);
        }
    }
}
