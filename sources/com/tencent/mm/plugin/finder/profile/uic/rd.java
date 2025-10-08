package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;

/* loaded from: classes2.dex */
public final class rd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ de f117284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sd f117285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd(de deVar, sd sdVar) {
        super(0);
        this.f117284d = deVar;
        this.f117285e = sdVar;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        de deVar = this.f117284d;
        Fragment fragment = deVar.getFragment();
        if (!(fragment != null && fragment.isDetached())) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileQQMusicUIC", "[updateState] state=" + deVar.B3().f101732g + " cachedState=" + deVar.B3().f101733h, null);
            FrameLayout frameLayout3 = deVar.f116702r;
            if (frameLayout3 != null) {
                frameLayout3.setOnClickListener(null);
                frameLayout3.setVisibility(8);
            }
            if (deVar.B3().f101733h == com.tencent.mm.plugin.finder.feed.model.w6.f102553e) {
                deVar.C3().setSuperNestedScroll(false);
                int iOrdinal = deVar.B3().f101732g.ordinal();
                if (iOrdinal == 1) {
                    FrameLayout frameLayout4 = deVar.f116702r;
                    if (frameLayout4 != null) {
                        frameLayout4.setVisibility(0);
                        deVar.D3().f429153e.setVisibility(8);
                        deVar.D3().f429154f.setVisibility(8);
                        deVar.D3().f429152d.setVisibility(0);
                    }
                } else if (iOrdinal == 2) {
                    FrameLayout frameLayout5 = deVar.f116702r;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(0);
                        deVar.D3().f429153e.setVisibility(0);
                        deVar.D3().f429154f.setVisibility(8);
                        deVar.D3().f429152d.setVisibility(8);
                    }
                } else if (iOrdinal == 3 && (frameLayout2 = deVar.f116702r) != null) {
                    frameLayout2.setVisibility(0);
                    deVar.D3().f429153e.setVisibility(8);
                    deVar.D3().f429154f.setVisibility(0);
                    deVar.D3().f429152d.setVisibility(8);
                    frameLayout2.setOnClickListener(new pd(deVar, this.f117285e));
                }
            } else {
                deVar.C3().setSuperNestedScroll(true);
            }
            if (qd.f117257a[deVar.B3().f101732g.ordinal()] == 4 && (frameLayout = deVar.f116702r) != null) {
                frameLayout.setVisibility(0);
                deVar.D3().f429153e.setVisibility(8);
                deVar.D3().f429154f.setVisibility(8);
                deVar.D3().f429152d.setVisibility(8);
            }
        }
        return oh5.f0.f319900a;
    }
}
