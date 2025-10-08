package hs3;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import bv3.b0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBSclView;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import gl.m;
import it3.h;
import it3.p;
import java.util.List;
import js3.z;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pk0.f0;
import wk5.n0;

/* loaded from: classes4.dex */
public class a extends a2 implements View.OnAttachStateChangeListener {

    /* renamed from: s, reason: collision with root package name */
    public AdLandingMBSclView f264703s;

    /* renamed from: t, reason: collision with root package name */
    public final z f264704t;

    /* renamed from: u, reason: collision with root package name */
    public f0 f264705u;

    /* renamed from: v, reason: collision with root package name */
    public h f264706v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f264707w;

    public a(Context context, z zVar, ViewGroup viewGroup) {
        super(context, zVar, viewGroup);
        this.f264707w = true;
        this.f264704t = zVar;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean A(JSONArray jSONArray) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        try {
            z zVar = this.f264704t;
            if (zVar != null) {
                Context context = this.f155306d;
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    JSONObject jSONObject = new JSONObject();
                    if (!B(jSONObject)) {
                        m2.s("AdLandingMBComponent", "magic brush component doesn't allow to report 13387", null);
                        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
                        return false;
                    }
                    List<JSONObject> listA = p.a(activity, zVar.f315124d);
                    if (b0.b(listA)) {
                        m2.e("AdLandingMBComponent", "there is no children in magic brush !!", null);
                        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
                        return false;
                    }
                    for (JSONObject jSONObject2 : listA) {
                        if (jSONObject2.has("cid")) {
                            if (!jSONObject2.has(m.COL_EXPOSURECOUNT)) {
                                jSONObject2.put(m.COL_EXPOSURECOUNT, p());
                            }
                            if (!jSONObject2.has("stayTime")) {
                                jSONObject2.put("stayTime", u());
                            }
                            jSONArray.put(jSONObject2);
                        } else {
                            m2.s("AdLandingMBComponent", "there is one data without id, are you sure?", null);
                        }
                    }
                    jSONArray.put(jSONObject);
                    g0.INSTANCE.y(1997, 3);
                    SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
                    return true;
                }
            }
            m2.e("AdLandingMBComponent", "the mb info is null in setComponentKVReportData, or activity is null, are you sure?", null);
            g0.INSTANCE.y(1997, 4);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
            return false;
        } catch (Exception e16) {
            m2.e("AdLandingMBComponent", "there is a wrong in setComponentKVReportData, exception: " + e16.getMessage(), null);
            g0.INSTANCE.y(1997, 4);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        super.H();
        m2.j("AdLandingMBComponent", "viewWillAppear is called", null);
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        super.K();
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
    }

    public final void L() {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("bindMagicSclView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        z zVar = this.f264704t;
        if (zVar == null || TextUtils.isEmpty(zVar.F) || TextUtils.isEmpty(zVar.G)) {
            m2.e("AdLandingMBComponent", "the magic node info is null, or necessity is empty", null);
            SnsMethodCalculate.markEndTimeMs("bindMagicSclView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
            return;
        }
        if (this.f264703s != null && this.f264705u != null && this.f264707w && this.f264706v != null) {
            m2.j("AdLandingMBComponent", "rebind scl view again", null);
            this.f264707w = false;
            this.f264703s.a(this.f264705u);
            h hVar = this.f264706v;
            String data = zVar.G;
            String str = zVar.F;
            hVar.getClass();
            SnsMethodCalculate.markStartTimeMs("sendDataChangeEvent", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
            o.g(data, "data");
            f0 f0Var2 = hVar.A;
            if (f0Var2 != null) {
                if (str == null || n0.K(str)) {
                    f0Var2.a(data, null);
                } else {
                    f0.b(f0Var2, data, str, null, 4, null);
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                m2.s("SnsAdMB", "the frameSetRoot is null, please create frame-set-root and bound it by one frame-set", null);
            }
            SnsMethodCalculate.markEndTimeMs("sendDataChangeEvent", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdBiz");
        }
        SnsMethodCalculate.markEndTimeMs("bindMagicSclView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void f() {
        SnsMethodCalculate.markStartTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        z zVar = this.f264704t;
        if (zVar != null && zVar.H == 1) {
            zVar.f315130m = this.f155315p;
            zVar.f315131n = this.f155316q;
        }
        super.f();
        SnsMethodCalculate.markEndTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0191  */
    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 554
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hs3.a.g():void");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        SnsMethodCalculate.markStartTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        L();
        SnsMethodCalculate.markEndTimeMs("onViewAttachedToWindow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        SnsMethodCalculate.markStartTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        this.f264707w = view == this.f264703s;
        SnsMethodCalculate.markEndTimeMs("onViewDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.mb.AdLandingMBComponent");
        return R.layout.cpr;
    }
}
