package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class z6 extends a2 implements View.OnClickListener {

    /* renamed from: s, reason: collision with root package name */
    public TextView f156144s;

    /* renamed from: t, reason: collision with root package name */
    public WeImageView f156145t;

    /* renamed from: u, reason: collision with root package name */
    public int f156146u;

    /* renamed from: v, reason: collision with root package name */
    public final Context f156147v;

    public z6(Context context, nx3.l0 l0Var, ViewGroup viewGroup) {
        super(context, l0Var, viewGroup);
        this.f156146u = 0;
        this.f156147v = context;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
            return false;
        }
        try {
            jSONObject.put("clickCount", this.f156146u);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageShareComponent", "setComponentKVReportData exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        if (this.f155313n != null) {
            int iL = L(5);
            this.f155313n.setPadding(iL, iL, iL, iL);
            View view = this.f155313n;
            if (view instanceof LinearLayout) {
                ((LinearLayout) view).setGravity(16);
            }
            ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                nx3.d0 d0Var = this.f155307e;
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins((int) d0Var.f315128h, ((int) d0Var.f315126f) - iL, (int) d0Var.f315129i, ((int) d0Var.f315127g) - iL);
            }
            this.f155313n.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
    }

    public int L(int i16) {
        SnsMethodCalculate.markStartTimeMs("getRelativeSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        int iN = (int) mx3.z0.n(i16, 375);
        SnsMethodCalculate.markEndTimeMs("getRelativeSize", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        return iN;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        View view = this.f155313n;
        this.f156144s = (TextView) view.findViewById(R.id.or5);
        this.f156145t = (WeImageView) view.findViewById(R.id.h5n);
        this.f156144s.setTextSize(0, L(14));
        ViewGroup.LayoutParams layoutParams = this.f156144s.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = L(2);
            this.f156144s.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = this.f156145t.getLayoutParams();
        layoutParams2.width = L(18);
        layoutParams2.height = L(18);
        this.f156145t.setLayoutParams(layoutParams2);
        view.setOnClickListener(this);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        nx3.l0 l0Var = (nx3.l0) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        this.f156144s.setText(l0Var.F);
        if (!TextUtils.isEmpty(l0Var.G)) {
            try {
                int color = Color.parseColor(l0Var.G);
                this.f156144s.setTextColor(color);
                this.f156145t.setIconColor(color);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageShareComponent", "parseColor exp=" + e16.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageShareComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f156146u++;
        Context context = this.f156147v;
        if (context instanceof SnsAdNativeLandingPagesUI) {
            ((SnsAdNativeLandingPagesUI) context).U7();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingPageShareComponent", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageShareComponent");
        return R.layout.cpw;
    }
}
