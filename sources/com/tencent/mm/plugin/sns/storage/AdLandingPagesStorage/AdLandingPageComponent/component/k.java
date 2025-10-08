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
public class k extends a {

    /* renamed from: s, reason: collision with root package name */
    public ImageView f155560s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f155561t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f155562u;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f155563v;

    /* renamed from: w, reason: collision with root package name */
    public LinearLayout f155564w;

    /* renamed from: x, reason: collision with root package name */
    public int f155565x;

    public k(Context context, nx3.e eVar, ViewGroup viewGroup) {
        super(context, eVar, viewGroup);
    }

    public static /* synthetic */ nx3.e N(k kVar) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        nx3.e eVarO = kVar.O();
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        return eVarO;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
            return false;
        }
        try {
            SnsMethodCalculate.markStartTimeMs("getClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
            int i16 = this.f155565x;
            SnsMethodCalculate.markEndTimeMs("getClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
            jSONObject.put("clickCount", i16);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("AdLandingBorderedComp", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
            return false;
        }
    }

    public final nx3.e O() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        nx3.e eVar = (nx3.e) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        return eVar;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        if (O().I.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
            return;
        }
        View view = this.f155313n;
        this.f155560s = (ImageView) view.findViewById(R.id.i0a);
        this.f155561t = (ImageView) view.findViewById(R.id.m38);
        this.f155562u = (TextView) view.findViewById(R.id.f40666cu2);
        this.f155564w = (LinearLayout) view.findViewById(R.id.cg7);
        this.f155563v = (LinearLayout) view.findViewById(R.id.hd_);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        this.f155562u.setText((CharSequence) O().I.get(0));
        boolean z16 = O().f315132o;
        Context context = this.f155306d;
        if (z16) {
            this.f155560s.setImageDrawable(is4.a.i(context, R.drawable.f38911bt1));
            this.f155561t.setImageDrawable(is4.a.i(context, R.drawable.bre));
            this.f155562u.setTextColor(-16777216);
            this.f155563v.setBackgroundResource(R.drawable.f37558bs);
        } else {
            this.f155560s.setImageDrawable(is4.a.i(context, R.drawable.f38910bt0));
            this.f155561t.setImageDrawable(is4.a.i(context, R.drawable.brd));
            this.f155562u.setTextColor(-1);
            this.f155563v.setBackgroundResource(R.drawable.f37559bt);
        }
        this.f155563v.setPadding((int) O().f315128h, 0, (int) O().f315129i, 0);
        this.f155564w.setPadding(0, (int) O().f315126f, 0, (int) O().f315127g);
        L(this.f155563v);
        this.f155563v.setOnClickListener(new j(this));
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingContactComp");
        return R.layout.cpp;
    }
}
