package hr0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;

/* loaded from: classes6.dex */
public final class z0 extends xq0.a {

    /* renamed from: g */
    public x0 f264531g;

    /* renamed from: h */
    public SelectorView f264532h;

    /* JADX WARN: Illegal instructions before constructor call */
    public z0(ViewGroup sideToolbar, ViewGroup rootView) {
        kotlin.jvm.internal.o.g(sideToolbar, "sideToolbar");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = sideToolbar.findViewById(R.id.ck_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f264531g = x0.f264523e;
        this.f426200d.setOnClickListener(new w0(this, sideToolbar, rootView));
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        SelectorView selectorView = this.f264532h;
        if (selectorView != null) {
            return selectorView.a();
        }
        return false;
    }
}
