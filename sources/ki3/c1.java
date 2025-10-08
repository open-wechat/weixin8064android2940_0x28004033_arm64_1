package ki3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorSecondCutPromotionTopEndView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorSecondCutPromotionView;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes4.dex */
public final class c1 extends a implements View.OnClickListener {

    /* renamed from: s, reason: collision with root package name */
    public static final z0 f289974s = new z0(null);

    /* renamed from: t, reason: collision with root package name */
    public static final Map f289975t = ph5.c1.j(new oh5.l(1, kk3.k0.f290947h), new oh5.l(2, kk3.k0.f290944e), new oh5.l(3, kk3.k0.f290945f), new oh5.l(4, kk3.k0.f290946g));

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f289976f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f289977g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.a f289978h;

    /* renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f289979i;

    /* renamed from: m, reason: collision with root package name */
    public final EditorSecondCutPromotionTopEndView f289980m;

    /* renamed from: n, reason: collision with root package name */
    public final EditorSecondCutPromotionView f289981n;

    /* renamed from: o, reason: collision with root package name */
    public Integer f289982o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f289983p;

    /* renamed from: q, reason: collision with root package name */
    public int f289984q;

    /* renamed from: r, reason: collision with root package name */
    public String f289985r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(ViewGroup parent, ui3.z status, di5.l videoInfoFetcher, di5.a isCaptureScene) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(videoInfoFetcher, "videoInfoFetcher");
        kotlin.jvm.internal.o.g(isCaptureScene, "isCaptureScene");
        this.f289976f = parent;
        this.f289977g = videoInfoFetcher;
        this.f289978h = isCaptureScene;
        this.f289979i = kotlinx.coroutines.y0.b();
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        EditorSecondCutPromotionTopEndView editorSecondCutPromotionTopEndView = new EditorSecondCutPromotionTopEndView(context, null, 0, 6, null);
        this.f289980m = editorSecondCutPromotionTopEndView;
        EditorSecondCutPromotionView editorSecondCutPromotionView = (EditorSecondCutPromotionView) parent.findViewById(R.id.s7f);
        this.f289981n = editorSecondCutPromotionView;
        Context context2 = parent.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((ViewGroup) ((MMActivity) context2).findViewById(android.R.id.content)).addView(editorSecondCutPromotionTopEndView);
        ViewGroup.LayoutParams layoutParams = editorSecondCutPromotionTopEndView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        editorSecondCutPromotionTopEndView.setLayoutParams(layoutParams2);
        editorSecondCutPromotionTopEndView.setTranslationZ(10.0f);
        editorSecondCutPromotionTopEndView.setVisibility(8);
        editorSecondCutPromotionTopEndView.setEntryClickListener(this);
        if (editorSecondCutPromotionView != null) {
            editorSecondCutPromotionView.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditSecondCutPromotionPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer num = this.f289982o;
        kk3.k0 k0Var = num != null ? (kk3.k0) f289975t.get(Integer.valueOf(num.intValue())) : null;
        kk3.o0 o0VarA = kk3.o0.f290963e.a(Integer.valueOf(this.f289984q), ((Boolean) this.f289978h.invoke()).booleanValue());
        int i16 = this.f289984q;
        kotlinx.coroutines.l.d(this.f289979i, null, null, new b1(this, o0VarA, k0Var, i16 == 1 ? 0 : null, i16 == 1 ? "session" : "moments", null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditSecondCutPromotionPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void z(int i16) {
        if (this.f289983p) {
            this.f289982o = Integer.valueOf(i16);
            z0 z0Var = f289974s;
            int i17 = this.f289984q;
            di5.a aVar = this.f289978h;
            boolean zBooleanValue = ((Boolean) aVar.invoke()).booleanValue();
            EditorSecondCutPromotionTopEndView editorSecondCutPromotionTopEndView = this.f289980m;
            z0Var.a(editorSecondCutPromotionTopEndView, i17, zBooleanValue);
            int i18 = this.f289984q;
            boolean zBooleanValue2 = ((Boolean) aVar.invoke()).booleanValue();
            EditorSecondCutPromotionView editorSecondCutPromotionView = this.f289981n;
            z0Var.a(editorSecondCutPromotionView, i18, zBooleanValue2);
            ViewGroup viewGroup = this.f289976f;
            if (i16 == 1) {
                String strR = is4.a.r(viewGroup.getContext(), R.string.n2l);
                kotlin.jvm.internal.o.f(strR, "getString(...)");
                editorSecondCutPromotionTopEndView.getClass();
                EditorSecondCutPromotionView editorSecondCutPromotionView2 = editorSecondCutPromotionTopEndView.f146773d;
                editorSecondCutPromotionView2.getClass();
                editorSecondCutPromotionView2.f146774d.setText(strR);
                lq1.a.i(editorSecondCutPromotionTopEndView, "video_edit_basic_miaojian_jump_pagefrom", 1);
            } else if (i16 == 2) {
                String strR2 = is4.a.r(viewGroup.getContext(), R.string.n2n);
                kotlin.jvm.internal.o.f(strR2, "getString(...)");
                editorSecondCutPromotionTopEndView.getClass();
                EditorSecondCutPromotionView editorSecondCutPromotionView3 = editorSecondCutPromotionTopEndView.f146773d;
                editorSecondCutPromotionView3.getClass();
                editorSecondCutPromotionView3.f146774d.setText(strR2);
                lq1.a.i(editorSecondCutPromotionTopEndView, "video_edit_basic_miaojian_jump_pagefrom", 3);
            } else if (i16 == 3) {
                String strR3 = is4.a.r(viewGroup.getContext(), R.string.n2k);
                kotlin.jvm.internal.o.f(strR3, "getString(...)");
                editorSecondCutPromotionTopEndView.getClass();
                EditorSecondCutPromotionView editorSecondCutPromotionView4 = editorSecondCutPromotionTopEndView.f146773d;
                editorSecondCutPromotionView4.getClass();
                editorSecondCutPromotionView4.f146774d.setText(strR3);
                lq1.a.i(editorSecondCutPromotionTopEndView, "video_edit_basic_miaojian_jump_pagefrom", 4);
            } else if (i16 == 4) {
                if (editorSecondCutPromotionView != null) {
                    String strR4 = is4.a.r(viewGroup.getContext(), R.string.n2p);
                    kotlin.jvm.internal.o.f(strR4, "getString(...)");
                    editorSecondCutPromotionView.f146774d.setText(strR4);
                }
                if (editorSecondCutPromotionView != null) {
                    lq1.a.i(editorSecondCutPromotionView, "video_edit_basic_miaojian_jump_pagefrom", 2);
                }
            }
            if (i16 == 4) {
                if (editorSecondCutPromotionView != null) {
                    editorSecondCutPromotionView.setVisibility(0);
                }
                editorSecondCutPromotionTopEndView.setVisibility(8);
            } else {
                if (editorSecondCutPromotionView != null) {
                    editorSecondCutPromotionView.setVisibility(8);
                }
                editorSecondCutPromotionTopEndView.setVisibility(0);
            }
        }
    }
}
