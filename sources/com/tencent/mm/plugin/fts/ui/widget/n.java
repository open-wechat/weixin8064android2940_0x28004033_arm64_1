package com.tencent.mm.plugin.fts.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.FTSMainUI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.tools.ActionBarSearchView;
import com.tencent.mm.ui.wj;
import com.tencent.mm.ui.y9;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;
import sb0.g2;

/* loaded from: classes9.dex */
public class n extends ActionBarSearchView {
    public v0 A;
    public int B;
    public di5.l C;
    public boolean D;
    public View E;
    public View F;
    public View G;
    public LinearLayout H;
    public float I;

    /* renamed from: J */
    public boolean f129958J;
    public boolean K;
    public boolean L;
    public boolean M;

    /* renamed from: v */
    public ViewGroup f129959v;

    /* renamed from: w */
    public ViewGroup f129960w;

    /* renamed from: x */
    public boolean f129961x;

    /* renamed from: y */
    public final s f129962y;

    /* renamed from: z */
    public boolean f129963z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context) throws JSONException {
        ViewGroup.LayoutParams layoutParams;
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.A = v0.f129985e;
        this.B = 1;
        this.C = h.f129934d;
        this.I = 1.0f;
        this.K = true;
        this.L = true;
        this.M = true;
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        s sVar = new s(context);
        this.f129962y = sVar;
        ((bi4.e) ((mh4.o0) bv4.n0.c(mh4.o0.class))).getClass();
        String strT = ((g2) ((mh4.z0) bv4.n0.c(mh4.z0.class))).aa().t("s1s-guess:pagecache", "");
        m2.j("[FTSNativeGlobalTeach] FTSGlobalTeachDataMgr", "getPageCache: " + strT, null);
        kotlin.jvm.internal.o.d(strT);
        JSONObject jSONObjectF = ii4.a.f(strT);
        jSONObjectF = jSONObjectF == null ? new JSONObject() : jSONObjectF;
        this.K = jSONObjectF.optLong("hideAiSearch", 0L) == 0;
        this.L = jSONObjectF.optLong("hideYuanbaoAd", 0L) == 0;
        if (getContext() instanceof FTSMainUI) {
            Context context2 = getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.FTSMainUI");
            FTSMainUI fTSMainUI = (FTSMainUI) context2;
            y9 controller = fTSMainUI.getController();
            float fQ = is4.a.q(a3.f181960a);
            this.I = fQ;
            this.f129958J = fQ > 1.0f;
            sVar.f129978b.f314033g = fTSMainUI.f129604h;
            View viewR = controller.r(R.id.tbd);
            ViewGroup viewGroup = viewR instanceof ViewGroup ? (ViewGroup) viewR : null;
            this.f129959v = viewGroup;
            if (viewGroup != null) {
                viewGroup.setPadding((int) getResources().getDimension(R.dimen.dd), 0, 0, 0);
            }
            View viewR2 = controller.r(R.id.sbq);
            this.f129960w = viewR2 instanceof ViewGroup ? (ViewGroup) viewR2 : null;
            ts2.h hVar = sVar.f129978b.f314030d.f323649g;
            if (hVar.f366814f) {
                ArrayList arrayList = (ArrayList) hVar.f366812d;
                int size = arrayList.size();
                for (int i16 = 0; i16 < size; i16++) {
                    ts2.g gVar = (ts2.g) arrayList.get(i16);
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bl1, this.f129959v, false);
                    CheckBox checkBox = (CheckBox) viewInflate.findViewById(R.id.t71);
                    checkBox.setText(gVar.f366807b);
                    if (this.f129958J) {
                        checkBox.setTextSize(0, a3.f181964e.getDimensionPixelSize(R.dimen.cb) * getFontScale());
                    }
                    checkBox.setChecked(gVar.f366808c);
                    checkBox.setOnCheckedChangeListener(new m(this, gVar));
                    String str = gVar.f366806a;
                    if (kotlin.jvm.internal.o.b(str, "globalSearchAskRealPeople")) {
                        this.f129962y.f129978b.W3(ph4.a.f327338e, ph4.b.f327359h);
                    } else if (kotlin.jvm.internal.o.b(str, "globalSearchDeepThink")) {
                        this.f129962y.f129978b.W3(ph4.a.f327338e, ph4.b.f327358g);
                    }
                    ViewGroup.LayoutParams layoutParams2 = viewInflate.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    if (i16 == 1) {
                        marginLayoutParams.leftMargin = (int) getContext().getResources().getDimension(R.dimen.cn);
                    } else {
                        marginLayoutParams.leftMargin = (int) getContext().getResources().getDimension(R.dimen.c9);
                    }
                    viewInflate.setLayoutParams(marginLayoutParams);
                    ViewGroup viewGroup2 = this.f129959v;
                    if (viewGroup2 != null) {
                        viewGroup2.addView(viewInflate);
                    }
                    this.f129961x = true;
                }
                if (this.f129961x) {
                    View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.dpw, this.f129959v, false);
                    ViewGroup.LayoutParams layoutParams3 = viewInflate2.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams2.leftMargin = (int) getContext().getResources().getDimension(R.dimen.c8);
                    viewInflate2.setLayoutParams(marginLayoutParams2);
                    ViewGroup viewGroup3 = this.f129959v;
                    if (viewGroup3 != null) {
                        viewGroup3.addView(viewInflate2);
                    }
                    this.f129961x = false;
                }
                s sVar2 = this.f129962y;
                ArrayList arrayList2 = (ArrayList) sVar2.f129978b.f314030d.f323649g.f366813e;
                int size2 = arrayList2.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    ts2.f fVar = (ts2.f) arrayList2.get(i17);
                    View viewInflate3 = LayoutInflater.from(getContext()).inflate(R.layout.dqc, this.f129959v, false);
                    ImageView imageView = (ImageView) viewInflate3.findViewById(R.id.t72);
                    String str2 = fVar.f366802c;
                    if (kotlin.jvm.internal.o.b(str2, "camera_regular")) {
                        imageView.setImageResource(R.raw.camera_regular);
                    } else if (!kotlin.jvm.internal.o.b(str2, "plus_circle_regular")) {
                        break;
                    } else {
                        imageView.setImageResource(R.raw.plus_circle_regular);
                    }
                    String str3 = fVar.f366801b;
                    if (kotlin.jvm.internal.o.b(str3, "add")) {
                        sVar2.f129978b.W3(ph4.a.f327338e, ph4.b.f327364p);
                    } else if (kotlin.jvm.internal.o.b(str3, "photo")) {
                        sVar2.f129978b.W3(ph4.a.f327338e, ph4.b.f327360i);
                    }
                    imageView.setOnClickListener(new l(this, fVar));
                    imageView.setBackground(getResources().getDrawable(R.drawable.q2));
                    ViewGroup.LayoutParams layoutParams4 = viewInflate3.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    marginLayoutParams3.leftMargin = (int) getContext().getResources().getDimension(R.dimen.c8);
                    viewInflate3.setLayoutParams(marginLayoutParams3);
                    ViewGroup viewGroup4 = this.f129959v;
                    if (viewGroup4 != null) {
                        viewGroup4.addView(viewInflate3);
                    }
                    this.f129961x = true;
                }
            }
            p10.b bVar = this.f129962y.f129978b.f314030d;
            if (bVar.f323650h.f366791b || bVar.f323651i.f366789f) {
                View viewInflate4 = LayoutInflater.from(getContext()).inflate(R.layout.e7i, this.f129959v, false);
                p10.b bVar2 = this.f129962y.f129978b.f314030d;
                ts2.c cVar = bVar2.f323651i;
                ts2.d dVar = bVar2.f323650h;
                this.H = (LinearLayout) viewInflate4.findViewById(R.id.sbr);
                this.E = viewInflate4.findViewById(R.id.u6g);
                TextView textView = (TextView) viewInflate4.findViewById(R.id.u6h);
                this.G = viewInflate4.findViewById(R.id.d0v);
                this.F = viewInflate4.findViewById(R.id.sbo);
                textView.setText(dVar.f366790a);
                View view = this.E;
                if (view != null) {
                    view.setOnClickListener(new i(this));
                }
                View view2 = this.F;
                if (view2 != null) {
                    view2.setOnClickListener(new j(this, cVar));
                }
                this.I = is4.a.q(a3.f181960a);
                if (this.f129958J || !k2.j()) {
                    View view3 = this.G;
                    if (view3 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList3.add(8);
                        Collections.reverse(arrayList3);
                        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "adaptBigFontForYB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                        ie0.a.f(view3, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "adaptBigFontForYB", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    LinearLayout linearLayout = this.H;
                    if (linearLayout != null) {
                        linearLayout.setOrientation(1);
                    }
                    View view4 = this.E;
                    ImageView imageView2 = view4 != null ? (ImageView) view4.findViewById(R.id.sut) : null;
                    if (imageView2 != null && (layoutParams = imageView2.getLayoutParams()) != null) {
                        float f16 = 18;
                        layoutParams.width = is4.a.b(a3.f181960a, (int) (getFontScale() * f16));
                        layoutParams.height = is4.a.b(a3.f181960a, (int) (f16 * getFontScale()));
                    }
                    float fontScale = getFontScale();
                    View view5 = this.F;
                    TextView textView2 = view5 != null ? (TextView) view5.findViewById(R.id.sbo) : null;
                    if (textView2 != null) {
                        textView2.setTextSize(0, a3.f181964e.getDimensionPixelSize(R.dimen.cb) * fontScale);
                    }
                    ViewGroup.LayoutParams layoutParams5 = textView2 != null ? textView2.getLayoutParams() : null;
                    kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = (int) getContext().getResources().getDimension(R.dimen.dv);
                    View view6 = this.E;
                    TextView textView3 = view6 != null ? (TextView) view6.findViewById(R.id.u6h) : null;
                    if (textView3 != null) {
                        textView3.setTextSize(0, a3.f181964e.getDimensionPixelSize(R.dimen.cb) * fontScale);
                    }
                }
                ViewGroup viewGroup5 = this.f129960w;
                if (viewGroup5 != null) {
                    viewGroup5.addView(viewInflate4);
                }
                q(this.f129958J);
            } else {
                bVar.f323648f.getClass();
            }
        }
        View viewFindViewById = findViewById(R.id.mec);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new a(this));
        }
        Button button = (Button) findViewById(R.id.mdg);
        if (button != null) {
            button.setOnClickListener(new b(this));
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.mdd);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new c(this));
        }
        ActionBarSearchView.ActionBarEditText actionBarEditText = this.f196740e;
        kotlin.jvm.internal.o.d(actionBarEditText);
        actionBarEditText.addTextChangedListener(new g(this));
        actionBarEditText.getViewTreeObserver().addOnGlobalLayoutListener(new d(this));
        actionBarEditText.addOnLayoutChangeListener(new e(this));
        actionBarEditText.requestFocus();
        actionBarEditText.postDelayed(new f(this), 128L);
    }

    private final float getFontScale() {
        if (k2.j()) {
            float f16 = this.I;
            if (1.2f > f16) {
                return f16;
            }
            return 1.2f;
        }
        float f17 = this.I;
        if (1.0f > f17) {
            return f17;
        }
        return 1.0f;
    }

    @Override // com.tencent.mm.ui.tools.ActionBarSearchView
    public int getLayoutId() {
        return R.layout.e7l;
    }

    public final int getSwitchModeType() {
        return this.A.f129989d;
    }

    public final s getViewMode() {
        return this.f129962y;
    }

    @Override // com.tencent.mm.ui.tools.ActionBarSearchView
    public void i(com.tencent.mm.ui.tools.p pVar) throws JSONException {
        if (pVar == com.tencent.mm.ui.tools.p.VOICE_SEARCH) {
            this.f129962y.f129978b.W3(ph4.a.f327344n, ph4.b.f327356e);
        }
    }

    @Override // com.tencent.mm.ui.tools.ActionBarSearchView
    public void j(com.tencent.mm.ui.tools.p pVar) throws JSONException {
        if (pVar == com.tencent.mm.ui.tools.p.VOICE_SEARCH) {
            this.f129962y.f129978b.W3(ph4.a.f327338e, ph4.b.f327356e);
        }
    }

    public final void m(int i16) {
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.FTSMainUI");
        View viewR = ((FTSMainUI) context).getController().r(R.id.tbe);
        if (viewR != null) {
            wj.d(viewR, i16);
        }
    }

    public final void n() {
        if (this.f129963z) {
            return;
        }
        this.f129963z = true;
        s sVar = this.f129962y;
        String query = this.f196740e.getText().toString();
        sVar.getClass();
        kotlin.jvm.internal.o.g(query, "query");
        ns2.g gVar = sVar.f129978b;
        gVar.getClass();
        Activity context = gVar.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.FTSMainUI");
        ((FTSMainUI) context).P6(query, 0);
        ActionBarSearchView.ActionBarEditText actionBarEditText = this.f196740e;
        actionBarEditText.setHorizontallyScrolling(false);
        actionBarEditText.setMinLines(2);
        actionBarEditText.setMaxLines(5);
        actionBarEditText.setGravity(8388659);
        actionBarEditText.setVerticalScrollBarEnabled(true);
        actionBarEditText.setHint(actionBarEditText.getResources().getString(R.string.nvc));
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.mdd);
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.c(constraintLayout);
        cVar.h(R.id.mdg).f6608J = 0;
        cVar.h(R.id.mec).f6608J = 8;
        int selectionStart = this.f196740e.getSelectionStart();
        int selectionEnd = this.f196740e.getSelectionEnd();
        this.f196740e.setScrollX(0);
        this.f196740e.setSelection(selectionStart, selectionEnd);
        cVar.e(R.id.d98, 1, 0, 1, a3.f181964e.getDimensionPixelSize(R.dimen.c9));
        cVar.e(R.id.p7j, 1, 0, 1, a3.f181964e.getDimensionPixelSize(R.dimen.c9));
        if (this.f129963z) {
            Editable text = this.f196740e.getText();
            kotlin.jvm.internal.o.f(text, "getText(...)");
            if (text.length() == 0) {
                s(cVar);
            }
        }
        AutoTransition autoTransition = new AutoTransition();
        autoTransition.setDuration(300L);
        autoTransition.setOrdering(0);
        TransitionManager.beginDelayedTransition(constraintLayout, autoTransition);
        constraintLayout.getLayoutParams().height = o();
        cVar.a(constraintLayout);
        constraintLayout.setConstraintSet(null);
        m(getResources().getDimensionPixelSize(R.dimen.cn));
    }

    public final int o() throws Resources.NotFoundException {
        int dimensionPixelSize = a3.f181964e.getDimensionPixelSize(R.dimen.c9);
        int dimensionPixelSize2 = a3.f181964e.getDimensionPixelSize(R.dimen.df);
        int dimensionPixelSize3 = a3.f181964e.getDimensionPixelSize(R.dimen.bx);
        Integer numValueOf = Integer.valueOf(dimensionPixelSize + dimensionPixelSize2 + this.f196740e.getHeight());
        if (!(numValueOf.intValue() > dimensionPixelSize3)) {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : dimensionPixelSize3;
    }

    public final void p() {
        ViewGroup viewGroup = this.f129960w;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            View view = this.E;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "hideYuanbaoNAiSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "hideYuanbaoNAiSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = this.G;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "hideYuanbaoNAiSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "hideYuanbaoNAiSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = this.F;
            if (view3 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "hideYuanbaoNAiSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "hideYuanbaoNAiSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(boolean r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 663
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.widget.n.q(boolean):void");
    }

    public final void r() {
        Context context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.fts.ui.FTSMainUI");
        FTSMainUI fTSMainUI = (FTSMainUI) context;
        View viewR = fTSMainUI.getController().r(R.id.tbe);
        if (viewR == null || viewR.getVisibility() != 8) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewR, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "showControlBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewR.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewR, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView", "showControlBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewR2 = fTSMainUI.getController().r(R.id.tbc);
        if (viewR2 != null) {
            viewR2.requestLayout();
        }
    }

    public final androidx.constraintlayout.widget.c s(androidx.constraintlayout.widget.c cVar) {
        cVar.b(R.id.nhn, 3);
        cVar.d(R.id.nhn, 2, R.id.mdg, 1);
        cVar.e(R.id.nhn, 4, R.id.mdd, 4, a3.f181964e.getDimensionPixelSize(R.dimen.ca));
        return cVar;
    }

    public final void setCursorVisible(boolean z16) {
        this.f196740e.setCursorVisible(z16);
    }

    public final void setLargeModeSwitchType(v0 largeModeSwitchType) {
        kotlin.jvm.internal.o.g(largeModeSwitchType, "largeModeSwitchType");
        this.A = largeModeSwitchType;
    }
}
