package com.tencent.mm.plugin.mv.ui.view;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FTSSearchNoActionBarView f143065d;

    public k(FTSSearchNoActionBarView fTSSearchNoActionBarView) {
        this.f143065d = fTSSearchNoActionBarView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FTSEditTextView ftsEditText;
        FTSEditTextView ftsEditText2;
        FTSEditTextView ftsEditText3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/view/FTSSearchNoActionBarView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f143065d.f142781f;
        if (jVar != null) {
            MusicMVCardChooseView musicMVCardChooseView = (MusicMVCardChooseView) jVar;
            FTSSearchNoActionBarView fTSSearchNoActionBarView = musicMVCardChooseView.f142815o;
            if (fTSSearchNoActionBarView != null && (ftsEditText3 = fTSSearchNoActionBarView.getFtsEditText()) != null) {
                ftsEditText3.e();
            }
            FTSSearchNoActionBarView fTSSearchNoActionBarView2 = musicMVCardChooseView.f142815o;
            if (fTSSearchNoActionBarView2 != null && (ftsEditText2 = fTSSearchNoActionBarView2.getFtsEditText()) != null) {
                ftsEditText2.d();
            }
            FTSSearchNoActionBarView fTSSearchNoActionBarView3 = musicMVCardChooseView.f142815o;
            if (fTSSearchNoActionBarView3 != null && (ftsEditText = fTSSearchNoActionBarView3.getFtsEditText()) != null) {
                ftsEditText.h();
            }
            MusicMvTabSearchFragment musicMvTabSearchFragment = musicMVCardChooseView.f142816p;
            if (musicMvTabSearchFragment != null) {
                musicMvTabSearchFragment.dataList.clear();
                musicMvTabSearchFragment.getAdapter().notifyDataSetChanged();
            }
            LinearLayout linearLayout = musicMVCardChooseView.f142814n;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            RelativeLayout relativeLayout = musicMVCardChooseView.f142811i;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            musicMVCardChooseView.m();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/view/FTSSearchNoActionBarView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
