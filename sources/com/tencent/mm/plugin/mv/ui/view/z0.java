package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.Typeface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.ui.search.FTSEditTextView;

/* loaded from: classes10.dex */
public final class z0 implements ea.c {

    /* renamed from: d */
    public final /* synthetic */ MusicMVCardChooseView f143176d;

    public z0(MusicMVCardChooseView musicMVCardChooseView) {
        this.f143176d = musicMVCardChooseView;
    }

    @Override // ea.c
    public void W1(ea.i iVar) {
    }

    @Override // ea.c
    public void j1(ea.i iVar) {
        FTSEditTextView ftsEditText;
        FTSEditTextView ftsEditText2;
        if (iVar != null) {
            MusicMVCardChooseView musicMVCardChooseView = this.f143176d;
            TabLayout tabLayout = musicMVCardChooseView.f142806d;
            View childAt = tabLayout != null ? tabLayout.getChildAt(0) : null;
            ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            View childAt2 = viewGroup != null ? viewGroup.getChildAt(iVar.f219939e) : null;
            ViewGroup viewGroup2 = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
            View childAt3 = viewGroup2 != null ? viewGroup2.getChildAt(1) : null;
            TextView textView = childAt3 instanceof TextView ? (TextView) childAt3 : null;
            if (textView != null) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            }
            int i16 = iVar.f219939e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMVCardChooseView", "setCurrentPage:" + i16, null);
            if (i16 == -1) {
                i16 = 0;
            }
            FTSSearchNoActionBarView fTSSearchNoActionBarView = musicMVCardChooseView.f142815o;
            if (fTSSearchNoActionBarView != null && (ftsEditText2 = fTSSearchNoActionBarView.getFtsEditText()) != null) {
                ftsEditText2.d();
            }
            FTSSearchNoActionBarView fTSSearchNoActionBarView2 = musicMVCardChooseView.f142815o;
            if (fTSSearchNoActionBarView2 != null && (ftsEditText = fTSSearchNoActionBarView2.getFtsEditText()) != null) {
                ftsEditText.h();
            }
            if (i16 == 0) {
                RecyclerView recyclerView = musicMVCardChooseView.f142807e;
                if (recyclerView != null) {
                    recyclerView.setVisibility(0);
                }
                RelativeLayout relativeLayout = musicMVCardChooseView.f142810h;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(4);
                }
            } else if (i16 == 1) {
                RecyclerView recyclerView2 = musicMVCardChooseView.f142807e;
                if (recyclerView2 != null) {
                    recyclerView2.setVisibility(4);
                }
                RelativeLayout relativeLayout2 = musicMVCardChooseView.f142810h;
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(0);
                }
            }
            musicMVCardChooseView.m();
        }
    }

    @Override // ea.c
    public void m2(ea.i iVar) {
        if (iVar != null) {
            TabLayout tabLayout = this.f143176d.f142806d;
            View childAt = tabLayout != null ? tabLayout.getChildAt(0) : null;
            ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            View childAt2 = viewGroup != null ? viewGroup.getChildAt(iVar.f219939e) : null;
            ViewGroup viewGroup2 = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
            KeyEvent.Callback childAt3 = viewGroup2 != null ? viewGroup2.getChildAt(1) : null;
            TextView textView = childAt3 instanceof TextView ? (TextView) childAt3 : null;
            if (textView == null) {
                return;
            }
            textView.setTypeface(Typeface.DEFAULT);
        }
    }
}
