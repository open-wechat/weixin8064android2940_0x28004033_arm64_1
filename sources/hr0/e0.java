package hr0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public final class e0 extends xq0.a {

    /* renamed from: g */
    public volatile boolean f264431g;

    /* JADX WARN: Illegal instructions before constructor call */
    public e0(ViewGroup sideToolbar, xq0.z controller) {
        kotlin.jvm.internal.o.g(sideToolbar, "sideToolbar");
        kotlin.jvm.internal.o.g(controller, "controller");
        View viewFindViewById = sideToolbar.findViewById(R.id.puc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f426200d.setOnClickListener(new d0(this, controller));
    }

    public final void b(boolean z16) {
        if (z16) {
            View view = this.f426200d;
            view.setContentDescription(view.getContext().getString(R.string.hud));
        } else {
            View view2 = this.f426200d;
            view2.setContentDescription(view2.getContext().getString(R.string.hue));
        }
        this.f264431g = z16;
    }
}
