package s65;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.PhotoEditText;
import com.tencent.mm.view.StickerEditText;
import com.tencent.mm.view.TextModeSelectView;
import com.tencent.mm.view.footer.SelectColorBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class q5 extends h implements com.tencent.mm.ui.tools.w3 {
    public final int A;
    public int B;
    public final long C;
    public final boolean D;
    public di5.a E;
    public di5.l F;
    public nt0.o2 G;
    public f5 H;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public TextView f352601J;
    public TextView K;
    public TextView L;
    public final com.tencent.mm.ui.tools.z3 M;

    /* renamed from: x, reason: collision with root package name */
    public final String f352602x;

    /* renamed from: y, reason: collision with root package name */
    public float f352603y;

    /* renamed from: z, reason: collision with root package name */
    public final int f352604z;

    public q5(Context context) {
        super(context);
        this.f352602x = "MicroMsg.StickerEditor.DrawingView[" + hashCode() + ']';
        this.f352604z = 30;
        this.A = -2130706433;
        this.B = 3;
        this.C = 350L;
        this.D = true;
        this.H = f5.f352438d;
        if ((context instanceof Activity ? (Activity) context : null) != null) {
            com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3((Activity) context);
            this.M = z3Var;
            z3Var.f197543b = this;
        }
    }

    public static void e(q5 q5Var, nt0.p2 status, boolean z16, int i16, Object obj) {
        qq4.p pVar;
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        q5Var.getClass();
        kotlin.jvm.internal.o.g(status, "status");
        gf0.f fVarG = null;
        if (z16) {
            qq4.q presenter = q5Var.getPresenter();
            gk.g0 g0Var = presenter != null ? (gk.g0) ((qq4.n) presenter).d(q5Var.getTargetFeatureType()) : null;
            ul.g gVar = g0Var != null ? (ul.g) g0Var.d() : null;
            if (gVar != null) {
                fVarG = gVar.g();
            }
        }
        qq4.q presenter2 = q5Var.getPresenter();
        if (presenter2 == null || (pVar = ((qq4.n) presenter2).f339144p) == null) {
            return;
        }
        ((hk3.e) pVar).a(status, fVarG);
    }

    private final int getInputLineMaxLimitCount() {
        return this.B;
    }

    @Override // s65.h
    public v65.f a() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qq4.q presenter = getPresenter();
        kotlin.jvm.internal.o.f(presenter, "getPresenter(...)");
        return new v65.i(context, presenter);
    }

    @Override // s65.h
    public x65.c b() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qq4.q presenter = getPresenter();
        kotlin.jvm.internal.o.f(presenter, "getPresenter(...)");
        return new x65.g(context, presenter);
    }

    @Override // s65.h
    public void d() throws Throwable {
        ((qq4.n) getPresenter()).l(getConfig());
        ((qq4.n) getPresenter()).f339136h = false;
        removeAllViews();
        getTextEditView();
        this.f352603y = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.f36526d7);
        addView(getBaseBoardView(), new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        int iH = is4.a.h(getContext(), R.dimen.f36506cn);
        layoutParams.bottomMargin = iH;
        layoutParams.setMarginStart(iH);
        layoutParams.setMarginEnd(iH);
        View viewInflate = ad.b(getContext()).inflate(R.layout.cvt, (ViewGroup) null);
        this.I = viewInflate;
        addView(viewInflate, layoutParams);
        i(false);
        View view = this.I;
        TextView textView = view != null ? (TextView) view.findViewById(R.id.nig) : null;
        this.f352601J = textView;
        if (textView != null) {
            textView.setOnClickListener(new l5(this));
        }
        View view2 = this.I;
        TextView textView2 = view2 != null ? (TextView) view2.findViewById(R.id.nii) : null;
        this.K = textView2;
        if (textView2 != null) {
            textView2.setOnClickListener(new w55.d(textView2, 300L, null, new m5(this)));
        }
        View view3 = this.I;
        TextView textView3 = view3 != null ? (TextView) view3.findViewById(R.id.nih) : null;
        this.L = textView3;
        if (textView3 != null) {
            textView3.setOnClickListener(new n5(this));
        }
        addView(getTextEditView(), new FrameLayout.LayoutParams(-1, -1));
        View textEditView = getTextEditView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(textEditView, arrayList.toArray(), "com/tencent/mm/view/StickerDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textEditView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(textEditView, "com/tencent/mm/view/StickerDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean zA = vs4.c.a();
        qq4.q presenter = getPresenter();
        if (presenter != null) {
            gk.g0 g0Var = (gk.g0) ((qq4.n) presenter).d(getTargetFeatureType());
            if (g0Var != null) {
                g0Var.f247839r = true;
                g0Var.C = zA;
                g0Var.E = zA;
                g0Var.G = false;
                g0Var.f247837J = true;
                g0Var.K = true;
                g0Var.L = this.f352604z;
                g0Var.Q = true;
                g0Var.T = this.H == f5.f352440f;
            }
        }
    }

    public final void f() {
        getTextEditView().clearFocus();
        StringBuilder sb6 = new StringBuilder("textEditView: cancel click, visible=");
        sb6.append(getTextEditView().getVisibility() == 0);
        String string = sb6.toString();
        String str = this.f352602x;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        if (getTextEditView().getVisibility() != 0) {
            vj.m6 m6Var = ((qq4.n) getPresenter()).f339133e;
            if (m6Var != null) {
                m6Var.g5();
                return;
            }
            return;
        }
        ((qq4.n) getPresenter()).n();
        if (getContext() instanceof MMActivity) {
            Context context = getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).hideVKB();
        }
        if (this.D) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "restoreCurrentItemOnEditText: ", null);
            gf0.f fVarG = g();
            if (fVarG != null) {
                qq4.q presenter = getPresenter();
                gk.g0 g0Var = presenter != null ? (gk.g0) ((qq4.n) presenter).d(getTargetFeatureType()) : null;
                ul.g gVar = g0Var != null ? (ul.g) g0Var.d() : null;
                if (gVar != null) {
                    gVar.add(fVarG);
                }
                if (g0Var != null) {
                    g0Var.q();
                }
            }
        }
        if (g() != null) {
            j();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "doOnDrawCancel: ", null);
        di5.a aVar = this.E;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final gf0.f g() {
        Object tag = this.f352472t.getTag();
        if (!(tag instanceof gf0.h) || !(tag instanceof gf0.f)) {
            return null;
        }
        Objects.toString(tag);
        return (gf0.f) tag;
    }

    public final f5 getBottomControlBarMode() {
        return this.H;
    }

    public final di5.a getCancelDrawCallback() {
        return this.E;
    }

    public final di5.l getConfirmDrawCallback() {
        return this.F;
    }

    @Override // s65.h
    public vj.k6[] getFeatures() {
        if (this.f352462g == null) {
            this.f352462g = new vj.k6[]{getTargetFeatureType()};
        }
        vj.k6[] mFeaturesTypes = this.f352462g;
        kotlin.jvm.internal.o.f(mFeaturesTypes, "mFeaturesTypes");
        return mFeaturesTypes;
    }

    @Override // s65.h
    public View getRubbishView() {
        if (this.f352466n == null) {
            this.f352467o = LayoutInflater.from(getContext()).inflate(R.layout.chf, (ViewGroup) this, false);
        }
        View mRubbishView = this.f352467o;
        kotlin.jvm.internal.o.f(mRubbishView, "mRubbishView");
        return mRubbishView;
    }

    public final vj.k6 getTargetFeatureType() {
        return vj.k6.STICKER;
    }

    @Override // s65.h
    public View getTextEditView() {
        if (this.f352466n == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f352602x, "getTextEditView: init", null);
            View viewInflate = ad.b(getContext()).inflate(R.layout.cvu, (ViewGroup) null);
            this.f352466n = viewInflate;
            View viewFindViewById = viewInflate.findViewById(R.id.o4a);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.view.StickerEditText");
            this.f352472t = (StickerEditText) viewFindViewById;
            View viewFindViewById2 = this.f352466n.findViewById(R.id.d6w);
            kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.Button");
            this.f352470r = (Button) viewFindViewById2;
            View viewFindViewById3 = this.f352466n.findViewById(R.id.d6s);
            kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.Button");
            this.f352471s = (Button) viewFindViewById3;
            View viewFindViewById4 = this.f352466n.findViewById(R.id.mii);
            kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type com.tencent.mm.view.footer.SelectColorBar");
            SelectColorBar selectColorBar = (SelectColorBar) viewFindViewById4;
            this.f352472t.setTextColor(-1);
            PhotoEditText photoEditText = this.f352472t;
            kotlin.jvm.internal.o.e(photoEditText, "null cannot be cast to non-null type com.tencent.mm.view.StickerEditText");
            ((StickerEditText) photoEditText).setBgColorAlpha(this.A);
            t05.c cVar = t05.c.f360109a;
            PhotoEditText mTextEV = this.f352472t;
            kotlin.jvm.internal.o.f(mTextEV, "mTextEV");
            cVar.b(mTextEV, 1);
            View viewFindViewById5 = this.f352466n.findViewById(R.id.agw);
            kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type com.tencent.mm.view.TextModeSelectView");
            TextModeSelectView textModeSelectView = (TextModeSelectView) viewFindViewById5;
            this.f352473u = textModeSelectView;
            textModeSelectView.setMode(ph5.c0.i(1, 2, 3));
            this.f352473u.setModeResourceMap(ph5.c1.j(new oh5.l(1, Integer.valueOf(R.raw.icons_filled_text_style1)), new oh5.l(2, Integer.valueOf(R.raw.icons_filled_text_style2)), new oh5.l(3, Integer.valueOf(R.raw.icons_filled_text_style3))));
            this.f352473u.setColorFilter(-1);
            this.f352473u.setModeChangeListener(new g5(this, selectColorBar));
            selectColorBar.setSelectColor(-1);
            selectColorBar.setSelectColorListener(new h5(this));
            this.f352470r.setOnClickListener(new i5(this));
            this.f352471s.setOnClickListener(new j5(this));
            this.f352466n.setOnClickListener(k5.f352547d);
        }
        View mTextEditView = this.f352466n;
        kotlin.jvm.internal.o.f(mTextEditView, "mTextEditView");
        return mTextEditView;
    }

    public final void h(int i16) {
        if (i16 <= 0) {
            return;
        }
        this.B = i16;
        PhotoEditText photoEditText = this.f352472t;
        StickerEditText stickerEditText = photoEditText instanceof StickerEditText ? (StickerEditText) photoEditText : null;
        if (stickerEditText != null) {
            stickerEditText.setLineBreakCountLimit(getInputLineMaxLimitCount());
        }
    }

    public final void i(boolean z16) {
        View view = this.I;
        if (view != null) {
            int visibility = view.getVisibility();
            int i16 = z16 ? 0 : 8;
            if (visibility != i16) {
                com.tencent.mm.sdk.platformtools.m2.j(this.f352602x, "updateBottomControlBarVisibility: from " + visibility + " to " + i16, null);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/view/StickerDrawingView", "updateBottomControlBarVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/view/StickerDrawingView", "updateBottomControlBarVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (z16) {
                    TextView textView = this.f352601J;
                    if (textView != null && textView.getVisibility() == 0) {
                        e(this, nt0.p2.f314401n, false, 2, null);
                    }
                    TextView textView2 = this.K;
                    if (textView2 != null && textView2.getVisibility() == 0) {
                        e(this, nt0.p2.f314402o, false, 2, null);
                    }
                    TextView textView3 = this.L;
                    if (textView3 != null && textView3.getVisibility() == 0) {
                        e(this, nt0.p2.f314403p, false, 2, null);
                    }
                }
            }
        }
    }

    public final void j() {
        Objects.toString(this.H);
        int iOrdinal = this.H.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2 && getRubbishView().getParent() == null) {
                ViewGroup.LayoutParams layoutParams = getRubbishView().getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.gravity = 81;
                int iC = layoutParams2.bottomMargin + nk.c(getContext());
                layoutParams2.bottomMargin = iC;
                layoutParams2.bottomMargin = iC + is4.a.b(getContext(), 32);
                View rubbishView = getRubbishView();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(rubbishView, arrayList.toArray(), "com/tencent/mm/view/StickerDrawingView", "updateBottomControlBarWithMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                rubbishView.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(rubbishView, "com/tencent/mm/view/StickerDrawingView", "updateBottomControlBarWithMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                addView(getRubbishView(), layoutParams2);
            }
            i(false);
        } else {
            i(true);
        }
        qq4.q presenter = getPresenter();
        if (presenter != null) {
            gk.g0 g0Var = (gk.g0) ((qq4.n) presenter).d(getTargetFeatureType());
            if (g0Var != null) {
                g0Var.T = this.H == f5.f352440f;
            }
        }
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        this.f352472t.postDelayed(new o5(this, i16), 160L);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i16) {
        super.onWindowVisibilityChanged(i16);
        com.tencent.mm.ui.tools.z3 z3Var = this.M;
        if (i16 == 0) {
            if (z3Var != null) {
                z3Var.e();
                return;
            } else {
                kotlin.jvm.internal.o.o("keyboardHeightProvider");
                throw null;
            }
        }
        if (z3Var != null) {
            z3Var.d();
        } else {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
    }

    public final void setBottomControlBarMode(f5 value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.H = value;
        value.toString();
    }

    public final void setCancelDrawCallback(di5.a aVar) {
        this.E = aVar;
    }

    public final void setConfirmDrawCallback(di5.l lVar) {
        this.F = lVar;
    }
}
