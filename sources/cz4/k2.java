package cz4;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import java.util.List;

/* loaded from: classes9.dex */
public final class k2 extends UIComponent implements q35.v, q35.m {

    /* renamed from: d */
    public FTSSearchView f207170d;

    /* renamed from: e */
    public String f207171e;

    /* renamed from: f */
    public String f207172f;

    /* renamed from: g */
    public boolean f207173g;

    /* renamed from: h */
    public kotlinx.coroutines.q2 f207174h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f207171e = "";
        this.f207172f = "";
        this.f207173g = true;
    }

    public final void B3() {
        FTSEditTextView ftsEditText;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "hideKB", null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).hideVKB();
        FTSSearchView fTSSearchView = this.f207170d;
        if (fTSSearchView == null || (ftsEditText = fTSSearchView.getFtsEditText()) == null) {
            return;
        }
        ftsEditText.d();
    }

    @Override // q35.m
    public boolean G0() {
        FTSEditTextView ftsEditText;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "onSearchKeyDown", null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).hideVKB();
        FTSSearchView fTSSearchView = this.f207170d;
        if (fTSSearchView == null || (ftsEditText = fTSSearchView.getFtsEditText()) == null) {
            return false;
        }
        ftsEditText.d();
        return false;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "onEditTextFocusChange", null);
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "onTagClick", null);
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "onClickBackBtn", null);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).hideVKB();
        getActivity().finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSEditTextView ftsEditText;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "onClickClearTextBtn", null);
        FTSSearchView fTSSearchView = this.f207170d;
        if (fTSSearchView != null && (ftsEditText = fTSSearchView.getFtsEditText()) != null) {
            ftsEditText.m();
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).showVKB();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f207171e = getString(R.string.y8);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "initSearchView", null);
        FTSSearchView fTSSearchView = new FTSSearchView((Context) getActivity(), false);
        this.f207170d = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f207170d;
        kotlin.jvm.internal.o.d(fTSSearchView2);
        fTSSearchView2.getFtsEditText().setHint(this.f207171e);
        FTSSearchView fTSSearchView3 = this.f207170d;
        kotlin.jvm.internal.o.d(fTSSearchView3);
        fTSSearchView3.getFtsEditText().g();
        FTSSearchView fTSSearchView4 = this.f207170d;
        kotlin.jvm.internal.o.d(fTSSearchView4);
        fTSSearchView4.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView5 = this.f207170d;
        kotlin.jvm.internal.o.d(fTSSearchView5);
        fTSSearchView5.getFtsEditText().setCanDeleteTag(false);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        androidx.appcompat.app.b supportActionBar = ((MMActivity) activity).getSupportActionBar();
        if (supportActionBar == null) {
            return;
        }
        supportActionBar.y(this.f207170d);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (this.f207173g) {
            FTSSearchView fTSSearchView = this.f207170d;
            if (fTSSearchView != null) {
                fTSSearchView.postDelayed(new j2(this), 128L);
            }
            this.f207173g = false;
        }
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "onEditTextChange: " + str2 + ", " + str + ", " + nVar, null);
        if (!(str == null || str.length() == 0)) {
            if (nVar == q35.n.UserInput) {
                String strO = es2.n.o(str);
                if (!x8.K0(this.f207172f) && kotlin.jvm.internal.o.b(this.f207172f, strO)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "Same query %s %s", this.f207172f, strO);
                    return;
                }
                kotlin.jvm.internal.o.d(strO);
                this.f207172f = strO;
                kotlinx.coroutines.q2 q2Var = this.f207174h;
                if (q2Var != null) {
                    kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                }
                this.f207174h = d05.e.launch$default(this, null, null, new i2(strO, this, null), 3, null);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "dealClearText", null);
        kotlinx.coroutines.q2 q2Var2 = this.f207174h;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        this.f207172f = "";
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((g2) zVar.a(activity).a(g2.class)).B3(0);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((v2) zVar.a(activity2).a(v2.class)).G3(8);
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.g(activity3, "activity");
        ((z) zVar.a(activity3).a(z.class)).L3("");
        AppCompatActivity activity4 = getActivity();
        kotlin.jvm.internal.o.g(activity4, "activity");
        h0 h0Var = (h0) zVar.a(activity4).a(h0.class);
        h0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiItemAllResultUIC", "clear text", null);
        h0Var.C3();
        if (h0Var.f207118e != null) {
            ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).ma(h0Var.f207118e);
        }
        kotlinx.coroutines.q2 q2Var3 = h0Var.f207131u;
        if (q2Var3 != null) {
            kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var4 = h0Var.F;
        if (q2Var4 != null) {
            kotlinx.coroutines.o2.a(q2Var4, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var5 = h0Var.f207134x;
        if (q2Var5 != null) {
            kotlinx.coroutines.o2.a(q2Var5, null, 1, null);
        }
        az4.d dVar = h0Var.f207133w;
        dVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadMoreImageDataModel", "reset", null);
        dVar.f10494a = null;
        kotlinx.coroutines.q2 q2Var6 = dVar.f10496c;
        if (q2Var6 != null) {
            kotlinx.coroutines.o2.a(q2Var6, null, 1, null);
        }
    }
}
