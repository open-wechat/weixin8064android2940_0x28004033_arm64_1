package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdBonusSlideEvent;
import com.tencent.mm.autogen.events.SnsAdVideoBonusSceneEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sa;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.uu;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class s0 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 {
    public int A;
    public int B;
    public int C;
    public final int D;
    public boolean E;
    public boolean F;

    /* renamed from: s, reason: collision with root package name */
    public final js3.l f153209s;

    /* renamed from: t, reason: collision with root package name */
    public IListener f153210t;

    /* renamed from: u, reason: collision with root package name */
    public IListener f153211u;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f153212v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f153213w;

    /* renamed from: x, reason: collision with root package name */
    public ViewGroup f153214x;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 f153215y;

    /* renamed from: z, reason: collision with root package name */
    public BroadcastReceiver f153216z;

    public s0(Context context, js3.l lVar, ViewGroup viewGroup, int i16) {
        super(context, lVar, viewGroup);
        this.F = true;
        this.f153209s = lVar;
        this.A = 0;
        this.B = 0;
        this.D = i16;
        this.E = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void L(com.tencent.mm.plugin.sns.ad.landingpage.component.comp.s0 r5, com.tencent.mm.autogen.events.SnsAdVideoBonusSceneEvent r6) {
        /*
            java.lang.String r6 = "access$300"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r0)
            r5.getClass()
            java.lang.String r1 = "onAutoJumpEventCall"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r0)
            js3.l r2 = r5.f153209s
            if (r2 == 0) goto L40
            int r2 = r2.G
            if (r2 <= 0) goto L40
            java.lang.String r2 = "hasClicked"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r0)
            int r3 = r5.A
            r4 = 1
            if (r3 > 0) goto L2d
            int r3 = r5.B
            if (r3 > 0) goto L2d
            int r3 = r5.C
            if (r3 <= 0) goto L2b
            goto L2d
        L2b:
            r3 = 0
            goto L2e
        L2d:
            r3 = r4
        L2e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r0)
            if (r3 == 0) goto L34
            goto L40
        L34:
            int r2 = r5.B
            int r2 = r2 + r4
            r5.B = r2
            r5.N(r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r0)
            goto L43
        L40:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r0)
        L43:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.s0.L(com.tencent.mm.plugin.sns.ad.landingpage.component.comp.s0, com.tencent.mm.autogen.events.SnsAdVideoBonusSceneEvent):void");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public boolean A(JSONArray jSONArray) {
        SnsMethodCalculate.markStartTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        if (jSONArray == null) {
            SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (B(jSONObject)) {
                jSONObject.put("clickCount", this.A);
                jSONObject.put("autoJumpCount", this.B);
                jSONObject.put("swipeJumpCount", this.C);
                jSONArray.put(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 z2Var = this.f153215y;
                if (z2Var != null && z2Var.B(jSONObject2)) {
                    jSONArray.put(jSONObject2);
                }
                SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                return true;
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("setComponentKVReportData", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        return false;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        try {
            super.H();
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 z2Var = this.f153215y;
            if (z2Var != null) {
                z2Var.H();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        try {
            super.I();
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 z2Var = this.f153215y;
            if (z2Var != null) {
                z2Var.I();
            }
            SnsMethodCalculate.markStartTimeMs("unregisterVideoProgressBarReceiver", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            if (this.f153216z != null) {
                u4.d.a(this.f155306d).d(this.f153216z);
                this.f153216z = null;
            }
            SnsMethodCalculate.markEndTimeMs("unregisterVideoProgressBarReceiver", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            IListener iListener = this.f153210t;
            if (iListener != null) {
                iListener.dead();
                this.f153210t = null;
            }
            IListener iListener2 = this.f153211u;
            if (iListener2 != null) {
                iListener2.dead();
                this.f153211u = null;
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        try {
            super.K();
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 z2Var = this.f153215y;
            if (z2Var != null) {
                z2Var.K();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
    }

    public final void N(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("dispatchClickEventToButtonComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 z2Var = this.f153215y;
        if (z2Var != null && z2Var.U() != null) {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 z2Var2 = this.f153215y;
            z2Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("setAutoJump", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            z2Var2.f156139x = z16;
            SnsMethodCalculate.markEndTimeMs("setAutoJump", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
            this.f153215y.U().performClick();
        }
        SnsMethodCalculate.markEndTimeMs("dispatchClickEventToButtonComp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
    }

    public final void O() {
        nx3.u uVar;
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        View view = this.f155313n;
        if (view != null) {
            this.f153212v = (ViewGroup) view.findViewById(R.id.n3m);
            this.f153213w = (TextView) this.f155313n.findViewById(R.id.n3n);
            this.f153214x = (ViewGroup) this.f155313n.findViewById(R.id.n3l);
        }
        js3.l lVar = this.f153209s;
        if (lVar != null && (uVar = lVar.I) != null) {
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2 a2VarA = sa.a(this.f155306d, uVar, this.f153214x, 0);
            if (a2VarA instanceof com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2) {
                com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 z2Var = (com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2) a2VarA;
                this.f153215y = z2Var;
                SnsMethodCalculate.markStartTimeMs("setInFloatJumpComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
                z2Var.f156140y = true;
                SnsMethodCalculate.markEndTimeMs("setInFloatJumpComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent");
                this.f153214x.removeAllViews();
                this.f153214x.addView(a2VarA.v());
            }
        }
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
    }

    public final void P() {
        SnsMethodCalculate.markStartTimeMs("registerVideoProgressBarReceiver", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        if (this.f153216z == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.tencent.mm.adlanding.video_progressbar_change");
            this.f153216z = new r0(this, null);
            u4.d.a(this.f155306d).b(this.f153216z, intentFilter);
        }
        SnsMethodCalculate.markEndTimeMs("registerVideoProgressBarReceiver", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        try {
            P();
            SnsMethodCalculate.markStartTimeMs("ensureAutoJumpEventListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            if (this.f153210t == null) {
                final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                IListener<SnsAdVideoBonusSceneEvent> iListener = new IListener<SnsAdVideoBonusSceneEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$2
                    {
                        this.__eventId = 1309014301;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$2");
                        SnsAdVideoBonusSceneEvent snsAdVideoBonusSceneEvent = (SnsAdVideoBonusSceneEvent) iEvent;
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$2");
                        try {
                            s0.L(this.f153001d, snsAdVideoBonusSceneEvent);
                        } catch (Throwable unused) {
                            com.tencent.mm.sdk.platformtools.m2.s("SnsAd.FloatJumpComp", "onEventCall called has wrong!", null);
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$2");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$2");
                        return true;
                    }
                };
                this.f153210t = iListener;
                iListener.alive();
            }
            SnsMethodCalculate.markEndTimeMs("ensureAutoJumpEventListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            SnsMethodCalculate.markStartTimeMs("ensureSlideEventListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            if (this.f153211u == null) {
                final com.tencent.mm.app.b0 b0Var2 = com.tencent.mm.app.b0.f50648d;
                IListener<SnsAdBonusSlideEvent> iListener2 = new IListener<SnsAdBonusSlideEvent>(b0Var2) { // from class: com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$3
                    {
                        this.__eventId = 100492765;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$3");
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$3");
                        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                        s0 s0Var = this.f153002d;
                        s0Var.getClass();
                        SnsMethodCalculate.markStartTimeMs("onSlideEventCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                        uu uuVar = ((SnsAdBonusSlideEvent) iEvent).f52128g;
                        int i16 = uuVar.f214296a;
                        if (uuVar.f214297b == 0) {
                            s0Var.E = true;
                        }
                        s0Var.f153212v.setTranslationY(-i16);
                        if (Math.abs(i16) >= s0Var.D && s0Var.E) {
                            s0Var.E = false;
                            s0Var.C++;
                            s0Var.N(false);
                        }
                        SnsMethodCalculate.markEndTimeMs("onSlideEventCall", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$3");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp$3");
                        return false;
                    }
                };
                this.f153211u = iListener2;
                iListener2.alive();
            }
            SnsMethodCalculate.markEndTimeMs("ensureSlideEventListener", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            O();
            SnsMethodCalculate.markStartTimeMs("initViewAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            ViewGroup viewGroup = this.f153212v;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(new q0(this));
            }
            SnsMethodCalculate.markEndTimeMs("initViewAction", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        js3.l lVar;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        try {
            super.j();
            SnsMethodCalculate.markStartTimeMs("fillTitleContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
            TextView textView = this.f153213w;
            if (textView != null && (lVar = this.f153209s) != null) {
                textView.setText(lVar.F);
                if (TextUtils.isEmpty(lVar.F)) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                }
            }
            SnsMethodCalculate.markEndTimeMs("fillTitleContent", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public int t() {
        SnsMethodCalculate.markStartTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        SnsMethodCalculate.markEndTimeMs("getLayout", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        return R.layout.cpi;
    }

    public s0(Context context, js3.l lVar, ViewGroup viewGroup) {
        this(context, lVar, viewGroup, -1);
        SnsMethodCalculate.markStartTimeMs("computeSlideSlop", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        int i16 = lVar != null ? lVar.H : 0;
        int iB = is4.a.b(context, i16 <= 0 ? 130 : i16);
        SnsMethodCalculate.markEndTimeMs("computeSlideSlop", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingFloatJumpComp");
        this.D = iB;
    }
}
