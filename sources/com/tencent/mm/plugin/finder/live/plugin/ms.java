package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ms implements ea.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f107473d;

    public ms(bu buVar) {
        this.f107473d = buVar;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
    }

    @Override // ea.c
    public void j1(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
        bu buVar = this.f107473d;
        TabLayout tabLayout = buVar.F;
        ViewGroup viewGroup = buVar.f3734d;
        Context context = viewGroup.getContext();
        int i16 = tab.f219939e;
        int i17 = R.color.f35907ai5;
        tabLayout.setSelectedTabIndicatorColor(context.getColor(i16 == 0 ? R.color.f35907ai5 : R.color.f35893ai4));
        ea.k kVar = tab.f219942h;
        TextView textView = null;
        if (kVar != null) {
            int childCount = kVar.getChildCount();
            int i18 = 0;
            while (true) {
                if (i18 >= childCount) {
                    break;
                }
                View childAt = kVar.getChildAt(i18);
                if (childAt instanceof TextView) {
                    textView = (TextView) childAt;
                    break;
                }
                i18++;
            }
        }
        if (textView != null) {
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
            Context context2 = viewGroup.getContext();
            if (tab.f219939e != 0) {
                i17 = R.color.f35893ai4;
            }
            textView.setTextColor(context2.getColor(i17));
        }
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        TextView textView = null;
        ea.k kVar = iVar != null ? iVar.f219942h : null;
        if (kVar != null) {
            int childCount = kVar.getChildCount();
            int i16 = 0;
            while (true) {
                if (i16 >= childCount) {
                    break;
                }
                View childAt = kVar.getChildAt(i16);
                if (childAt instanceof TextView) {
                    textView = (TextView) childAt;
                    break;
                }
                i16++;
            }
        }
        if (textView != null) {
            com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
            textView.setTextColor(this.f107473d.f3734d.getContext().getColor(R.color.FG_1));
        }
    }
}
