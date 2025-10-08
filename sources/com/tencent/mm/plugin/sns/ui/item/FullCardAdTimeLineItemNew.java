package com.tencent.mm.plugin.sns.ui.item;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdCardVideoEndView;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import iv3.d4;
import iv3.q1;
import kotlinx.coroutines.flow.g3;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class FullCardAdTimeLineItemNew extends BaseTimeLineItem implements n04.d, mt3.i0, androidx.lifecycle.x, x4 {
    public com.tencent.mm.plugin.sns.storage.n A;
    public q1 B;
    public rr3.z C;
    public d4 D;
    public final View.OnClickListener E;
    public boolean F;
    public final vu3.e G;
    public vz3.l H;

    /* renamed from: u, reason: collision with root package name */
    public a0 f159407u;

    /* renamed from: x, reason: collision with root package name */
    public SnsInfo f159410x;

    /* renamed from: y, reason: collision with root package name */
    public int f159411y;

    /* renamed from: z, reason: collision with root package name */
    public final vu3.f f159412z;

    /* renamed from: t, reason: collision with root package name */
    public final Handler f159406t = new Handler(Looper.getMainLooper());

    /* renamed from: v, reason: collision with root package name */
    public volatile boolean f159408v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f159409w = false;

    public FullCardAdTimeLineItemNew() {
        SnsMethodCalculate.markStartTimeMs("getFullCardAdWrapper", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        vu3.f fVar = new vu3.f();
        SnsMethodCalculate.markEndTimeMs("getFullCardAdWrapper", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        this.f159412z = fVar;
        this.E = new uz3.n(this);
        this.F = false;
        this.G = new uz3.q(this);
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    private void onUIDestroy() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "onUIDestroy, hash=" + hashCode(), null);
        vz3.l lVar = this.H;
        if (lVar != null) {
            lVar.c();
        }
        mv3.e eVar = this.f159412z.f386243h;
        if (eVar != null) {
            eVar.a();
        }
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    public boolean G() {
        l1 l1Var;
        mt3.a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        int i16 = this.f159407u.timeLineObject.ContentObj.f408747e;
        if (i16 != 5 && i16 != 15) {
            SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            return false;
        }
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "doPause, hash=" + hashCode(), null);
        d4 d4Var = this.D;
        if (d4Var != null && d4Var.n(this.f159410x)) {
            d4 d4Var2 = this.D;
            d4Var2.getClass();
            SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            m2.j(d4Var2.j(), "onPause", null);
            ((g3) d4Var2.O).i(Boolean.FALSE);
            SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
        }
        a0 a0Var = this.f159407u;
        if (a0Var != null) {
            vu3.d dVar = a0Var.H0;
            if (dVar.f386224o != null) {
                vu3.f fVar = this.f159412z;
                boolean z16 = dVar.T.f386203c;
                fVar.getClass();
                SnsMethodCalculate.markStartTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
                fVar.h(z16, false);
                SnsMethodCalculate.markEndTimeMs("pausePlay", "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper");
                SnsInfo snsInfo = this.f159410x;
                SnsMethodCalculate.markStartTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
                pp ppVar = this.f159344h;
                if (ppVar != null && (l1Var = ppVar.f160244b) != null && (a1Var = l1Var.f159688c) != null && snsInfo != null) {
                    a1Var.s(snsInfo.field_snsId);
                }
                SnsMethodCalculate.markEndTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
                SnsMethodCalculate.markStartTimeMs("dispatchVideoPause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
                vz3.l lVar = this.H;
                if (lVar != null) {
                    lVar.onVideoPause();
                }
                SnsMethodCalculate.markEndTimeMs("dispatchVideoPause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            }
        }
        this.f159408v = false;
        SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        return true;
    }

    public void H() {
        SnsMethodCalculate.markStartTimeMs("onEndViewShow", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markEndTimeMs("onEndViewShow", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    public vz3.l I() {
        SnsMethodCalculate.markStartTimeMs("onNewFullCardBusiness", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markEndTimeMs("onNewFullCardBusiness", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        return null;
    }

    public final void J() {
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsInfo snsInfo = this.f159410x;
        boolean z16 = snsInfo != null && (snsInfo.isBreakFrameAd() || this.f159410x.isAdIpInteractVideo() || this.f159410x.isSolidBreakFrameAd());
        a0 a0Var = this.f159407u;
        if (a0Var != null && a0Var.H0.f386224o != null && !this.f159408v) {
            vu3.d dVar = this.f159407u.H0;
            if (!dVar.T.f386202b && !z16) {
                dVar.f386224o.f158538i.setVisibility(0);
                this.f159407u.H0.f386224o.f158539j.setVisibility(8);
                this.f159407u.H0.f386224o.f158538i.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
                this.f159407u.H0.f386224o.f158538i.setContentDescription(this.f159342f.getString(R.string.hjf));
            }
        }
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    public boolean K(ADXml aDXml) {
        SnsMethodCalculate.markStartTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        boolean zN = vu3.f.n(aDXml);
        if (!this.F) {
            this.F = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1697, zN ? 4 : 3);
        }
        SnsMethodCalculate.markEndTimeMs("useOnlineVideoView", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        return zN;
    }

    @Override // mt3.i0
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "onAdRemoved, snsId=" + str + ", hash=" + hashCode(), null);
        vz3.l lVar = this.H;
        if (lVar != null) {
            lVar.j();
        }
        mv3.e eVar = this.f159412z.f386243h;
        if (eVar != null) {
            eVar.a();
        }
        rr3.z zVar = this.C;
        if (zVar != null) {
            zVar.f();
        }
        String strV = pw3.x0.V(this.f159410x);
        if (strV != null && !strV.equals(str)) {
            m2.e("MicroMsg.FullCardAdTimeLineItemNew", "onAdRemoved, curSnsId=" + strV + ", snsId=" + str, null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1612, 123);
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) throws JSONException {
        SnsAdCardVideoEndView snsAdCardVideoEndView;
        f9 f9Var;
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        int i17 = baseViewHolder.timeLineObject.ContentObj.f408747e;
        if (i17 == 5 || i17 == 15) {
            m2.j("MicroMsg.FullCardAdTimeLineItemNew", "play: hash=" + hashCode() + ", pos=" + i16 + ", isEndViewShow=" + this.f159409w + ", isPlayingSight=" + this.f159408v, null);
            n04.e0.d().k();
            n04.g.a().e(this);
            d4 d4Var = this.D;
            if (d4Var != null && d4Var.n(this.f159410x)) {
                d4 d4Var2 = this.D;
                d4Var2.getClass();
                SnsMethodCalculate.markStartTimeMs("onPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
                m2.j(d4Var2.j(), "onPlay", null);
                ((g3) d4Var2.O).i(Boolean.TRUE);
                SnsMethodCalculate.markEndTimeMs("onPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent");
            }
            if (!this.f159409w && (baseViewHolder instanceof a0)) {
                this.f159412z.l(((a0) baseViewHolder).H0.T.f386203c);
                vz3.l lVar = this.H;
                if (lVar != null) {
                    lVar.d();
                }
            }
            SnsMethodCalculate.markStartTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            a0 a0Var = this.f159407u;
            if (a0Var != null && (f9Var = a0Var.H0.f386224o) != null) {
                f9Var.f158538i.setVisibility(8);
                this.f159407u.H0.f386224o.f158539j.setVisibility(8);
            }
            SnsMethodCalculate.markEndTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            this.f159408v = true;
            if (baseViewHolder instanceof a0) {
                ((a0) baseViewHolder).H0.T.f386202b = false;
            }
            if (!this.f159409w && (snsAdCardVideoEndView = this.f159407u.H0.f386225p) != null && snsAdCardVideoEndView.getVisibility() == 0) {
                this.f159407u.H0.f386225p.c(true);
            }
            rr3.z zVar = this.C;
            if (zVar != null) {
                zVar.g();
            }
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    @Override // com.tencent.mm.plugin.sns.ui.x4
    public void d2() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        rr3.z zVar = this.C;
        if (zVar != null) {
            SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
            m2.j("RandomPickCardLogic", "onScrollIdle", null);
            zVar.f348861l.m();
            SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardLogic");
        }
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "onUIPause", null);
        G();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        View view;
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        a0 a0Var = this.f159407u;
        if (a0Var == null || (view = a0Var.H0.f386235z) == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, this.f159407u.H0.f386235z.getMeasuredWidth() + i16, this.f159407u.H0.f386235z.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        return rect;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(android.view.ViewStub r9, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r10) {
        /*
            r8 = this;
            java.lang.String r9 = "buildContent"
            java.lang.String r0 = "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r9, r0)
            java.lang.System.currentTimeMillis()
            r1 = r10
            com.tencent.mm.plugin.sns.ui.item.a0 r1 = (com.tencent.mm.plugin.sns.ui.item.a0) r1
            r8.f159407u = r1
            android.view.ViewStub r1 = com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.s(r10)
            r2 = 1
            if (r1 == 0) goto L2f
            android.view.ViewStub r1 = com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.s(r10)
            r3 = 2131499420(0x7f0c199c, float:1.862249E38)
            r1.setLayoutResource(r3)
            boolean r1 = r10.f159386q
            if (r1 != 0) goto L3f
            android.view.ViewStub r1 = com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.s(r10)
            android.view.View r1 = r1.inflate()
            r10.f159386q = r2
            goto L40
        L2f:
            boolean r1 = r10.f159386q
            if (r1 != 0) goto L3f
            android.view.View r1 = r10.f159370i
            r3 = 2131308294(0x7f092f06, float:1.823484E38)
            android.view.View r1 = r1.findViewById(r3)
            r10.f159386q = r2
            goto L40
        L3f:
            r1 = 0
        L40:
            com.tencent.mm.plugin.sns.ui.item.a0 r10 = r8.f159407u
            android.view.View r2 = r10.f159370i
            vu3.d r2 = vu3.f.g(r2)
            r10.H0 = r2
            com.tencent.mm.plugin.sns.ui.item.a0 r10 = r8.f159407u
            vu3.d r2 = r10.H0
            vu3.c r3 = r2.T
            boolean r4 = r8.f159340d
            r3.f386207g = r4
            r2.f386235z = r1
            r1 = 0
            r3.f386201a = r1
            android.view.View r3 = r10.f159397v0
            r2.f386233x = r3
            android.view.ViewGroup r3 = r10.f159401x0
            r2.f386234y = r3
            com.tencent.mm.plugin.sns.ui.f9 r2 = r2.f386224o
            r10.f159365f0 = r2
            java.lang.String r10 = "MicroMsg.FullCardAdTimeLineItemNew"
            android.app.Activity r2 = r8.f159342f
            int r10 = pw3.l0.u(r10, r2, r1, r4)
            r8.f159411y = r10
            vu3.f r10 = r8.f159412z
            vu3.e r1 = r8.G
            r10.getClass()
            java.lang.String r2 = "setWraperInterface"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.timeline.item.fullcard.FullCardAdWrapper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r10.f386245j = r1
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            vu3.f r10 = r8.f159412z
            com.tencent.mm.plugin.sns.ui.item.a0 r1 = r8.f159407u
            vu3.d r1 = r1.H0
            r10.f(r1)
            java.lang.String r10 = "onBuildSubItemContent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r10, r0)
            vz3.l r1 = r8.H
            if (r1 != 0) goto Lb1
            vz3.l r2 = r8.I()
            r8.H = r2
            if (r2 == 0) goto Lb1
            com.tencent.mm.plugin.sns.ui.pp r1 = r8.f159344h
            com.tencent.mm.plugin.sns.ui.l1 r1 = r1.f160244b
            mt3.a1 r4 = r1.f159688c
            android.app.Activity r3 = r8.f159342f
            com.tencent.mm.plugin.sns.ui.listener.i r5 = r1.f159709x
            com.tencent.mm.plugin.sns.ui.item.a0 r1 = r8.f159407u
            vu3.d r6 = r1.H0
            vu3.f r7 = r8.f159412z
            r2.f(r3, r4, r5, r6, r7)
        Lb1:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r10, r0)
            com.tencent.mm.plugin.sns.ui.item.a0 r10 = r8.f159407u
            vu3.d r10 = r10.H0
            vu3.c r10 = r10.T
            vz3.l r1 = r8.H
            r10.f386205e = r1
            com.tencent.mm.plugin.sns.ui.item.w r1 = new com.tencent.mm.plugin.sns.ui.item.w
            r1.<init>(r8)
            r10.f386206f = r1
            android.app.Activity r10 = r8.f159342f
            boolean r1 = r10 instanceof androidx.lifecycle.y
            if (r1 == 0) goto Ld4
            androidx.lifecycle.y r10 = (androidx.lifecycle.y) r10
            androidx.lifecycle.o r10 = r10.getLifecycle()
            r10.a(r8)
        Ld4:
            java.lang.System.currentTimeMillis()
            rd5.u0 r10 = rd5.t0.f344539d
            com.tencent.mm.plugin.sns.ui.item.x r1 = new com.tencent.mm.plugin.sns.ui.item.x
            r1.<init>(r8)
            rd5.t0 r10 = (rd5.t0) r10
            r10.g(r1)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r9, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew.i(android.view.ViewStub, com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder):void");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "pause", null);
        if (G()) {
            J();
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0432  */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [int] */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r42, int r43, com.tencent.mm.plugin.sns.ui.vs r44, com.tencent.mm.protocal.protobuf.TimeLineObject r45, int r46, com.tencent.mm.plugin.sns.ui.pp r47) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // n04.d
    public void stop() {
        vu3.d dVar;
        f9 f9Var;
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        m2.j("MicroMsg.FullCardAdTimeLineItemNew", "stop, hash=" + hashCode(), null);
        a0 a0Var = this.f159407u;
        if (a0Var != null && (f9Var = (dVar = a0Var.H0).f386224o) != null && !dVar.T.f386203c) {
            f9Var.f158536g.u();
        }
        this.f159408v = false;
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.FullCardAdTimeLineItemNew");
        return "FullCardAdTimeLineItemNew";
    }
}
