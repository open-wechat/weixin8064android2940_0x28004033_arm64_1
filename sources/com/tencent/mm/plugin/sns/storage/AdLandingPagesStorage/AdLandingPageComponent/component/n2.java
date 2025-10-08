package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class n2 extends a2 {

    /* renamed from: s, reason: collision with root package name */
    public ImageView f155632s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f155633t;

    /* renamed from: u, reason: collision with root package name */
    public AnimatorSet f155634u;

    /* renamed from: v, reason: collision with root package name */
    public int f155635v;

    /* renamed from: w, reason: collision with root package name */
    public final int f155636w;

    public n2(Context context, nx3.t tVar, ViewGroup viewGroup) {
        super(context, tVar, viewGroup);
        this.f155635v = 0;
        tVar.f315131n = 2.1474836E9f;
        this.f155636w = is4.a.b(context, 130);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean B(JSONObject jSONObject) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        if (!super.B(jSONObject)) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPageBottomSwipeComponet", "setComponentKVReportData super failed", null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
            return false;
        }
        try {
            jSONObject.put("jumpCount", this.f155635v);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageBottomSwipeComponet", "setComponentKVReportData json=" + jSONObject.toString(), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPageBottomSwipeComponet", "setComponentKVReportData exp=" + e16.toString(), null);
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
            return false;
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins((int) N().f315128h, (int) N().f315126f, (int) N().f315129i, (int) N().f315127g);
            this.f155313n.setLayoutParams(marginLayoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        super.I();
        this.f155634u.removeAllListeners();
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
    }

    public void L() {
        SnsMethodCalculate.markStartTimeMs("doJump", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        this.f155635v++;
        Context context = this.f155306d;
        if (context instanceof SnsAdNativeLandingPagesUI) {
            try {
                int i16 = N().H;
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPageBottomSwipeComponet", "doJump, swipCount=" + this.f155635v + ", actionType=" + i16, null);
                if (i16 == 0) {
                    SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) context;
                    long jN = com.tencent.mm.plugin.sns.storage.r2.n(snsAdNativeLandingPagesUI.getIntent().getStringExtra("sns_landing_pages_share_sns_id"));
                    bv3.a0.a(this.f155306d, N().F, s(), snsAdNativeLandingPagesUI.getIntent().getIntExtra("sns_landig_pages_from_source", 0), jN, N().f315124d);
                    snsAdNativeLandingPagesUI.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPageBottomSwipeComponet", "doJump exp=" + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("doJump", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
    }

    public final nx3.t N() {
        SnsMethodCalculate.markStartTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        nx3.t tVar = (nx3.t) this.f155307e;
        SnsMethodCalculate.markEndTimeMs("getInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        return tVar;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        this.f155632s = (ImageView) this.f155313n.findViewById(R.id.nst);
        this.f155633t = (TextView) this.f155313n.findViewById(R.id.nsu);
        ImageView imageView = this.f155632s;
        SnsMethodCalculate.markStartTimeMs("initAnimator", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, -is4.a.b(this.f155306d, 12));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "alpha", 0.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, "alpha", 0.8f, 0.0f);
        objectAnimatorOfFloat3.setDuration(500L);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f155634u = animatorSet;
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        this.f155634u.play(objectAnimatorOfFloat3).after(objectAnimatorOfFloat);
        this.f155634u.addListener(new m2(this));
        this.f155634u.start();
        SnsMethodCalculate.markEndTimeMs("initAnimator", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        if (N().f315132o) {
            this.f155633t.setTextColor(Color.parseColor("#CC000000"));
            this.f155632s.setImageResource(R.drawable.bus);
        } else {
            this.f155633t.setTextColor(Color.parseColor("#CCFFFFFF"));
            this.f155632s.setImageResource(R.drawable.but);
        }
        this.f155313n.findViewById(R.id.f40423by4).setOnClickListener(new l2(this));
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        if (this.f155633t == null || this.f155632s == null || N() == null) {
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
            return;
        }
        if (!TextUtils.isEmpty(N().G)) {
            this.f155633t.setText(N().G);
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBottomSwipeComponet");
        return R.layout.cpb;
    }
}
