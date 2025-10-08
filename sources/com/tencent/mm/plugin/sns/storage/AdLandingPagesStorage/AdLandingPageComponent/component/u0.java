package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class u0 extends a {

    /* renamed from: s, reason: collision with root package name */
    public final nx3.m f155782s;

    /* renamed from: t, reason: collision with root package name */
    public View f155783t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f155784u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f155785v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f155786w;

    /* renamed from: x, reason: collision with root package name */
    public LinearLayout f155787x;

    /* renamed from: y, reason: collision with root package name */
    public LinearLayout f155788y;

    /* renamed from: z, reason: collision with root package name */
    public int f155789z;

    public u0(Context context, nx3.m mVar, ViewGroup viewGroup) {
        super(context, mVar, viewGroup);
        this.f155782s = mVar;
    }

    public static /* synthetic */ nx3.m N(u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        nx3.m mVar = u0Var.f155782s;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        return mVar;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
            return false;
        }
        try {
            SnsMethodCalculate.markStartTimeMs("getClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
            int i16 = this.f155789z;
            SnsMethodCalculate.markEndTimeMs("getClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
            jSONObject.put("clickCount", i16);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("AdLandingBorderedComp", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        View view = this.f155313n;
        this.f155784u = (ImageView) view.findViewById(R.id.i0a);
        this.f155785v = (ImageView) view.findViewById(R.id.m38);
        this.f155786w = (TextView) view.findViewById(R.id.f40666cu2);
        this.f155787x = (LinearLayout) view.findViewById(R.id.hd_);
        this.f155788y = (LinearLayout) view.findViewById(R.id.cg7);
        this.f155783t = this.f155787x;
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        TextView textView = this.f155786w;
        nx3.m mVar = this.f155782s;
        textView.setText(mVar.I.f315168d);
        boolean z16 = mVar.f315132o;
        Context context = this.f155306d;
        if (z16) {
            this.f155784u.setImageDrawable(is4.a.i(context, R.drawable.f38676br2));
            this.f155785v.setImageDrawable(is4.a.i(context, R.drawable.bre));
            this.f155786w.setTextColor(-16777216);
            this.f155787x.setBackgroundResource(R.drawable.f37558bs);
        } else {
            this.f155784u.setImageDrawable(is4.a.i(context, R.drawable.f38675br1));
            this.f155785v.setImageDrawable(is4.a.i(context, R.drawable.brd));
            this.f155786w.setTextColor(-1);
            this.f155787x.setBackgroundResource(R.drawable.f37559bt);
        }
        this.f155787x.setPadding((int) mVar.f315128h, 0, (int) mVar.f315129i, 0);
        this.f155788y.setPadding(0, (int) mVar.f315126f, 0, (int) mVar.f315127g);
        L(this.f155787x);
        t0 t0Var = new t0(this);
        SnsMethodCalculate.markStartTimeMs("setOnclickLsn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        View view = this.f155783t;
        if (view != null) {
            view.setOnClickListener(t0Var);
        }
        SnsMethodCalculate.markEndTimeMs("setOnclickLsn", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingLbsComp");
        return R.layout.cpp;
    }
}
