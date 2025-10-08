package com.tencent.mm.plugin.sns.ui.item;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.w1;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes4.dex */
public class s0 extends BaseTimeLineItem {

    /* renamed from: t */
    public wx3.v f159504t;

    /* renamed from: u */
    public com.tencent.mm.plugin.sns.storage.p f159505u;

    /* renamed from: v */
    public r0 f159506v;

    /* renamed from: w */
    public boolean f159507w = true;

    /* renamed from: x */
    public boolean f159508x = true;

    /* renamed from: y */
    public String f159509y = null;

    /* renamed from: z */
    public final q3 f159510z = new q3(Looper.getMainLooper());
    public int A = 0;
    public final wx3.u B = new uz3.u(this);
    public final wx3.c0 C = new uz3.x(this);
    public boolean D = false;

    public void G(SphereImageView sphereImageView, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setIsInLowPriority", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        sphereImageView.hashCode();
        this.D = z16;
        if (z16) {
            sphereImageView.setSensorEnabled(false);
        } else if (!this.f159507w) {
            sphereImageView.setSensorEnabled(true);
        }
        SnsMethodCalculate.markEndTimeMs("setIsInLowPriority", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        try {
            r0 r0Var = (r0) baseViewHolder;
            this.f159506v = r0Var;
            m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "buildContent, holder=" + baseViewHolder.hashCode(), null);
            if (BaseTimeLineItem.s(baseViewHolder) != null) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cu9);
                if (!baseViewHolder.f159386q) {
                    r0Var.J0 = BaseTimeLineItem.s(baseViewHolder).inflate();
                    baseViewHolder.f159386q = true;
                }
            } else if (!baseViewHolder.f159386q) {
                r0Var.J0 = baseViewHolder.f159370i.findViewById(R.id.new_res_0x7f095c80);
                baseViewHolder.f159386q = true;
            }
            r0Var.H0 = r0Var.f159370i.findViewById(R.id.ofu);
            r0Var.I0 = r0Var.f159370i.findViewById(R.id.aug);
            r0Var.L0 = (TextView) r0Var.f159370i.findViewById(R.id.ofw);
            r0Var.M0 = (TextView) r0Var.f159370i.findViewById(R.id.ofv);
            r0Var.N0 = (TextView) r0Var.f159370i.findViewById(R.id.aui);
            r0Var.O0 = (TextView) r0Var.f159370i.findViewById(R.id.auh);
            r0Var.K0 = (SphereImageView) r0Var.f159370i.findViewById(R.id.nex);
            r0Var.P0 = r0Var.f159370i.findViewById(R.id.aut);
            r0Var.Q0 = (ImageView) r0Var.f159370i.findViewById(R.id.jc5);
            MMPinProgressBtn mMPinProgressBtn = (MMPinProgressBtn) r0Var.f159370i.findViewById(R.id.lbi);
            r0Var.R0 = mMPinProgressBtn;
            mMPinProgressBtn.setMax(50);
            float fD = pw3.l0.D(R.dimen.a_q);
            float fD2 = pw3.l0.D(R.dimen.a_l);
            int i16 = 0;
            r0Var.L0.setTextSize(0, fD);
            r0Var.M0.setTextSize(0, fD2);
            r0Var.N0.setTextSize(0, fD);
            r0Var.O0.setTextSize(0, fD2);
            m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "buildContent, disable touch and sensor", null);
            r0Var.K0.setTouchEnabled(false);
            r0Var.K0.setSensorEnabled(false);
            r0Var.K0.i(1.8f, 30.0f, -2.0f);
            r0Var.K0.setTouchSensitivity(0.45f);
            r0Var.K0.setEventListener(this.C);
            r0Var.K0.setOnlyHorizontalScroll(true);
            wx3.v vVar = new wx3.v();
            this.f159504t = vVar;
            wx3.u uVar = this.B;
            SnsMethodCalculate.markStartTimeMs("setOnLoadListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            vVar.f418037a = uVar;
            SnsMethodCalculate.markEndTimeMs("setOnLoadListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
            com.tencent.mm.plugin.sns.storage.p pVar = this.f159505u;
            if (pVar != null) {
                i16 = pVar.f156360f;
            }
            this.f159510z.postDelayed(new p0(this, i16, r0Var), i16);
            m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "viewHash=" + r0Var.K0.hashCode() + ", touchDelay=" + i16, null);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "buildContent exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) {
        String str;
        long jCurrentTimeMillis;
        ViewGroup.LayoutParams layoutParams;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        try {
            jCurrentTimeMillis = System.currentTimeMillis();
        } catch (Throwable th6) {
            th = th6;
            str = "fillItem";
        }
        if (baseViewHolder.f159399w0) {
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "fillItem, holder is busy", null);
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
            return;
        }
        r0 r0Var = (r0) baseViewHolder;
        SnsInfo snsInfo = vsVar.f160842a;
        com.tencent.mm.plugin.sns.storage.p pVar = (snsInfo == null || snsInfo.getAdXml() == null) ? null : snsInfo.getAdXml().adSphereCardInfo;
        this.f159505u = pVar;
        StringBuilder sb6 = new StringBuilder("ad fillItem, sphereCard, pos=");
        sb6.append(i16);
        sb6.append(", snsId=");
        sb6.append(timeLineObject == null ? "" : timeLineObject.Id);
        sb6.append(", hash=");
        sb6.append(r0Var.K0.hashCode());
        sb6.append(", isFirst=");
        sb6.append(this.f159508x);
        sb6.append(", snsInfo.hash=");
        sb6.append(snsInfo != null ? snsInfo.hashCode() : 0);
        m2.j("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", sb6.toString(), null);
        View view = r0Var.H0;
        je0.a aVar = new je0.a();
        je0.c.d(8, aVar);
        ie0.a.d(view, aVar.b(), "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) aVar.a(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        r0Var.L0.setVisibility(8);
        r0Var.M0.setVisibility(8);
        View view2 = r0Var.I0;
        je0.a aVar2 = new je0.a();
        je0.c.d(8, aVar2);
        ie0.a.d(view2, aVar2.b(), "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) aVar2.a(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        r0Var.N0.setVisibility(8);
        r0Var.O0.setVisibility(8);
        View view3 = r0Var.P0;
        je0.a aVar3 = new je0.a();
        je0.c.d(8, aVar3);
        ie0.a.d(view3, aVar3.b(), "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) aVar3.a(0)).intValue());
        str = view3;
        ie0.a.f(str, "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        try {
            if (pVar != null) {
                int iU = pw3.l0.u("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", this.f159342f, 0, this.f159340d);
                int i18 = pVar.f156355a;
                if (i18 == 0) {
                    ViewGroup.LayoutParams layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                    layoutParams2.width = iU;
                    layoutParams2.height = (int) (iU * 0.75f);
                    layoutParams = layoutParams2;
                } else if (i18 == 1) {
                    layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    layoutParams.width = iU;
                    layoutParams.height = iU;
                } else {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    ViewGroup.LayoutParams layoutParams3 = r0Var.J0.getLayoutParams();
                    layoutParams3.width = layoutParams.width;
                    layoutParams3.height = layoutParams.height;
                    r0Var.J0.setLayoutParams(layoutParams3);
                    str = "fillItem";
                    ((RoundedCornerFrameLayout) r0Var.J0).setRadius(is4.a.b(this.f159342f, 8));
                    ViewGroup.LayoutParams layoutParams4 = r0Var.K0.getLayoutParams();
                    layoutParams4.width = layoutParams.width;
                    layoutParams4.height = layoutParams.height;
                    r0Var.K0.setLayoutParams(layoutParams4);
                    ViewGroup.LayoutParams layoutParams5 = r0Var.Q0.getLayoutParams();
                    layoutParams5.width = layoutParams4.width;
                    layoutParams5.height = layoutParams4.height;
                    r0Var.Q0.setLayoutParams(layoutParams5);
                } else {
                    str = "fillItem";
                }
                int i19 = pVar.f156359e;
                if (i19 == 0) {
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb((int) (pVar.f156358d * 2.55f), 0, 0, 0), Color.argb(0, 0, 0, 0)});
                    gradientDrawable.setGradientType(0);
                    r0Var.H0.setBackground(gradientDrawable);
                    if (!x8.K0(pVar.f156356b) || !x8.K0(pVar.f156357c)) {
                        View view4 = r0Var.H0;
                        je0.a aVar4 = new je0.a();
                        je0.c.d(0, aVar4);
                        ie0.a.d(view4, aVar4.b(), "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view4.setVisibility(((Integer) aVar4.a(0)).intValue());
                        ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                    if (!x8.K0(pVar.f156356b)) {
                        r0Var.L0.setVisibility(0);
                        r0Var.L0.setText(w1.ga().ma(r0Var.L0.getContext(), pVar.f156356b));
                    }
                    if (!x8.K0(pVar.f156357c)) {
                        r0Var.M0.setVisibility(0);
                        r0Var.M0.setText(w1.ga().ma(r0Var.M0.getContext(), pVar.f156357c));
                    }
                } else if (i19 == 1) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb((int) (pVar.f156358d * 2.55f), 0, 0, 0), Color.argb(0, 0, 0, 0)});
                    gradientDrawable2.setGradientType(0);
                    r0Var.I0.setBackground(gradientDrawable2);
                    if (!x8.K0(pVar.f156356b) || !x8.K0(pVar.f156357c)) {
                        View view5 = r0Var.I0;
                        je0.a aVar5 = new je0.a();
                        je0.c.d(0, aVar5);
                        ie0.a.d(view5, aVar5.b(), "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view5.setVisibility(((Integer) aVar5.a(0)).intValue());
                        ie0.a.f(view5, "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) r0Var.P0.getLayoutParams();
                        layoutParams6.topMargin = is4.a.b(r0Var.J0.getContext(), 4);
                        r0Var.P0.setLayoutParams(layoutParams6);
                    }
                    if (!x8.K0(pVar.f156356b)) {
                        r0Var.N0.setVisibility(0);
                        r0Var.N0.setText(w1.ga().ma(r0Var.N0.getContext(), pVar.f156356b));
                    }
                    if (!x8.K0(pVar.f156357c)) {
                        r0Var.O0.setVisibility(0);
                        r0Var.O0.setText(w1.ga().ma(r0Var.O0.getContext(), pVar.f156357c));
                    }
                }
                if (snsInfo != null && snsInfo.getAdInfo().isWeapp()) {
                    GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb((int) (pVar.f156358d * 2.55f), 0, 0, 0), Color.argb(0, 0, 0, 0)});
                    gradientDrawable3.setGradientType(0);
                    View view6 = r0Var.I0;
                    je0.a aVar6 = new je0.a();
                    je0.c.d(0, aVar6);
                    ie0.a.d(view6, aVar6.b(), "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) aVar6.a(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    r0Var.I0.setBackground(gradientDrawable3);
                    View view7 = r0Var.P0;
                    je0.a aVar7 = new je0.a();
                    je0.c.d(0, aVar7);
                    ie0.a.d(view7, aVar7.b(), "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view7.setVisibility(((Integer) aVar7.a(0)).intValue());
                    ie0.a.f(view7, "com/tencent/mm/plugin/sns/ui/item/SphereCardAdTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (this.f159508x) {
                    r0Var.Q0.setVisibility(0);
                    String str2 = pVar.f156361g;
                    String str3 = pVar.f156362h;
                    new wx3.t(str2, str3, "scene_timeline", new q0(this, str2, r0Var, str3)).execute(new Void[0]);
                }
                r0Var.K0.setVisibility(0);
                r0Var.K0.setOnClickListener(ppVar.f160248f.S);
                r0Var.K0.setTag(baseViewHolder);
                if (!this.f159507w && !this.D) {
                    m2.i("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "fillItem !first, enable sensor");
                    r0Var.K0.setSensorEnabled(true);
                }
                String str4 = this.f159509y;
                if (str4 == null || !str4.equals(pVar.f156361g)) {
                    m2.i("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "fillItem, loadImage, hash=" + r0Var.K0.hashCode());
                    ViewGroup.LayoutParams layoutParams7 = r0Var.K0.getLayoutParams();
                    this.f159504t.e(pVar.f156361g, layoutParams7.width, layoutParams7.height, "scene_timeline");
                    this.f159509y = pVar.f156361g;
                }
                this.f159508x = false;
            } else {
                str = "fillItem";
                m2.d("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "sphereCardInfo==null, invalid sphereCard");
            }
            m2.i("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "fillItem total timeCost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Throwable th7) {
            th = th7;
            m2.e("MicroMsg.SphereImageView.SphereCardAdTimeLineItem", "fillItem exp=" + th.toString(), null);
            h(vsVar, 3);
            SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        }
        h(vsVar, 3);
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.SphereCardAdTimeLineItem");
        return "SphereCardAdTimeLineItem";
    }
}
