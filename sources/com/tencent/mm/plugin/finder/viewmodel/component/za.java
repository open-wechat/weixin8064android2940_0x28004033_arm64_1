package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;

/* loaded from: classes9.dex */
public final class za implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderEmojiListUIC f128485d;

    /* renamed from: e */
    public final /* synthetic */ ab f128486e;

    public za(FinderEmojiListUIC finderEmojiListUIC, ab abVar) {
        this.f128485d = finderEmojiListUIC;
        this.f128486e = abVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderEmojiListUIC finderEmojiListUIC = this.f128485d;
        Fragment fragment = finderEmojiListUIC.getFragment();
        if ((fragment != null && fragment.isDetached()) || finderEmojiListUIC.getActivity().isDestroyed() || finderEmojiListUIC.getActivity().isFinishing()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderEmojiListUIC", "[updateState] state=" + finderEmojiListUIC.D3().f101532e + " cachedState=" + finderEmojiListUIC.D3().f101533f, null);
        FrameLayout frameLayout = finderEmojiListUIC.f125503e;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("stateLayout");
            throw null;
        }
        frameLayout.setOnClickListener(null);
        frameLayout.setVisibility(8);
        if (finderEmojiListUIC.D3().f101533f == com.tencent.mm.plugin.finder.feed.model.q0.f102406e) {
            int iOrdinal = finderEmojiListUIC.D3().f101532e.ordinal();
            if (iOrdinal == 1) {
                FrameLayout frameLayout2 = finderEmojiListUIC.f125503e;
                if (frameLayout2 == null) {
                    kotlin.jvm.internal.o.o("stateLayout");
                    throw null;
                }
                frameLayout2.setVisibility(0);
                finderEmojiListUIC.F3().f429247f.setVisibility(8);
                finderEmojiListUIC.F3().f429248g.setVisibility(8);
                finderEmojiListUIC.F3().f429246e.setVisibility(0);
                return;
            }
            if (iOrdinal == 2) {
                FrameLayout frameLayout3 = finderEmojiListUIC.f125503e;
                if (frameLayout3 == null) {
                    kotlin.jvm.internal.o.o("stateLayout");
                    throw null;
                }
                frameLayout3.setVisibility(0);
                finderEmojiListUIC.F3().f429247f.setVisibility(0);
                finderEmojiListUIC.F3().f429248g.setVisibility(8);
                finderEmojiListUIC.F3().f429246e.setVisibility(8);
                return;
            }
            if (iOrdinal != 3) {
                return;
            }
            FrameLayout frameLayout4 = finderEmojiListUIC.f125503e;
            if (frameLayout4 == null) {
                kotlin.jvm.internal.o.o("stateLayout");
                throw null;
            }
            frameLayout4.setVisibility(0);
            finderEmojiListUIC.F3().f429247f.setVisibility(8);
            finderEmojiListUIC.F3().f429248g.setVisibility(0);
            finderEmojiListUIC.F3().f429246e.setVisibility(8);
            frameLayout4.setOnClickListener(new ya(this.f128486e));
        }
    }
}
