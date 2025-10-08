package ko1;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.ui.base.CustomViewPager;

/* loaded from: classes10.dex */
public final class w4 implements ea.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomViewPager f292528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TabLayout f292529e;

    public w4(CustomViewPager customViewPager, TabLayout tabLayout) {
        this.f292528d = customViewPager;
        this.f292529e = tabLayout;
    }

    @Override // ea.c
    public void W1(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
    }

    @Override // ea.c
    public void j1(ea.i tab) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f292528d.setCurrentItem(tab.f219939e, true);
        View childAt = this.f292529e.getChildAt(0);
        kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        View childAt2 = ((ViewGroup) childAt).getChildAt(tab.f219939e);
        kotlin.jvm.internal.o.e(childAt2, "null cannot be cast to non-null type android.widget.LinearLayout");
        View childAt3 = ((LinearLayout) childAt2).getChildAt(1);
        kotlin.jvm.internal.o.e(childAt3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) childAt3;
        textView.setTypeface(textView.getTypeface(), 1);
    }

    @Override // ea.c
    public void m2(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
        View childAt = this.f292529e.getChildAt(0);
        kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        View childAt2 = ((ViewGroup) childAt).getChildAt(tab.f219939e);
        kotlin.jvm.internal.o.e(childAt2, "null cannot be cast to non-null type android.widget.LinearLayout");
        View childAt3 = ((LinearLayout) childAt2).getChildAt(1);
        kotlin.jvm.internal.o.e(childAt3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) childAt3;
        textView.setTypeface(textView.getTypeface(), 0);
    }
}
