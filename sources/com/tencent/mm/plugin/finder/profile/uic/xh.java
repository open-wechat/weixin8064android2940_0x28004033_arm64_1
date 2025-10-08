package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.feed.jn;

/* loaded from: classes2.dex */
public final class xh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hi f117490d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yh f117491e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh(hi hiVar, yh yhVar) {
        super(0);
        this.f117490d = hiVar;
        this.f117491e = yhVar;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        hi hiVar = this.f117490d;
        Fragment fragment = hiVar.getFragment();
        if (!(fragment != null && fragment.isDetached())) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileTemplateUIC", "[updateState] state=" + hiVar.C3().f100300e + " cachedState=" + hiVar.C3().f100301f, null);
            FrameLayout frameLayout3 = hiVar.f116877r;
            if (frameLayout3 != null) {
                frameLayout3.setOnClickListener(null);
                frameLayout3.setVisibility(8);
            }
            if (hiVar.C3().f100301f == jn.f101251e) {
                hiVar.B3().setSuperNestedScroll(false);
                int iOrdinal = hiVar.C3().f100300e.ordinal();
                if (iOrdinal == 1) {
                    FrameLayout frameLayout4 = hiVar.f116877r;
                    if (frameLayout4 != null) {
                        frameLayout4.setVisibility(0);
                        hiVar.D3().f429164e.setVisibility(8);
                        hiVar.D3().f429165f.setVisibility(8);
                        hiVar.D3().f429163d.setVisibility(0);
                    }
                } else if (iOrdinal == 2) {
                    FrameLayout frameLayout5 = hiVar.f116877r;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(0);
                        hiVar.D3().f429164e.setVisibility(0);
                        hiVar.D3().f429165f.setVisibility(8);
                        hiVar.D3().f429163d.setVisibility(8);
                    }
                } else if (iOrdinal == 3 && (frameLayout2 = hiVar.f116877r) != null) {
                    frameLayout2.setVisibility(0);
                    hiVar.D3().f429164e.setVisibility(8);
                    hiVar.D3().f429165f.setVisibility(0);
                    hiVar.D3().f429163d.setVisibility(8);
                    frameLayout2.setOnClickListener(new vh(hiVar, this.f117491e));
                }
            } else {
                hiVar.B3().setSuperNestedScroll(true);
            }
            if (wh.f117452a[hiVar.C3().f100300e.ordinal()] == 4 && (frameLayout = hiVar.f116877r) != null) {
                frameLayout.setVisibility(0);
                hiVar.D3().f429164e.setVisibility(8);
                hiVar.D3().f429165f.setVisibility(8);
                hiVar.D3().f429163d.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
