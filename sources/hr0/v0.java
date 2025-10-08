package hr0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.sidebar.SelectorView;
import jr0.z7;

/* loaded from: classes6.dex */
public final class v0 extends xq0.a {

    /* renamed from: g, reason: collision with root package name */
    public final z7 f264511g;

    /* renamed from: h, reason: collision with root package name */
    public SelectorView f264512h;

    /* JADX WARN: Illegal instructions before constructor call */
    public v0(ViewGroup sideToolbar, z7 templateCorePlugin, ViewGroup rootView) {
        kotlin.jvm.internal.o.g(sideToolbar, "sideToolbar");
        kotlin.jvm.internal.o.g(templateCorePlugin, "templateCorePlugin");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = sideToolbar.findViewById(R.id.puf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f264511g = templateCorePlugin;
        this.f426200d.setOnClickListener(new t0(this, sideToolbar, rootView));
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        SelectorView selectorView = this.f264512h;
        if (selectorView != null) {
            return selectorView.a();
        }
        return false;
    }
}
