package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class i8 extends a2 {
    public boolean A;
    public boolean B;
    public final com.tencent.mm.sdk.platformtools.q3 C;
    public final wx3.c0 D;
    public boolean E;

    /* renamed from: s, reason: collision with root package name */
    public SphereImageView f155525s;

    /* renamed from: t, reason: collision with root package name */
    public ProgressBar f155526t;

    /* renamed from: u, reason: collision with root package name */
    public View f155527u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f155528v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f155529w;

    /* renamed from: x, reason: collision with root package name */
    public wx3.v f155530x;

    /* renamed from: y, reason: collision with root package name */
    public final Context f155531y;

    /* renamed from: z, reason: collision with root package name */
    public int f155532z;

    public i8(Context context, nx3.y yVar, ViewGroup viewGroup) {
        super(context, yVar, viewGroup);
        this.f155529w = true;
        this.A = false;
        this.B = false;
        this.C = new c8(this, Looper.getMainLooper());
        this.D = new h8(this);
        this.E = true;
        this.f155531y = context;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        if (!super.B(jSONObject)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "setComponentKVReportData super failed", null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            return false;
        }
        try {
            jSONObject.put("panCount", this.f155532z);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "setComponentKVReportData json=" + jSONObject.toString(), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "setComponentKVReportData exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins((int) L().f315128h, (int) L().f315126f, (int) L().f315129i, (int) L().f315127g);
            this.f155313n.setLayoutParams(marginLayoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        super.H();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "viewWillAppear, isFirstApper=" + this.E, null);
        if (this.E) {
            this.E = false;
        } else {
            this.f155525s.setSensorEnabled(true);
            if (!this.B) {
                N("com.tencent.mm.adlanding.sphereimage.next_page_view_alpha_half");
                this.B = true;
            }
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.C;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessageDelayed(1, 3000L);
        }
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        super.I();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "viewWillDestroy, disable sensor", null);
        this.f155525s.setSensorEnabled(false);
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        super.K();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "viewWillDisappear, disable sensor", null);
        this.f155525s.setSensorEnabled(false);
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
    }

    public nx3.y L() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        nx3.y yVar = (nx3.y) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        return yVar;
    }

    public void N(String str) {
        SnsMethodCalculate.markStartTimeMs("notifyNextPageBtnStateChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        SnsMethodCalculate.markStartTimeMs("isFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        SnsMethodCalculate.markEndTimeMs("isFullScreen", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        SnsMethodCalculate.markStartTimeMs("sendLocalBroadcast", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        u4.d.a(this.f155531y).c(new Intent(str));
        SnsMethodCalculate.markEndTimeMs("sendLocalBroadcast", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        SnsMethodCalculate.markEndTimeMs("notifyNextPageBtnStateChange", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        this.f155525s = (SphereImageView) this.f155313n.findViewById(R.id.ney);
        this.f155526t = (ProgressBar) this.f155313n.findViewById(R.id.lc6);
        this.f155527u = this.f155313n.findViewById(R.id.o_j);
        this.f155528v = (ImageView) this.f155313n.findViewById(R.id.f42243jc5);
        this.f155525s.setEventListener(this.D);
        this.f155525s.i(2.0f, 30.0f, -4.0f);
        this.f155525s.setTouchSensitivity(0.35f);
        this.f155525s.setSensorEnabled(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "createView, hash=" + this.f155525s.hashCode(), null);
        this.f155525s.setTouchEnabled(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "disable touch init", null);
        wx3.v vVar = new wx3.v();
        this.f155530x = vVar;
        b8 b8Var = new b8(this);
        SnsMethodCalculate.markStartTimeMs("setOnLoadListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        vVar.f418037a = b8Var;
        SnsMethodCalculate.markEndTimeMs("setOnLoadListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.widget.SphereImageView.SphereImageLoader");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        int i16 = this.f155316q;
        int i17 = this.f155315p;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "fillItem exp=" + e16.toString(), null);
        }
        if (this.f155313n != null && this.f155525s != null && this.f155526t != null) {
            if (L() == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "fillItem, getInfo==null", null);
                SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
                return;
            }
            String str = L().sphereImageUrl;
            String str2 = L().G;
            float f16 = L().f315137t;
            float f17 = L().f315136s;
            L().getClass();
            this.A = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "fillItem\uff0c server.w=" + f17 + ", h=" + f16 + ", screen.w=" + i17 + ", h=" + i16, null);
            ViewGroup.LayoutParams layoutParams = this.f155525s.getLayoutParams();
            if (f16 == 0.0f || f17 == 0.0f) {
                layoutParams.width = i17;
                layoutParams.height = i16;
                this.A = true;
            } else {
                float f18 = (i17 - ((int) L().f315128h)) - ((int) L().f315129i);
                if (f17 >= f18) {
                    f17 = f18;
                }
                float f19 = (L().f315137t * f17) / L().f315136s;
                int i18 = (int) f17;
                layoutParams.width = i18;
                int i19 = (int) f19;
                layoutParams.height = i19;
                if (i18 >= i17 && i19 >= i16) {
                    this.A = true;
                }
            }
            this.f155525s.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.f155528v.getLayoutParams();
            layoutParams2.width = layoutParams.width;
            layoutParams2.height = layoutParams.height;
            this.f155528v.setLayoutParams(layoutParams2);
            if (str2 != null && str2.length() > 0) {
                try {
                    this.f155313n.setBackgroundColor(Color.parseColor(str2));
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "parseColor exp:" + e17.toString(), null);
                }
            }
            if (TextUtils.isEmpty(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "fillItem, imageUrl is empty", null);
                SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "fillItem, loadImage isFullScreen=" + this.A, null);
            this.f155530x.e(str, layoutParams.width, layoutParams.height, "scene_ad_landing");
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.SphereImageView.AdLandingPageSphereImageComponent", "fillItem, view==null", null);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageSphereImageComponent");
        return R.layout.cpz;
    }
}
