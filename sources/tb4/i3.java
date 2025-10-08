package tb4;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.InsectRelativeLayout;

/* loaded from: classes10.dex */
public final class i3 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f363135f;

    /* renamed from: g, reason: collision with root package name */
    public final InsectRelativeLayout f363136g;

    /* renamed from: h, reason: collision with root package name */
    public final TabLayout f363137h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(ViewGroup parent, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363135f = parent;
        View viewFindViewById = parent.findViewById(R.id.o1b);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        InsectRelativeLayout insectRelativeLayout = (InsectRelativeLayout) viewFindViewById;
        this.f363136g = insectRelativeLayout;
        View viewFindViewById2 = parent.findViewById(R.id.o1c);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TabLayout tabLayout = (TabLayout) viewFindViewById2;
        this.f363137h = tabLayout;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TemplateNormalModeSelectPlugin", "init tabLayout.tabCount:" + tabLayout.getTabCount(), null);
        insectRelativeLayout.setDiscardKeyboard(true);
        int tabCount = tabLayout.getTabCount() - 1;
        for (int i16 = 0; i16 < tabCount; i16++) {
            View childAt = this.f363137h.getChildAt(0);
            kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
            View childAt2 = ((ViewGroup) childAt).getChildAt(i16);
            ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginEnd(is4.a.h(this.f363135f.getContext(), R.dimen.f36526d7));
            childAt2.setLayoutParams(marginLayoutParams);
        }
        this.f363137h.a(new h3(status));
        z(false);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f363137h.setVisibility(i16);
    }

    public final void z(boolean z16) {
        this.f363136g.setVisibility(z16 ? 0 : 8);
    }
}
