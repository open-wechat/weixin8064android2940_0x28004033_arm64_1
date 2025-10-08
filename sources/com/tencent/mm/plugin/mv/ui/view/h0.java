package com.tencent.mm.plugin.mv.ui.view;

import android.widget.LinearLayout;
import android.widget.TextView;

/* loaded from: classes10.dex */
public final class h0 implements p3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f143032a;

    public h0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143032a = musicMVCardChooseView;
    }

    public void a(int i16, int i17) {
        if (i16 == 4) {
            MusicMVCardChooseView musicMVCardChooseView = this.f143032a;
            if (i17 > 0) {
                TextView textView = musicMVCardChooseView.f142819q;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                LinearLayout linearLayout = musicMVCardChooseView.f142821r;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                MusicMvTabSearchFragment musicMvTabSearchFragment = musicMVCardChooseView.f142816p;
                if (musicMvTabSearchFragment != null) {
                    musicMvTabSearchFragment.setResultView(0);
                    return;
                }
                return;
            }
            TextView textView2 = musicMVCardChooseView.f142819q;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            LinearLayout linearLayout2 = musicMVCardChooseView.f142821r;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            MusicMvTabSearchFragment musicMvTabSearchFragment2 = musicMVCardChooseView.f142816p;
            if (musicMvTabSearchFragment2 != null) {
                musicMvTabSearchFragment2.setResultView(8);
            }
        }
    }
}
