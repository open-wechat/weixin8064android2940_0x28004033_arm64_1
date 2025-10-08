package com.tencent.mm.pluginsdk.ui.otherway;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import tw4.d5;

/* loaded from: classes6.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f180511d;

    /* renamed from: e */
    public final /* synthetic */ LinearLayout f180512e;

    /* renamed from: f */
    public final /* synthetic */ u f180513f;

    /* renamed from: g */
    public final /* synthetic */ c75.s0 f180514g;

    /* renamed from: h */
    public final /* synthetic */ ej.m f180515h;

    public h0(k0 k0Var, LinearLayout linearLayout, u uVar, c75.s0 s0Var, ej.m mVar) {
        this.f180511d = k0Var;
        this.f180512e = linearLayout;
        this.f180513f = uVar;
        this.f180514g = s0Var;
        this.f180515h = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int width;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/otherway/OpenWayAdLineItemConvert$onBindViewHolder$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.OpenWayAdLineItemConvert", "ad_desc_content_ll click", null);
        k0 k0Var = this.f180511d;
        y60.g gVar = k0Var.f180541f;
        if (gVar != null) {
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("yuanbo_ad_component_promotion", "view_clk", gVar.f430154e, 35480);
        }
        View viewInflate = View.inflate(view.getContext(), R.layout.drs, null);
        d5 d5Var = k0Var.f180542g;
        if (d5Var != null && d5Var.isShowing()) {
            d5 d5Var2 = k0Var.f180542g;
            if (d5Var2 != null) {
                d5Var2.dismiss();
            }
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/otherway/OpenWayAdLineItemConvert$onBindViewHolder$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        d5 d5Var3 = new d5(viewInflate, -2, -2);
        d5Var3.setTouchable(true);
        d5Var3.setFocusable(false);
        k0Var.f180542g = d5Var3;
        LinearLayout linearLayout = this.f180512e;
        int measuredHeight = linearLayout.getMeasuredHeight();
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.hbp);
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundColor(linearLayout2.getContext().getColor(R.color.d));
            LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.t9o);
            linearLayout3.setOnTouchListener(new f0(viewInflate));
            linearLayout3.setOnClickListener(new g0(k0Var, this.f180513f, this.f180514g, this.f180515h));
        }
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.co6);
        if (weImageView != null) {
            weImageView.setVisibility(0);
            weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.d));
            ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            width = linearLayout.getWidth();
            linearLayout.getHeight();
            ((LinearLayout.LayoutParams) layoutParams).leftMargin = ((int) (width * 1.5d)) + lk.a(linearLayout.getContext(), 7);
        } else {
            width = 0;
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int iB = is4.a.b(linearLayout.getContext(), 10);
        d5 d5Var4 = k0Var.f180542g;
        if (d5Var4 != null) {
            d5Var4.showAtLocation(linearLayout, 0, (iArr[0] - ((int) (width * 1.5d))) - iB, (iArr[1] + measuredHeight) - iB);
        }
        a aVar = k0Var.f180540e;
        if (aVar != null) {
            aVar.b(new WeakReference(k0Var.f180543h));
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/otherway/OpenWayAdLineItemConvert$onBindViewHolder$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
