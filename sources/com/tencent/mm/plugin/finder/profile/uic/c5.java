package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileFeedUIC f116653d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(FinderProfileFeedUIC finderProfileFeedUIC) {
        super(2);
        this.f116653d = finderProfileFeedUIC;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).intValue();
        FinderProfileFeedUIC finderProfileFeedUIC = this.f116653d;
        finderProfileFeedUIC.getRlLayout().getCommonConfig().f236601c = zBooleanValue;
        finderProfileFeedUIC.getRlLayout().setNotDispatchToParent(zBooleanValue);
        finderProfileFeedUIC.f116525y = true;
        androidx.recyclerview.widget.c2 adapter = finderProfileFeedUIC.getRecyclerView().getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        if (wxRecyclerAdapter != null) {
            if (zBooleanValue) {
                c75.w wVar = finderProfileFeedUIC.E;
                if (wVar != null && wxRecyclerAdapter.S(wVar)) {
                    c75.n0.f0(wxRecyclerAdapter, wVar.getItemId(), false, 2, null);
                }
                Activity context = finderProfileFeedUIC.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((FinderProfileTabUIC) zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class)).l4();
            } else {
                c75.w wVar2 = finderProfileFeedUIC.E;
                if (wVar2 != null) {
                    c75.n0.O(wxRecyclerAdapter, wVar2, false, 2, null);
                }
                Activity context2 = finderProfileFeedUIC.getContext();
                kotlin.jvm.internal.o.g(context2, "context");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                FinderProfileTabUIC finderProfileTabUIC = (FinderProfileTabUIC) zVar2.a((AppCompatActivity) context2).a(FinderProfileTabUIC.class);
                ViewPager viewPager = finderProfileTabUIC.f125650h;
                if (viewPager instanceof FinderViewPager) {
                    ((FinderViewPager) viewPager).setEnableSrollHorizontally(true);
                }
                finderProfileTabUIC.J3();
            }
        }
        return oh5.f0.f319900a;
    }
}
