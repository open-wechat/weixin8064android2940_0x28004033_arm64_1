package cl3;

import android.content.Context;
import com.tencent.mm.plugin.repairer.ui.RepairerSearchUI;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;

/* loaded from: classes3.dex */
public final class k4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSearchUI f24867d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(RepairerSearchUI repairerSearchUI) {
        super(1);
        this.f24867d = repairerSearchUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FTSEditTextView ftsEditText;
        FTSEditTextView ftsEditText2;
        FTSEditTextView ftsEditText3;
        FTSEditTextView ftsEditText4;
        FTSEditTextView ftsEditText5;
        ol3.b state = (ol3.b) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof ol3.a)) {
            RepairerSearchUI repairerSearchUI = this.f24867d;
            repairerSearchUI.getClass();
            FTSSearchView fTSSearchView = new FTSSearchView((Context) repairerSearchUI, false);
            repairerSearchUI.e = fTSSearchView;
            fTSSearchView.setSearchViewListener(repairerSearchUI);
            FTSSearchView fTSSearchView2 = repairerSearchUI.e;
            if (fTSSearchView2 != null && (ftsEditText5 = fTSSearchView2.getFtsEditText()) != null) {
                ftsEditText5.setHint("\u641c\u7d22\u914d\u7f6e");
            }
            FTSSearchView fTSSearchView3 = repairerSearchUI.e;
            if (fTSSearchView3 != null && (ftsEditText4 = fTSSearchView3.getFtsEditText()) != null) {
                ftsEditText4.g();
            }
            FTSSearchView fTSSearchView4 = repairerSearchUI.e;
            if (fTSSearchView4 != null && (ftsEditText3 = fTSSearchView4.getFtsEditText()) != null) {
                ftsEditText3.setFtsEditTextListener(repairerSearchUI);
            }
            androidx.appcompat.app.b supportActionBar = repairerSearchUI.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.y(repairerSearchUI.e);
            }
            FTSSearchView fTSSearchView5 = repairerSearchUI.e;
            if (fTSSearchView5 != null && (ftsEditText2 = fTSSearchView5.getFtsEditText()) != null) {
                ftsEditText2.m();
            }
            FTSSearchView fTSSearchView6 = repairerSearchUI.e;
            if (fTSSearchView6 != null && (ftsEditText = fTSSearchView6.getFtsEditText()) != null) {
                ftsEditText.s();
            }
        }
        return oh5.f0.f319900a;
    }
}
