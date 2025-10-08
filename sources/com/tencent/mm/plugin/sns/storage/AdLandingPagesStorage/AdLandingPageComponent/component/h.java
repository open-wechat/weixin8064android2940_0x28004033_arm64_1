package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class h extends a2 {

    /* renamed from: s */
    public final int f155486s;

    /* renamed from: t */
    public RecyclerView f155487t;

    /* renamed from: u */
    public Map f155488u;

    /* renamed from: v */
    public LinearLayoutManager f155489v;

    /* renamed from: w */
    public Set f155490w;

    public h(Context context, nx3.v vVar, ViewGroup viewGroup) {
        super(context, vVar, viewGroup);
        this.f155486s = is4.a.b(context, 12);
        this.f155488u = new HashMap();
        this.f155490w = new HashSet();
    }

    public static void L(h hVar) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        hVar.getClass();
        SnsMethodCalculate.markStartTimeMs("updateChildrenExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        SnsMethodCalculate.markStartTimeMs("notifyChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        LinearLayoutManager linearLayoutManager = hVar.f155489v;
        if (linearLayoutManager != null) {
            hVar.O(linearLayoutManager.w(), hVar.f155489v.y());
        }
        SnsMethodCalculate.markEndTimeMs("notifyChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        int iW = hVar.f155489v.w();
        int iY = hVar.f155489v.y();
        for (Map.Entry entry : ((HashMap) hVar.f155488u).entrySet()) {
            if (((Integer) entry.getKey()).intValue() < iW || ((Integer) entry.getKey()).intValue() > iY) {
                ((c) entry.getValue()).a();
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateChildrenExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean A(JSONArray jSONArray) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        if (jSONArray == null) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        if (B(jSONObject)) {
            jSONArray.put(jSONObject);
        }
        try {
            Map map = this.f155488u;
            Set set = this.f155490w;
            this.f155490w = new HashSet();
            this.f155488u = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                nx3.d0 d0Var = (nx3.d0) N().F.get(((Integer) entry.getKey()).intValue());
                if (!d0Var.f315141x && (d0Var instanceof nx3.x)) {
                    nx3.x xVar = (nx3.x) d0Var;
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("cid", ((nx3.d0) N().F.get(((Integer) entry.getKey()).intValue())).f315124d);
                    jSONObject2.put(gl.m.COL_EXPOSURECOUNT, ((c) entry.getValue()).f155370a);
                    jSONObject2.put("stayTime", ((c) entry.getValue()).f155371b);
                    if (set.contains(entry.getKey())) {
                        String strA = com.tencent.mm.sdk.platformtools.z2.a(xVar.imgeUrl);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("urlMd5", strA);
                        jSONObject3.put("needDownload", 1);
                        jSONObject2.put("imgUrlInfo", jSONObject3);
                    }
                    jSONArray.put(jSONObject2);
                }
            }
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
            return true;
        } catch (JSONException e16) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingCarouselComp", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        super.H();
        SnsMethodCalculate.markStartTimeMs("notifyChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        LinearLayoutManager linearLayoutManager = this.f155489v;
        if (linearLayoutManager != null) {
            O(linearLayoutManager.w(), this.f155489v.y());
        }
        SnsMethodCalculate.markEndTimeMs("notifyChildrenAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        super.K();
        SnsMethodCalculate.markStartTimeMs("notifyChildrenDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        LinearLayoutManager linearLayoutManager = this.f155489v;
        if (linearLayoutManager != null) {
            int iY = this.f155489v.y();
            for (int iW = linearLayoutManager.w(); iW <= iY; iW++) {
                c cVar = (c) ((HashMap) this.f155488u).get(Integer.valueOf(iW));
                if (cVar != null) {
                    cVar.a();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyChildrenDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
    }

    public final nx3.v N() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        nx3.v vVar = (nx3.v) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        return vVar;
    }

    public final void O(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("startItmesExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        while (i16 <= i17) {
            c cVar = (c) this.f155488u.get(Integer.valueOf(i16));
            if (cVar == null) {
                cVar = new c(this, null);
                this.f155488u.put(Integer.valueOf(i16), cVar);
            }
            SnsMethodCalculate.markStartTimeMs("beginExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$ExposureInfo");
            if (cVar.f155373d) {
                SnsMethodCalculate.markEndTimeMs("beginExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$ExposureInfo");
            } else {
                cVar.f155373d = true;
                cVar.f155372c = System.currentTimeMillis();
                cVar.f155370a++;
                SnsMethodCalculate.markEndTimeMs("beginExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp$ExposureInfo");
            }
            i16++;
        }
        SnsMethodCalculate.markEndTimeMs("startItmesExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        RecyclerView recyclerView = (RecyclerView) this.f155313n.findViewById(R.id.lq8);
        this.f155487t = recyclerView;
        recyclerView.setBackgroundColor(N().G);
        Iterator it = N().F.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            nx3.d0 d0Var = (nx3.d0) it.next();
            if (d0Var instanceof nx3.x) {
                int i17 = ((int) (d0Var.f315127g + d0Var.f315126f + ((nx3.x) d0Var).f315137t)) + (this.f155486s << 1);
                if (i16 <= i17) {
                    i16 = i17;
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = this.f155487t.getLayoutParams();
        layoutParams.height = i16;
        this.f155487t.setLayoutParams(layoutParams);
        this.f155487t.setAdapter(new e(this, null));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f155306d);
        this.f155489v = linearLayoutManager;
        linearLayoutManager.Q(0);
        this.f155487t.setLayoutManager(this.f155489v);
        RecyclerView recyclerView2 = this.f155487t;
        recyclerView2.f(new g(this, recyclerView2, this.f155489v));
        this.f155487t.setNestedScrollingEnabled(false);
        this.f155487t.setHasFixedSize(true);
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingCarouselComp");
        return R.layout.cpf;
    }
}
