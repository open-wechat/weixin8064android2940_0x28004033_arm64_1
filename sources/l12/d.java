package l12;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.ui.ad;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class d implements a, w65.d {

    /* renamed from: d, reason: collision with root package name */
    public Context f295090d;

    /* renamed from: e, reason: collision with root package name */
    public FinderAccountSwitchDrawer f295091e;

    /* renamed from: f, reason: collision with root package name */
    public View f295092f;

    /* renamed from: g, reason: collision with root package name */
    public View f295093g;

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
        n().t(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
    }

    @Override // l12.a
    public void g(Context context, FrameLayout headerLayout) {
        o.g(context, "context");
        o.g(headerLayout, "headerLayout");
        View viewInflate = ad.b(context).inflate(o(), headerLayout);
        o.f(viewInflate, "inflate(...)");
        this.f295092f = viewInflate;
    }

    @Override // l12.a
    public void h(Context context, RefreshLoadMoreLayout rlLayout) {
        o.g(context, "context");
        o.g(rlLayout, "rlLayout");
        o.g(rlLayout.getRecyclerView(), "<set-?>");
        Object parent = rlLayout.getParent();
        View view = parent instanceof View ? (View) parent : null;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.f36546dr);
                view.setLayoutParams(layoutParams2);
                view.requestLayout();
            }
        }
    }

    @Override // l12.a
    public FinderAccountSwitchDrawer k(Context context) {
        o.g(context, "context");
        return new FinderAccountSwitchDrawer(context);
    }

    @Override // l12.a
    public void l(Context context, FrameLayout footerLayout) {
        o.g(context, "context");
        o.g(footerLayout, "footerLayout");
        View viewInflate = ad.b(context).inflate(R.layout.adh, footerLayout);
        o.f(viewInflate, "inflate(...)");
        this.f295093g = viewInflate;
        viewInflate.setOnClickListener(new c(this));
    }

    public final FinderAccountSwitchDrawer n() {
        FinderAccountSwitchDrawer finderAccountSwitchDrawer = this.f295091e;
        if (finderAccountSwitchDrawer != null) {
            return finderAccountSwitchDrawer;
        }
        o.o("drawer");
        throw null;
    }

    public int o() {
        return R.layout.adj;
    }
}
