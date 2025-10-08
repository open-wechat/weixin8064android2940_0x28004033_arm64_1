package s65;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.PhotoEditText;
import com.tencent.mm.view.TextModeSelectView;
import com.tencent.mm.view.footer.SelectColorBar;
import java.util.ArrayList;
import java.util.Collections;
import vj.y9;

/* loaded from: classes13.dex */
public final class f6 extends h {

    /* renamed from: x, reason: collision with root package name */
    public float f352442x;

    @Override // s65.h
    public v65.f a() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        qq4.q presenter = getPresenter();
        kotlin.jvm.internal.o.f(presenter, "getPresenter(...)");
        return new v65.k(context, presenter);
    }

    @Override // s65.h
    public x65.c b() {
        return new x65.h(getContext(), getPresenter());
    }

    @Override // s65.h
    public void d() throws Throwable {
        ((qq4.n) getPresenter()).l(getConfig());
        removeAllViews();
        getTextEditView();
        this.f352442x = com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.f36526d7);
        ViewGroup.LayoutParams layoutParams = getRubbishView().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = (int) getResources().getDimension(R.dimen.f36550dv);
        View rubbishView = getRubbishView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(rubbishView, arrayList.toArray(), "com/tencent/mm/view/VideoCoverDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        rubbishView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(rubbishView, "com/tencent/mm/view/VideoCoverDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        addView(getRubbishView(), layoutParams2);
        addView(getBaseBoardView(), new FrameLayout.LayoutParams(-1, -1));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, (int) getResources().getDimension(R.dimen.f37228x6));
        layoutParams3.gravity = 80;
        addView(getFooterBg(), layoutParams3);
        addView(getBaseFooterView(), layoutParams3);
        addView(getTextEditView(), new FrameLayout.LayoutParams(-1, -1));
        View textEditView = getTextEditView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(textEditView, arrayList2.toArray(), "com/tencent/mm/view/VideoCoverDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        textEditView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(textEditView, "com/tencent/mm/view/VideoCoverDrawingView", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, y9.a(getContext()));
        layoutParams4.gravity = 80;
        layoutParams4.bottomMargin += nk.c(getContext());
        getBaseFooterView().setVisibility(8);
        qq4.q presenter = getPresenter();
        if (presenter != null) {
            gk.z zVar = (gk.z) ((qq4.n) presenter).d(vj.k6.TEXT);
            if (zVar != null) {
                zVar.C = true;
                zVar.G = true;
            }
        }
    }

    @Override // s65.h
    public vj.k6[] getFeatures() {
        if (this.f352462g == null) {
            this.f352462g = new vj.k6[]{vj.k6.TEXT};
        }
        vj.k6[] mFeaturesTypes = this.f352462g;
        kotlin.jvm.internal.o.f(mFeaturesTypes, "mFeaturesTypes");
        return mFeaturesTypes;
    }

    @Override // s65.h
    public View getRubbishView() {
        if (this.f352466n == null) {
            this.f352467o = LayoutInflater.from(getContext()).inflate(R.layout.d3a, (ViewGroup) this, false);
        }
        View mRubbishView = this.f352467o;
        kotlin.jvm.internal.o.f(mRubbishView, "mRubbishView");
        return mRubbishView;
    }

    @Override // s65.h
    public View getTextEditView() {
        if (this.f352466n == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.d3_, (ViewGroup) null);
            this.f352466n = viewInflate;
            View viewFindViewById = viewInflate.findViewById(R.id.o4a);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type com.tencent.mm.view.PhotoEditText");
            this.f352472t = (PhotoEditText) viewFindViewById;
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
            View viewFindViewById5 = this.f352466n.findViewById(R.id.agw);
            kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type com.tencent.mm.view.TextModeSelectView");
            TextModeSelectView textModeSelectView = (TextModeSelectView) viewFindViewById5;
            this.f352473u = textModeSelectView;
            textModeSelectView.setTag(-707825);
            this.f352473u.setMode(ph5.c0.i(1, 2, 3));
            this.f352473u.setModeResourceMap(ph5.c1.j(new oh5.l(1, Integer.valueOf(R.raw.icons_filled_text_style1)), new oh5.l(2, Integer.valueOf(R.raw.icons_filled_text_style2)), new oh5.l(3, Integer.valueOf(R.raw.icons_filled_text_style3))));
            this.f352473u.setColorFilter(-1);
            this.f352473u.setModeChangeListener(new z5(selectColorBar, this));
            selectColorBar.setSelectColor(-1);
            selectColorBar.setSelectColorListener(new a6(this));
            this.f352470r.setOnClickListener(new b6(this));
            this.f352471s.setOnClickListener(new c6(this));
            this.f352466n.setOnClickListener(d6.f352391d);
        }
        View mTextEditView = this.f352466n;
        kotlin.jvm.internal.o.f(mTextEditView, "mTextEditView");
        return mTextEditView;
    }
}
