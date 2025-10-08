package ru3;

import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer;
import com.tencent.mm.plugin.sns.ad.widget.living.v;
import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.AsyncNormalTextView;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import cr3.k;
import java.util.ArrayList;
import java.util.Collections;
import mt3.a1;
import mt3.i0;
import n04.e0;
import oh5.l;
import pw3.l0;
import pw3.p;
import pw3.x0;
import qu3.l1;
import qu3.z1;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public class j extends BaseTimeLineItem implements n04.d, i0, x4 {
    public v A;
    public k B;
    public int C;
    public CommonShakeLogic E;
    public View F;

    /* renamed from: w, reason: collision with root package name */
    public SnsInfo f349692w;

    /* renamed from: x, reason: collision with root package name */
    public i f349693x;

    /* renamed from: z, reason: collision with root package name */
    public l1 f349695z;

    /* renamed from: t, reason: collision with root package name */
    public boolean f349689t = true;

    /* renamed from: u, reason: collision with root package name */
    public String f349690u = "";

    /* renamed from: v, reason: collision with root package name */
    public boolean f349691v = false;

    /* renamed from: y, reason: collision with root package name */
    public View f349694y = null;
    public final View.OnClickListener D = new g(this);
    public final boolean G = CommonShakeLogic.e();

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public boolean E() {
        SnsMethodCalculate.markStartTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        return true;
    }

    public void G() {
        com.tencent.mm.plugin.sns.ui.l1 l1Var;
        a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        m2.j("SnsAd.AdSightTimeLineItem", "doPause: %s Ad Video doPause", this);
        if (v.a(this.f349692w)) {
            v vVar = this.A;
            if (vVar != null) {
                vVar.g();
            }
        } else {
            i iVar = this.f349693x;
            if (iVar != null && iVar.f159365f0 != null) {
                SnsInfo snsInfo = this.f349692w;
                SnsMethodCalculate.markStartTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                pp ppVar = this.f159344h;
                if (ppVar != null && (l1Var = ppVar.f160244b) != null && (a1Var = l1Var.f159688c) != null && snsInfo != null) {
                    a1Var.s(snsInfo.field_snsId);
                }
                SnsMethodCalculate.markEndTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            }
        }
        SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    public final void H(BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        FrameLayout frameLayout;
        SnsMethodCalculate.markStartTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        if (baseViewHolder == null) {
            m2.e("SnsAd.AdSightTimeLineItem", "initCommonShakeLogic, viewHolder==null", null);
            SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            return;
        }
        View view = this.F;
        if (view instanceof FrameLayout) {
            frameLayout = (FrameLayout) view;
        } else {
            m2.e("SnsAd.AdSightTimeLineItem", "initCommonShakeLogic, shakeViewContainer err", null);
            frameLayout = null;
        }
        View view2 = baseViewHolder.f159397v0;
        Activity activity = this.f159342f;
        if (activity == null || frameLayout == null || view2 == null) {
            m2.e("SnsAd.AdSightTimeLineItem", "initCommonShakeLogic, params err", null);
        } else {
            this.E = new CommonShakeLogic(activity, frameLayout, view2, 0, new h(this, baseViewHolder));
        }
        SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    public final void I(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setVideoStatusIvVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        m2.j("SnsAd.AdSightTimeLineItem", "setVideoStatusIvVisibility: setVideoStatusIvVisibility is " + i16 + ", isPlaying is " + z16, null);
        if (z16) {
            m2.j("SnsAd.AdSightTimeLineItem", "setVideoStatusIvVisibility: %s, but isPlaying", Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("setVideoStatusIvVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        } else {
            baseViewHolder.f159365f0.f158538i.setVisibility(i16);
            SnsMethodCalculate.markEndTimeMs("setVideoStatusIvVisibility", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        }
    }

    public void J() {
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        m2.j("SnsAd.AdSightTimeLineItem", "showPlayBtn: try show play btn, isPlayingSight is false", null);
        i iVar = this.f349693x;
        if (iVar != null && iVar.f159365f0 != null) {
            m2.j("SnsAd.AdSightTimeLineItem", "showPlayBtn: show play btn", null);
            this.f349693x.f159365f0.f158538i.setVisibility(0);
            this.f349693x.f159365f0.f158539j.setVisibility(8);
            this.f349693x.f159365f0.f158538i.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
            this.f349693x.f159365f0.f158538i.setContentDescription(this.f159342f.getString(R.string.hjf));
        }
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // mt3.i0
    public void c(String str) {
        v vVar;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        if (v.a(this.f349692w) && (vVar = this.A) != null) {
            vVar.b();
        }
        String strV = x0.V(this.f349692w);
        if (strV == null || strV.equals(str)) {
            m2.j("SnsAd.AdSightTimeLineItem", "onAdRemoved:" + str, null);
        } else {
            m2.e("SnsAd.AdSightTimeLineItem", "onAdRemoved, curSnsId=" + strV + ", snsId=" + str, null);
            g0.INSTANCE.y(1612, 123);
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        m2.j("SnsAd.AdSightTimeLineItem", "play, pos=" + i16, null);
        if (v.a(this.f349692w)) {
            if (this.A != null) {
                e0.d().k();
                n04.g.a().e(this);
                this.A.i();
            }
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            return;
        }
        if (this.f349689t) {
            SnsMethodCalculate.markStartTimeMs("playOnlineVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            if (baseViewHolder == null) {
                m2.e("SnsAd.AdSightTimeLineItem", "playOnlineVideo: the holder is null", null);
                SnsMethodCalculate.markEndTimeMs("playOnlineVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            } else {
                q84 q84VarA = z1.a(baseViewHolder);
                String strD = z1.d(baseViewHolder);
                SnsInfo snsInfoJ1 = l4.ic().J1(baseViewHolder.f159366g);
                a1 a1VarC = z1.c(this.f159344h);
                String str = baseViewHolder.f159366g;
                if (q84VarA == null || strD == null || snsInfoJ1 == null) {
                    m2.e("SnsAd.AdSightTimeLineItem", "playOnlineVideo: the media, timelineId, sns info is null", null);
                    SnsMethodCalculate.markEndTimeMs("playOnlineVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                } else {
                    n04.g.a().d();
                    SnsMethodCalculate.markStartTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                    m2.j("SnsAd.AdSightTimeLineItem", "hidePlayBtn: try hide play btn", null);
                    i iVar = this.f349693x;
                    if (iVar != null && iVar.f159365f0 != null) {
                        m2.j("SnsAd.AdSightTimeLineItem", "hidePlayBtn: hide play btn", null);
                        this.f349693x.f159365f0.f158538i.setVisibility(8);
                        this.f349693x.f159365f0.f158539j.setVisibility(8);
                    }
                    SnsMethodCalculate.markEndTimeMs("hidePlayBtn", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                    FrameLayout frameLayout = (FrameLayout) baseViewHolder.f159365f0.f158533d.findViewById(R.id.ncu);
                    m2.j("SnsAd.AdSightTimeLineItem", "playOnlineVideo: position is " + i16 + ", timelineId is " + strD, null);
                    av3.h hVar = new av3.h("SnsAd.AdSightTimeLineItem");
                    hVar.a(frameLayout);
                    hVar.b(q84VarA);
                    hVar.c(snsInfoJ1);
                    hVar.d(str);
                    hVar.g(strD);
                    hVar.f(a1VarC);
                    hVar.e(1, new f(this));
                    SnsMethodCalculate.markEndTimeMs("playOnlineVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.x4
    public void d2() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        CommonShakeLogic commonShakeLogic = this.E;
        if (commonShakeLogic != null) {
            commonShakeLogic.d2();
        }
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        m2.j("SnsAd.AdSightTimeLineItem", "onUIPause", null);
        G();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        View view = this.f349694y;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, this.f349694y.getMeasuredWidth() + i16, this.f349694y.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        return rect;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        this.f159342f.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        this.f349693x = (i) baseViewHolder;
        if (BaseTimeLineItem.s(baseViewHolder) != null) {
            BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.csn);
            ViewStub viewStub2 = (ViewStub) baseViewHolder.f159370i.findViewById(R.id.f41773ha2);
            if (!baseViewHolder.f159363e0) {
                baseViewHolder.f159365f0.f158533d = viewStub2.inflate();
                baseViewHolder.f159363e0 = true;
            }
        } else {
            baseViewHolder.f159365f0.f158533d = baseViewHolder.f159370i.findViewById(R.id.n_5);
            baseViewHolder.f159363e0 = true;
        }
        f9 f9Var = baseViewHolder.f159365f0;
        f9Var.f158537h = f9Var.f158533d.findViewById(R.id.bkg);
        f9 f9Var2 = baseViewHolder.f159365f0;
        f9Var2.f158535f = (ImageView) f9Var2.f158537h.findViewById(R.id.f43475o70);
        baseViewHolder.f159365f0.f158537h.setOnClickListener(this.D);
        f9 f9Var3 = baseViewHolder.f159365f0;
        f9Var3.f158538i = (ImageView) f9Var3.f158533d.findViewById(R.id.nhn);
        f9 f9Var4 = baseViewHolder.f159365f0;
        f9Var4.f158539j = (MMPinProgressBtn) f9Var4.f158533d.findViewById(R.id.lbi);
        f9 f9Var5 = baseViewHolder.f159365f0;
        f9Var5.f158541l = (TextView) f9Var5.f158533d.findViewById(R.id.dgp);
        f9 f9Var6 = baseViewHolder.f159365f0;
        f9Var6.f158540k = (TextView) f9Var6.f158533d.findViewById(R.id.dhd);
        f9 f9Var7 = baseViewHolder.f159365f0;
        f9Var7.f158542m = (ImageView) f9Var7.f158533d.findViewById(R.id.nar);
        this.f349693x.H0 = (ViewStub) baseViewHolder.f159365f0.f158533d.findViewById(R.id.n4i);
        this.f349693x.J0 = (ViewStub) baseViewHolder.f159397v0.findViewById(R.id.g6y);
        i iVar = this.f349693x;
        View view = baseViewHolder.f159365f0.f158533d;
        iVar.K0 = view;
        this.F = view.findViewById(R.id.qgn);
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        m2.j("SnsAd.AdSightTimeLineItem", "pause", null);
        G();
        if (!v.a(this.f349692w)) {
            J();
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) {
        int i18;
        String str;
        String str2;
        SnsInfo snsInfo;
        l1 l1Var;
        String str3;
        a1 a1VarT7;
        int i19;
        com.tencent.mm.plugin.sns.ui.l1 l1Var2;
        int i26;
        String str4;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        SnsMethodCalculate.markStartTimeMs("computeVideoPlayer", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        this.f349689t = true;
        SnsMethodCalculate.markEndTimeMs("computeVideoPlayer", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        if (timeLineObject != null && (str4 = timeLineObject.Id) != null) {
            this.f349690u = str4;
        }
        r50 r50Var = timeLineObject.ContentObj;
        q84 q84Var = (r50Var == null || r50Var.f408750h.size() < 1) ? null : (q84) timeLineObject.ContentObj.f408750h.get(0);
        if (vsVar.f160863q && this.f349689t) {
            nr3.e0.b(vsVar.f160842a, q84Var);
        }
        Object tag = baseViewHolder.f159365f0.f158535f.getTag();
        if (tag instanceof String) {
            String str5 = (String) tag;
            if (x8.K0(str5) || !str5.equals(this.f349690u)) {
                y0.o(baseViewHolder.f159365f0.f158535f, false);
                baseViewHolder.f159365f0.f158535f.setImageDrawable(null);
            }
        } else {
            y0.o(baseViewHolder.f159365f0.f158535f, false);
            baseViewHolder.f159365f0.f158535f.setImageDrawable(null);
        }
        SnsInfo snsInfo2 = vsVar.f160842a;
        this.f349692w = snsInfo2;
        if (snsInfo2 != null && !snsInfo2.isAd()) {
            m2.e("SnsAd.AdSightTimeLineItem", "error ad snsInfo, id=" + x0.t0(this.f349692w.field_snsId), null);
            g0.INSTANCE.y(1612, 121);
            p.c("error ad snsInfo", new RuntimeException("normalSightItem"));
        }
        boolean zF = e0.d().f(timeLineObject.Id);
        m2.j("SnsAd.AdSightTimeLineItem", "ad fillItem, videoItem, pos=" + i16 + ", snsId=" + timeLineObject.Id + ", isPlayingVideo=" + zF + ", hash=" + hashCode(), null);
        ImageView imageView = baseViewHolder.f159365f0.f158538i;
        i1 i1VarNa = l4.Na();
        baseViewHolder.f159365f0.a(timeLineObject, i16, vsVar.f160854h, vsVar.f160863q);
        baseViewHolder.f159365f0.f158540k.setVisibility(8);
        baseViewHolder.f159365f0.f158542m.setVisibility(8);
        baseViewHolder.f159365f0.f158545p = baseViewHolder.A;
        r50 r50Var2 = timeLineObject.ContentObj;
        if (r50Var2 == null || r50Var2.f408750h.size() < 1) {
            i18 = i16;
            str = "fillItem";
            str2 = "SnsAd.AdSightTimeLineItem";
        } else {
            long jNanoTime = System.nanoTime();
            or3.a.g(q84Var);
            boolean zD = i1VarNa.D(q84Var);
            m2.j("SnsAd.AdSightTimeLineItem", "fillItem: isMediaSightExist %b duration %s", Boolean.valueOf(zD), Long.valueOf(System.nanoTime() - jNanoTime));
            if (zD) {
                if (i1VarNa.F(q84Var)) {
                    I(baseViewHolder, 0, zF);
                    baseViewHolder.f159365f0.f158539j.setVisibility(8);
                    baseViewHolder.f159365f0.f158538i.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
                    baseViewHolder.f159365f0.f158538i.setContentDescription(this.f159342f.getString(R.string.hjf));
                } else if (i1VarNa.B(q84Var)) {
                    I(baseViewHolder, 8, zF);
                    baseViewHolder.f159365f0.f158539j.setVisibility(8);
                } else if (!vsVar.f160863q || i1VarNa.v(vsVar.f160842a) > 5) {
                    i1VarNa.X(q84Var);
                    I(baseViewHolder, 0, zF);
                    baseViewHolder.f159365f0.f158539j.setVisibility(8);
                    baseViewHolder.f159365f0.f158538i.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
                    baseViewHolder.f159365f0.f158538i.setContentDescription(this.f159342f.getString(R.string.hjf));
                } else if (!this.f349691v) {
                    m2.j("SnsAd.AdSightTimeLineItem", "fillItem: mIsForbidShowPlayBtn is false and showPlayBtn", null);
                    J();
                }
            } else if (i1VarNa.C(q84Var)) {
                I(baseViewHolder, 8, zF);
                baseViewHolder.f159365f0.f158539j.setVisibility(0);
                baseViewHolder.f159365f0.f158539j.a();
            } else if (vsVar.f160863q && i1VarNa.v(vsVar.f160842a) == 5) {
                i1VarNa.W(q84Var);
                I(baseViewHolder, 8, zF);
                baseViewHolder.f159365f0.f158539j.setVisibility(0);
                baseViewHolder.f159365f0.f158539j.a();
            } else if (i1VarNa.z(q84Var)) {
                baseViewHolder.f159365f0.f158539j.setVisibility(8);
                baseViewHolder.f159365f0.f158538i.setImageResource(R.raw.shortvideo_play_icon_err);
                I(baseViewHolder, 0, zF);
            } else {
                i1VarNa.X(q84Var);
                I(baseViewHolder, 0, zF);
                baseViewHolder.f159365f0.f158539j.setVisibility(8);
                baseViewHolder.f159365f0.f158538i.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
                baseViewHolder.f159365f0.f158538i.setContentDescription(this.f159342f.getString(R.string.hjf));
                if (vsVar.f160863q) {
                    i26 = 4;
                } else {
                    i26 = 4;
                    if (i1VarNa.x(vsVar.f160842a) == 4) {
                        baseViewHolder.f159365f0.f158540k.setVisibility(0);
                    }
                }
                if (vsVar.f160863q && i1VarNa.v(vsVar.f160842a) == i26) {
                    baseViewHolder.f159365f0.f158540k.setVisibility(0);
                }
            }
            boolean zB0 = l0.b0(baseViewHolder.timeLineObject);
            SnsInfo snsInfo3 = vsVar.f160842a;
            ADXml adXml = snsInfo3.getAdXml();
            if (adXml.adContentStyle != 0) {
                str = "fillItem";
                g0.INSTANCE.y(2056, 15);
            } else {
                str = "fillItem";
            }
            int width = ((WindowManager) this.f159342f.getSystemService("window")).getDefaultDisplay().getWidth();
            TimeLineObject timeLineObject2 = baseViewHolder.timeLineObject;
            Activity activity = this.f159342f;
            AsyncNormalTextView asyncNormalTextView = baseViewHolder.f159378m;
            l lVarA = d.f349684a.a(zB0, snsInfo3, adXml, width, timeLineObject2, activity);
            Pair pair = new Pair((Integer) lVarA.f319907d, (Integer) lVarA.f319908e);
            int i27 = adXml.adMediaDisplayMode;
            if (i27 == 1 || i27 == 2) {
                asyncNormalTextView.setLayoutParams(new LinearLayout.LayoutParams(((Integer) pair.first).intValue(), -2));
            }
            if (this.f349695z == null) {
                this.f349695z = new l1();
            }
            int iQ = l0.q(snsInfo3, 0, 0);
            if (iQ == 1) {
                baseViewHolder.f159365f0.f158542m.setVisibility(0);
                baseViewHolder.f159365f0.f158542m.setImageResource(R.drawable.bpt);
            } else if (iQ == 2) {
                baseViewHolder.f159365f0.f158542m.setVisibility(0);
                baseViewHolder.f159365f0.f158542m.setImageResource(R.drawable.csw);
            }
            int iIntValue = ((Integer) pair.first).intValue();
            int iIntValue2 = ((Integer) pair.second).intValue();
            this.C = iIntValue;
            StringBuilder sb6 = new StringBuilder("fillItem: isVerticalAdVideo is ");
            sb6.append(zB0);
            sb6.append(", snsId is ");
            SnsInfo snsInfo4 = vsVar.f160842a;
            sb6.append(snsInfo4 == null ? "" : Long.valueOf(snsInfo4.field_snsId));
            sb6.append(", smallSide is ");
            sb6.append(iIntValue);
            sb6.append(", smallHeight is ");
            sb6.append(iIntValue2);
            m2.j("SnsAd.AdSightTimeLineItem", sb6.toString(), null);
            ViewGroup.LayoutParams layoutParams = baseViewHolder.f159365f0.f158541l.getLayoutParams();
            layoutParams.width = iIntValue;
            layoutParams.height = iIntValue2;
            baseViewHolder.f159365f0.f158541l.setLayoutParams(layoutParams);
            FrameLayout frameLayout = (FrameLayout) baseViewHolder.f159365f0.f158533d.findViewById(R.id.ncu);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.width = iIntValue;
            layoutParams2.height = iIntValue2;
            frameLayout.setLayoutParams(layoutParams2);
            View viewFindViewById = baseViewHolder.f159365f0.f158533d.findViewById(R.id.f43476o71);
            viewFindViewById.setLayoutParams(new FrameLayout.LayoutParams(layoutParams));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/AdNormalSightTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/ad/timeline/item/AdNormalSightTimeLineItem", "fillItem", "(Lcom/tencent/mm/plugin/sns/ui/item/BaseTimeLineItem$BaseViewHolder;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineVendingStruct;Lcom/tencent/mm/protocal/protobuf/TimeLineObject;ILcom/tencent/mm/plugin/sns/ui/SnsTimeLineBaseAdapter;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup.LayoutParams layoutParams3 = baseViewHolder.f159365f0.f158537h.getLayoutParams();
            layoutParams3.width = -2;
            layoutParams3.height = -2;
            baseViewHolder.f159365f0.f158537h.setLayoutParams(layoutParams3);
            this.f349694y = frameLayout;
            SnsInfo snsInfo5 = this.f349692w;
            SnsMethodCalculate.markStartTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            if (ppVar == null || (l1Var2 = ppVar.f160244b) == null || (a1VarT7 = l1Var2.f159688c) == null) {
                Activity activity2 = this.f159342f;
                str3 = "SnsAd.AdSightTimeLineItem";
                a1VarT7 = activity2 instanceof SnsTimeLineUI ? ((SnsTimeLineUI) activity2).t7() : null;
            } else {
                str3 = "SnsAd.AdSightTimeLineItem";
            }
            SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            if (a1VarT7 != null) {
                String strV = x0.V(snsInfo5);
                if (!TextUtils.isEmpty(strV) && !"0".equals(strV)) {
                    a1VarT7.a(strV, this);
                }
            }
            SnsMethodCalculate.markEndTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
            if (v.a(this.f349692w)) {
                l1 l1Var3 = this.f349695z;
                if (l1Var3 != null) {
                    l1Var3.a(this.f159342f, this.f349692w, baseViewHolder.f159365f0.f158533d, 0);
                }
                SnsInfo snsInfo6 = this.f349692w;
                SnsMethodCalculate.markStartTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                if (baseViewHolder instanceof i) {
                    i iVar = (i) baseViewHolder;
                    ViewStub viewStub = iVar.H0;
                    if (viewStub != null && iVar.I0 == null) {
                        iVar.I0 = (AdLivingStreamContainer) y0.g(viewStub);
                    }
                    if (iVar.I0 == null) {
                        SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                        str2 = str3;
                        i18 = i16;
                    } else {
                        iVar.f159365f0.f158538i.setVisibility(8);
                        iVar.f159365f0.f158539j.setVisibility(8);
                        f9 f9Var = iVar.f159365f0;
                        f9Var.f158537h.setTag(f9Var);
                        y0.n(iVar.I0, iIntValue, iIntValue2);
                        y0.n(iVar.f159365f0.f158537h, iIntValue, iIntValue2);
                        if (this.A == null) {
                            this.A = new v(iVar.I0);
                        }
                        str2 = str3;
                        this.A.d(snsInfo6, 0, q84Var, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                    }
                } else {
                    str2 = str3;
                }
                SnsMethodCalculate.markEndTimeMs("fillAdLivingStreamViewInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
                i18 = i16;
            } else {
                str2 = str3;
                AdLivingStreamContainer adLivingStreamContainer = this.f349693x.I0;
                if (adLivingStreamContainer != null) {
                    adLivingStreamContainer.setVisibility(8);
                }
                v vVar = this.A;
                if (vVar != null) {
                    vVar.h();
                }
                SnsTimelineVideoView snsTimelineVideoViewB = e0.d().b(timeLineObject.Id);
                m2.j(str2, "fillItem: fill item view check videoView reAttach, tlObjId:%s, vv:%s, count:%s", timeLineObject.Id, snsTimelineVideoViewB, Integer.valueOf(frameLayout.getChildCount()));
                if (frameLayout.getChildCount() == 1 && (frameLayout.getChildAt(0) instanceof ImageView)) {
                    frameLayout.removeAllViews();
                    m2.j(str2, "fillItem: find thumbView then remove it %s", timeLineObject.Id);
                }
                if (frameLayout.getChildCount() == 1 && (frameLayout.getChildAt(0) instanceof SnsTimelineVideoView)) {
                    SnsTimelineVideoView snsTimelineVideoView = (SnsTimelineVideoView) frameLayout.getChildAt(0);
                    if (!timeLineObject.Id.equals(snsTimelineVideoView.f160774d2)) {
                        frameLayout.removeAllViews();
                        m2.j(str2, "fillItem: find diff id then remove it %s %s", timeLineObject.Id, snsTimelineVideoView.f160774d2);
                    }
                }
                if (snsTimelineVideoViewB == null || frameLayout.getChildCount() != 0) {
                    if (!zF && frameLayout.getChildCount() > 0 && !e0.d().e(timeLineObject.Id)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        frameLayout.removeViewAt(0);
                        m2.j(str2, "fillItem: item remove video view cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                } else if (snsTimelineVideoViewB.getParent() != null && snsTimelineVideoViewB.getParent() != frameLayout) {
                    snsTimelineVideoViewB.f160778h2 = true;
                    ((ViewGroup) snsTimelineVideoViewB.getParent()).removeView(snsTimelineVideoViewB);
                    snsTimelineVideoViewB.setVisibility(0);
                    snsTimelineVideoViewB.setVideoScaleType(k1.COVER);
                    frameLayout.addView(snsTimelineVideoViewB, new FrameLayout.LayoutParams(-1, -1));
                    m2.j(str2, "fillItem: reAttach success", null);
                }
                if (snsTimelineVideoViewB != null) {
                    String str6 = baseViewHolder.f159366g;
                    TimeLineObject timeLineObject3 = baseViewHolder.timeLineObject;
                    snsTimelineVideoViewB.M(q84Var, str6, timeLineObject3 == null ? 0 : timeLineObject3.CreateTime);
                    StringBuilder sb7 = new StringBuilder("fillItem: videoView setVideoData, position is ");
                    i19 = i16;
                    sb7.append(i19);
                    sb7.append(", tlObj Id is ");
                    sb7.append(timeLineObject.Id);
                    m2.j(str2, sb7.toString(), null);
                } else {
                    i19 = i16;
                    m2.s(str2, "fillItem: SnsVideoViewMgr can not return video view, position is " + i19 + ", tlObj Id is " + timeLineObject.Id, null);
                }
                y0.n(baseViewHolder.f159365f0.f158535f, iIntValue, iIntValue2);
                baseViewHolder.f159365f0.f158535f.requestLayout();
                i1 i1VarNa2 = l4.Na();
                ImageView imageView2 = baseViewHolder.f159365f0.f158535f;
                int iHashCode = this.f159342f.hashCode();
                w6 w6VarD = w6.d();
                w6VarD.f183871b = timeLineObject.CreateTime;
                i18 = i19;
                i1VarNa2.n0(q84Var, imageView2, -1, iHashCode, w6VarD);
                baseViewHolder.f159365f0.f158535f.setTag(this.f349690u);
                y0.o(baseViewHolder.f159365f0.f158535f, true);
                f9 f9Var2 = baseViewHolder.f159365f0;
                f9Var2.f158537h.setTag(f9Var2);
                if (com.tencent.mm.vfs.w6.k(f6.d(l4.ga(), q84Var.f408099d) + x0.T(q84Var))) {
                    ppVar.f160244b.f159688c.D(vsVar.f160856j, (int) q84Var.R, true);
                    nr3.e0.e();
                } else {
                    ppVar.f160244b.f159688c.D(vsVar.f160856j, (int) q84Var.R, false);
                }
                ppVar.f160244b.f159688c.C(vsVar.f160856j, !vsVar.f160863q ? l4.Na().x(vsVar.f160842a) != 5 : l4.Na().v(vsVar.f160842a) != 5, 1);
            }
            if (this.f349693x != null) {
                if (this.B == null) {
                    this.B = new k(this.f349693x.J0, baseViewHolder.f159382o, false);
                }
                this.B.g(baseViewHolder.f159365f0.f158537h.getContext(), this.f349692w, iIntValue);
            }
        }
        if (!v.a(this.f349692w) && (l1Var = this.f349695z) != null) {
            l1Var.a(this.f159342f, this.f349692w, baseViewHolder.f159365f0.f158533d, 0);
        }
        SnsInfo snsInfo7 = this.f349692w;
        int i28 = this.C;
        SnsMethodCalculate.markStartTimeMs("refreshCommonShakeView", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        try {
            if (this.G && CommonShakeLogic.d(snsInfo7)) {
                if (this.E == null) {
                    H(baseViewHolder);
                }
                CommonShakeLogic commonShakeLogic = this.E;
                if (commonShakeLogic != null) {
                    commonShakeLogic.j(snsInfo7, snsInfo7.getAdInfo().commonShakeInfo, i18, i28);
                }
            } else {
                CommonShakeLogic commonShakeLogic2 = this.E;
                if (commonShakeLogic2 != null) {
                    commonShakeLogic2.j(snsInfo7, null, i18, i28);
                }
            }
        } catch (Exception e16) {
            m2.e(str2, "refreshCommonShakeView, exp=" + e16, null);
            p.c("refreshCommonShakeView, normalSight", e16);
        }
        SnsMethodCalculate.markEndTimeMs("refreshCommonShakeView", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        h(vsVar, 3);
        if (baseViewHolder.f159378m != null && (snsInfo = this.f349692w) != null) {
            if (bv3.p.b(150432, snsInfo.getAdInfo()) || bv3.p.a(this.f349692w)) {
                baseViewHolder.f159378m.setOnNormalClickListener(new e(this, baseViewHolder));
            } else {
                baseViewHolder.f159378m.setOnNormalClickListener(null);
            }
        }
        SnsInfo snsInfo8 = this.f349692w;
        if (snsInfo8 != null && snsInfo8.isAdForbidAutoPlay()) {
            J();
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // n04.d
    public void stop() {
        v vVar;
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        m2.j("SnsAd.AdSightTimeLineItem", "stop: %s Ad Video stop", this);
        if (v.a(this.f349692w) && (vVar = this.A) != null) {
            vVar.f();
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.AdNormalSightTimeLineItem");
        return "AdNormalSightTimeLineItem";
    }
}
