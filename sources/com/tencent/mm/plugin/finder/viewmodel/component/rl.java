package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.slideprofile.FinderPagerView;
import com.tencent.mm.plugin.finder.view.FinderViewPager;

/* loaded from: classes2.dex */
public final class rl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHomeUIC f127672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rl(FinderHomeUIC finderHomeUIC) {
        super(0);
        this.f127672d = finderHomeUIC;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f127672d.findViewById(R.id.m7j);
        int i16 = R.id.g3y;
        FrameLayout frameLayout = (FrameLayout) q5.b.a(viewFindViewById, R.id.g3y);
        if (frameLayout != null) {
            i16 = R.id.t99;
            FinderPagerView finderPagerView = (FinderPagerView) q5.b.a(viewFindViewById, R.id.t99);
            if (finderPagerView != null) {
                i16 = R.id.l8l;
                FrameLayout frameLayout2 = (FrameLayout) q5.b.a(viewFindViewById, R.id.l8l);
                if (frameLayout2 != null) {
                    FrameLayout frameLayout3 = (FrameLayout) viewFindViewById;
                    i16 = R.id.f43483o82;
                    FrameLayout frameLayout4 = (FrameLayout) q5.b.a(viewFindViewById, R.id.f43483o82);
                    if (frameLayout4 != null) {
                        i16 = R.id.p16;
                        FinderViewPager finderViewPager = (FinderViewPager) q5.b.a(viewFindViewById, R.id.p16);
                        if (finderViewPager != null) {
                            i16 = R.id.pmj;
                            TextView textView = (TextView) q5.b.a(viewFindViewById, R.id.pmj);
                            if (textView != null) {
                                return new y32.q(frameLayout3, frameLayout, finderPagerView, frameLayout2, frameLayout3, frameLayout4, finderViewPager, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewFindViewById.getResources().getResourceName(i16)));
    }
}
