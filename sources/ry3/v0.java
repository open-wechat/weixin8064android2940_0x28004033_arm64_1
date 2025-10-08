package ry3;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.g1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.w1;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import mt3.a1;

/* loaded from: classes4.dex */
public class v0 extends v {
    public MMPinProgressBtn A;
    public com.tencent.mm.plugin.sns.storage.p B;
    public wx3.v C;
    public final a1 F;

    /* renamed from: p */
    public Context f350800p;

    /* renamed from: q */
    public View f350801q;

    /* renamed from: r */
    public View f350802r;

    /* renamed from: s */
    public TextView f350803s;

    /* renamed from: t */
    public TextView f350804t;

    /* renamed from: u */
    public TextView f350805u;

    /* renamed from: v */
    public TextView f350806v;

    /* renamed from: w */
    public View f350807w;

    /* renamed from: x */
    public SphereImageView f350808x;

    /* renamed from: y */
    public ImageView f350809y;

    /* renamed from: z */
    public View f350810z;
    public String D = null;
    public int E = 0;
    public final wx3.u G = new r0(this);
    public final wx3.c0 H = new u0(this);

    public v0(TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, a1 a1Var) {
        this.f350791d = timeLineObject;
        this.f350792e = snsInfo;
        this.f350798n = iVar;
        this.F = a1Var;
    }

    public static /* synthetic */ ImageView l(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        ImageView imageView = v0Var.f350809y;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        return imageView;
    }

    public static /* synthetic */ MMPinProgressBtn m(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        MMPinProgressBtn mMPinProgressBtn = v0Var.A;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        return mMPinProgressBtn;
    }

    public static /* synthetic */ com.tencent.mm.plugin.sns.storage.p n(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        com.tencent.mm.plugin.sns.storage.p pVar = v0Var.B;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        return pVar;
    }

    @Override // ry3.v
    public void d(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        this.f350793f = view;
        this.f350794g = view2;
        this.f350800p = view.getContext();
        this.f350810z = view.findViewById(R.id.new_res_0x7f095c80);
        this.f350801q = view.findViewById(R.id.ofu);
        this.f350802r = view.findViewById(R.id.aug);
        this.f350803s = (TextView) view.findViewById(R.id.ofw);
        this.f350804t = (TextView) view.findViewById(R.id.ofv);
        this.f350805u = (TextView) view.findViewById(R.id.aui);
        this.f350806v = (TextView) view.findViewById(R.id.auh);
        this.f350807w = view.findViewById(R.id.aut);
        this.f350809y = (ImageView) view.findViewById(R.id.jc5);
        this.f350808x = (SphereImageView) view.findViewById(R.id.nex);
        MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) view.findViewById(R.id.lbi);
        this.A = mMPinProgressBtn;
        mMPinProgressBtn.setMax(50);
        float fD = pw3.l0.D(R.dimen.a_q);
        float fD2 = pw3.l0.D(R.dimen.a_l);
        this.f350803s.setTextSize(0, fD);
        this.f350804t.setTextSize(0, fD2);
        this.f350805u.setTextSize(0, fD);
        this.f350806v.setTextSize(0, fD2);
        this.f350808x.i(1.8f, 30.0f, -2.0f);
        this.f350808x.setTouchSensitivity(0.45f);
        this.f350808x.setEventListener(this.H);
        this.f350808x.setTouchEnabled(true);
        this.f350808x.setSensorEnabled(false);
        this.f350808x.k();
        wx3.v vVar = new wx3.v();
        this.C = vVar;
        wx3.u uVar = this.G;
        SnsMethodCalculate.markStartTimeMs("setOnLoadListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        vVar.f418037a = uVar;
        SnsMethodCalculate.markEndTimeMs("setOnLoadListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "initView, hash=" + this.f350808x.hashCode(), null);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
    }

    @Override // ry3.v
    public void j() {
        ViewGroup.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        try {
            m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "refreshView, hash=" + this.f350808x.hashCode(), null);
            SnsInfo snsInfoA = g1.a(this.f350792e.getSnsId());
            this.f350792e = snsInfoA;
            this.B = null;
            if (snsInfoA != null && snsInfoA.getAdXml() != null) {
                this.B = this.f350792e.getAdXml().adSphereCardInfo;
            }
            View view = this.f350801q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f350803s.setVisibility(8);
            this.f350804t.setVisibility(8);
            View view2 = this.f350802r;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f350805u.setVisibility(8);
            this.f350806v.setVisibility(8);
            View view3 = this.f350807w;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.B != null) {
                int iU = pw3.l0.u("MicroMsg.SphereImageView.SphereCardAdDetailItem", this.f350800p, o(), this.f350799o);
                int i16 = this.B.f156355a;
                if (i16 == 0) {
                    layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    layoutParams.width = iU;
                    layoutParams.height = (int) (iU * 0.75f);
                } else if (i16 == 1) {
                    layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    layoutParams.width = iU;
                    layoutParams.height = iU;
                } else {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    ViewGroup.LayoutParams layoutParams2 = this.f350793f.getLayoutParams();
                    layoutParams2.width = layoutParams.width;
                    layoutParams2.height = layoutParams.height;
                    this.f350793f.setLayoutParams(layoutParams2);
                    ((RoundedCornerFrameLayout) this.f350793f).setRadius(is4.a.b(this.f350800p, 8));
                    ViewGroup.LayoutParams layoutParams3 = this.f350808x.getLayoutParams();
                    layoutParams3.width = layoutParams.width;
                    layoutParams3.height = layoutParams.height;
                    this.f350808x.setLayoutParams(layoutParams3);
                    ViewGroup.LayoutParams layoutParams4 = this.f350809y.getLayoutParams();
                    layoutParams4.width = layoutParams3.width;
                    layoutParams4.height = layoutParams3.height;
                    this.f350809y.setLayoutParams(layoutParams4);
                }
                int i17 = this.B.f156359e;
                if (i17 == 0) {
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb((int) (r0.f156358d * 2.55f), 0, 0, 0), Color.argb(0, 0, 0, 0)});
                    gradientDrawable.setGradientType(0);
                    this.f350801q.setBackground(gradientDrawable);
                    if (!x8.K0(this.B.f156356b) || !x8.K0(this.B.f156357c)) {
                        View view4 = this.f350801q;
                        je0.a aVar = new je0.a();
                        je0.c.d(0, aVar);
                        ie0.a.d(view4, aVar.b(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) aVar.a(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    View view5 = this.f350802r;
                    je0.a aVar2 = new je0.a();
                    je0.c.d(8, aVar2);
                    ie0.a.d(view5, aVar2.b(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) aVar2.a(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    if (!x8.K0(this.B.f156356b)) {
                        this.f350803s.setVisibility(0);
                        this.f350803s.setText(w1.ga().ma(this.f350803s.getContext(), this.B.f156356b));
                    }
                    if (!x8.K0(this.B.f156357c)) {
                        this.f350804t.setVisibility(0);
                        this.f350804t.setText(w1.ga().ma(this.f350804t.getContext(), this.B.f156357c));
                    }
                } else if (i17 == 1) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb((int) (r0.f156358d * 2.55f), 0, 0, 0), Color.argb(0, 0, 0, 0)});
                    gradientDrawable2.setGradientType(0);
                    View view6 = this.f350801q;
                    je0.a aVar3 = new je0.a();
                    je0.c.d(8, aVar3);
                    ie0.a.d(view6, aVar3.b(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) aVar3.a(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f350802r.setBackground(gradientDrawable2);
                    if (!x8.K0(this.B.f156356b) || !x8.K0(this.B.f156357c)) {
                        View view7 = this.f350802r;
                        je0.a aVar4 = new je0.a();
                        je0.c.d(0, aVar4);
                        ie0.a.d(view7, aVar4.b(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view7.setVisibility(((Integer) aVar4.a(0)).intValue());
                        ie0.a.f(view7, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.f350807w.getLayoutParams();
                        layoutParams5.topMargin = is4.a.b(this.f350800p, 4);
                        this.f350807w.setLayoutParams(layoutParams5);
                    }
                    if (!x8.K0(this.B.f156356b)) {
                        this.f350805u.setVisibility(0);
                        this.f350805u.setText(w1.ga().ma(this.f350805u.getContext(), this.B.f156356b));
                    }
                    if (!x8.K0(this.B.f156357c)) {
                        this.f350806v.setVisibility(0);
                        this.f350806v.setText(w1.ga().ma(this.f350806v.getContext(), this.B.f156357c));
                    }
                }
                SnsInfo snsInfo = this.f350792e;
                if (snsInfo != null && snsInfo.getAdInfo().isWeapp()) {
                    GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb((int) (this.B.f156358d * 2.55f), 0, 0, 0), Color.argb(0, 0, 0, 0)});
                    gradientDrawable3.setGradientType(0);
                    View view8 = this.f350802r;
                    je0.a aVar5 = new je0.a();
                    je0.c.d(0, aVar5);
                    ie0.a.d(view8, aVar5.b(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view8.setVisibility(((Integer) aVar5.a(0)).intValue());
                    ie0.a.f(view8, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.f350802r.setBackground(gradientDrawable3);
                    View view9 = this.f350807w;
                    je0.a aVar6 = new je0.a();
                    je0.c.d(0, aVar6);
                    ie0.a.d(view9, aVar6.b(), "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view9.setVisibility(((Integer) aVar6.a(0)).intValue());
                    ie0.a.f(view9, "com/tencent/mm/plugin/sns/ui/detail/item/SphereCardAdDetailItem", "refreshView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                this.f350808x.setVisibility(0);
                this.f350808x.setTag(this);
                this.f350808x.setOnClickListener(this.f350798n.S);
                String str = this.D;
                if (str == null || !str.equals(this.B.f156361g)) {
                    m2.j("MicroMsg.SphereImageView.SphereCardAdDetailItem", "loadImage", null);
                    p();
                    this.C.e(this.B.f156361g, this.f350808x.getLayoutParams().width, this.f350808x.getLayoutParams().height, "scene_timeline");
                    this.D = this.B.f156361g;
                } else {
                    m2.d("MicroMsg.SphereImageView.SphereCardAdDetailItem", "invalid refreshView");
                }
            } else {
                m2.e("MicroMsg.SphereImageView.SphereCardAdDetailItem", "invalid spherecardinfo", null);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdDetailItem", "refreshView, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
    }

    public final int o() {
        SnsMethodCalculate.markStartTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        a1 a1Var = this.F;
        if (a1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
            return 1;
        }
        int i16 = a1Var.f306594j;
        SnsMethodCalculate.markEndTimeMs("getSource", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        return i16;
    }

    public void p() {
        SnsMethodCalculate.markStartTimeMs("showMaskView", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
        try {
            this.f350809y.setVisibility(0);
            com.tencent.mm.plugin.sns.storage.p pVar = this.B;
            String str = pVar.f156361g;
            String str2 = pVar.f156362h;
            new wx3.t(str, str2, "scene_timeline", new q0(this, str, str2)).execute(new Void[0]);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdDetailItem", "showMaskView exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("showMaskView", "com.tencent.mm.plugin.sns.ui.detail.item.SphereCardAdDetailItem");
    }
}
