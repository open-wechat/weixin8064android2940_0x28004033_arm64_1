package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class h4 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 {
    public FrameLayout A;
    public LinearLayout B;
    public TextView C;
    public int D;
    public Bitmap E;
    public final ViewOutlineProvider F;
    public final Map G;
    public boolean H;
    public final Handler I;

    /* renamed from: s, reason: collision with root package name */
    public TextView f153110s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f153111t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f153112u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f153113v;

    /* renamed from: w, reason: collision with root package name */
    public ImageView f153114w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f153115x;

    /* renamed from: y, reason: collision with root package name */
    public ImageView f153116y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f153117z;

    public h4(Context context, js3.f0 f0Var, ViewGroup viewGroup) {
        super(context, f0Var, viewGroup);
        this.D = 1;
        this.F = new d4(this);
        this.G = new HashMap();
        this.H = true;
        this.I = new g4(this);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingSocialCardComponent", "hash=" + hashCode() + ", info=" + f0Var.toString(), null);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        if (!super.B(jSONObject)) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            return false;
        }
        try {
            jSONObject.put("uiType", this.D);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            return true;
        } catch (Exception unused) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins((int) L().f315128h, (int) L().f315126f, (int) L().f315129i, (int) L().f315127g);
            this.f155313n.setLayoutParams(marginLayoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        super.K();
        this.I.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
    }

    public final js3.f0 L() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        js3.f0 f0Var = (js3.f0) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        return f0Var;
    }

    public final void N(String str, ImageView imageView) {
        SnsMethodCalculate.markStartTimeMs("loadAvatarByUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingSocialCardComponent", "loadAvatarByUserName start, userName=" + str, null);
        imageView.setImageBitmap(this.E);
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("loadAvatarByUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            return;
        }
        imageView.setTag(str);
        ((rd5.t0) rd5.t0.f344539d).g(new f4(this, str, imageView));
        SnsMethodCalculate.markEndTimeMs("loadAvatarByUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
    }

    public void O() {
        SnsMethodCalculate.markStartTimeMs("updateDyncContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingSocialCardComponent", "updateDyncContent", null);
        js3.f0 f0VarL = L();
        if (f0VarL == null) {
            SnsMethodCalculate.markEndTimeMs("updateDyncContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            return;
        }
        this.f153110s.setText(f0VarL.F);
        this.f153111t.setText(f0VarL.G);
        this.f153112u.setText(f0VarL.H);
        this.f153113v.setText(f0VarL.I);
        this.f153117z.setText(f0VarL.f283957J);
        this.D = 1;
        ((rd5.t0) rd5.t0.f344539d).g(new c4(this, f0VarL));
        SnsMethodCalculate.markEndTimeMs("updateDyncContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        this.f153110s = (TextView) this.f155313n.findViewById(R.id.ocz);
        this.f153111t = (TextView) this.f155313n.findViewById(R.id.ocv);
        this.f153112u = (TextView) this.f155313n.findViewById(R.id.od9);
        this.f153113v = (TextView) this.f155313n.findViewById(R.id.f40666cu2);
        this.f153114w = (ImageView) this.f155313n.findViewById(R.id.agc);
        this.f153115x = (ImageView) this.f155313n.findViewById(R.id.a_e);
        ImageView imageView = (ImageView) this.f155313n.findViewById(R.id.mkt);
        this.f153116y = imageView;
        imageView.setOutlineProvider(this.F);
        this.f153116y.setClipToOutline(true);
        this.f153117z = (TextView) this.f155313n.findViewById(R.id.a9y);
        this.A = (FrameLayout) this.f155313n.findViewById(R.id.f43362nq0);
        this.B = (LinearLayout) this.f155313n.findViewById(R.id.gea);
        this.C = (TextView) this.f155313n.findViewById(R.id.au6);
        SnsMethodCalculate.markStartTimeMs("initDefaultAvatar", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        try {
            this.E = com.tencent.mm.sdk.platformtools.x.o0(com.tencent.mm.sdk.platformtools.j.c(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null)), false, r4.getWidth());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingSocialCardComponent", "initDefaultAvatar exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("initDefaultAvatar", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        if (this.f155313n == null) {
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            return;
        }
        js3.f0 f0VarL = L();
        if (f0VarL == null) {
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            return;
        }
        bv3.z.h(f0VarL.avatarBackgroundImg, this.f153115x);
        String selfUserName = AdLandingPagesProxy.getInstance().getSelfUserName();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingSocialCardComponent", "fillItem, selfUserName=" + selfUserName, null);
        N(selfUserName, this.f153116y);
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
        return R.layout.cpy;
    }
}
