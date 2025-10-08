package com.tencent.mm.plugin.finder.view;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.tavkit.component.TAVPlayer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class cg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderPostTextModifyView f123939d;

    public cg(FinderPostTextModifyView finderPostTextModifyView) {
        this.f123939d = finderPostTextModifyView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPostTextModifyView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderPostTextModifyView finderPostTextModifyView = this.f123939d;
        MMEditText mMEditText = finderPostTextModifyView.f123604i;
        Editable text = mMEditText.getText();
        if (text == null || (string = text.toString()) == null) {
            string = "";
        }
        finderPostTextModifyView.p(finderPostTextModifyView.f123608p, string, finderPostTextModifyView.f123611s, false);
        int length = string.length() - finderPostTextModifyView.f123608p.length();
        finderPostTextModifyView.o(length, finderPostTextModifyView.f123609q);
        finderPostTextModifyView.q(new sf2.n6(finderPostTextModifyView.f123608p, string, finderPostTextModifyView.f123609q, finderPostTextModifyView.f123610r + length, finderPostTextModifyView.f123611s, sf2.a.f355239e, null, 0, null, 0L, TAVPlayer.VIDEO_PLAYER_HEIGHT, null));
        finderPostTextModifyView.f123605m.setText((CharSequence) null);
        mMEditText.setText((CharSequence) null);
        mMEditText.clearFocus();
        finderPostTextModifyView.n();
        finderPostTextModifyView.k();
        ko koVar = finderPostTextModifyView.f123616x;
        if (koVar != null) {
            ko.X0(koVar, finderPostTextModifyView.f123608p, string, finderPostTextModifyView.f123609q, finderPostTextModifyView.f123610r, finderPostTextModifyView.f123611s, false, false, 64, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPostTextModifyView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
