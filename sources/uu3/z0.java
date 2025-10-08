package uu3;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.ad;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class z0 extends BaseTimeLineItem implements n04.d {
    public p0 A;
    public m2 B;
    public boolean C;
    public final av3.c D;
    public final x0 E;

    /* renamed from: v */
    public SnsInfo f376096v;

    /* renamed from: w */
    public boolean f376097w;

    /* renamed from: y */
    public q84 f376099y;

    /* renamed from: z */
    public String f376100z;

    /* renamed from: t */
    public final oh5.g f376094t = oh5.h.a(new v0(this));

    /* renamed from: u */
    public final oh5.g f376095u = oh5.h.a(new s0(this));

    /* renamed from: x */
    public final oh5.g f376098x = oh5.h.a(new u0(this));

    public z0() {
        oh5.h.a(new t0(this));
        this.f376100z = "";
        this.D = new y0(this);
        this.E = new x0(this);
    }

    public static final /* synthetic */ p0 G(z0 z0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getMContentHolder$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        p0 p0Var = z0Var.A;
        SnsMethodCalculate.markEndTimeMs("access$getMContentHolder$p", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return p0Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public boolean E() {
        SnsMethodCalculate.markStartTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return true;
    }

    public final boolean H() {
        com.tencent.mm.plugin.sns.ui.l1 l1Var;
        mt3.a1 a1Var;
        com.tencent.mm.plugin.sns.ad.widget.living.v vVarP;
        SnsMethodCalculate.markStartTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        if (J() != 5 && J() != 15) {
            SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
            return false;
        }
        if (this.B != null) {
            SnsMethodCalculate.markStartTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
            SnsMethodCalculate.markEndTimeMs("onVideoPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent");
        }
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f376096v)) {
            com.tencent.mm.sdk.platformtools.m2.j("DynamicView.TimeLineItem", "dynamicAd livingStream doPause, item.hash=" + hashCode(), null);
            m2 m2Var = this.B;
            if (m2Var != null && (vVarP = m2Var.P()) != null) {
                vVarP.g();
            }
            SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.TimeLineItem", "dynamicAd video doPause, item.hash=" + hashCode(), null);
        SnsInfo snsInfo = this.f376096v;
        SnsMethodCalculate.markStartTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        pp ppVar = this.f159344h;
        if (ppVar != null && (l1Var = ppVar.f160244b) != null && (a1Var = l1Var.f159688c) != null && snsInfo != null) {
            a1Var.s(snsInfo.field_snsId);
        }
        SnsMethodCalculate.markEndTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        this.f376097w = false;
        SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return true;
    }

    public final m2 I() {
        SnsMethodCalculate.markStartTimeMs("getMAdComponent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        m2 m2Var = this.B;
        SnsMethodCalculate.markEndTimeMs("getMAdComponent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return m2Var;
    }

    public final int J() {
        TimeLineObject timeLineObject;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("getMContentStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        p0 p0Var = this.A;
        int i16 = (p0Var == null || (timeLineObject = p0Var.timeLineObject) == null || (r50Var = timeLineObject.ContentObj) == null) ? 0 : r50Var.f408747e;
        SnsMethodCalculate.markEndTimeMs("getMContentStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return i16;
    }

    public final ViewGroup K() {
        SnsMethodCalculate.markStartTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f376098x).getValue();
        SnsMethodCalculate.markEndTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return viewGroup;
    }

    public final ImageView L() {
        SnsMethodCalculate.markStartTimeMs("getMVideoStatusIV", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        ImageView imageView = (ImageView) ((oh5.n) this.f376094t).getValue();
        SnsMethodCalculate.markEndTimeMs("getMVideoStatusIV", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return imageView;
    }

    public final void M(q0 playModel) {
        SnsMethodCalculate.markStartTimeMs("updateVideoUIModel", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        kotlin.jvm.internal.o.g(playModel, "playModel");
        SnsMethodCalculate.markStartTimeMs("getMErrorTv", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        oh5.g gVar = this.f376095u;
        TextView textView = (TextView) ((oh5.n) gVar).getValue();
        SnsMethodCalculate.markEndTimeMs("getMErrorTv", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageViewL = L();
        if (imageViewL != null) {
            imageViewL.setVisibility(8);
        }
        ImageView imageViewL2 = L();
        if (imageViewL2 != null) {
            imageViewL2.setContentDescription(this.f159342f.getString(R.string.hjf));
        }
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.TimeLineItem", "updateVideoUIModel, playModel = " + playModel, null);
        int iOrdinal = playModel.ordinal();
        if (iOrdinal == 2) {
            ImageView imageViewL3 = L();
            if (imageViewL3 != null) {
                imageViewL3.setImageResource(R.raw.shortvideo_play_icon_err);
            }
            ImageView imageViewL4 = L();
            if (imageViewL4 != null) {
                imageViewL4.setVisibility(0);
            }
        } else if (iOrdinal == 3) {
            ImageView imageViewL5 = L();
            if (imageViewL5 != null) {
                imageViewL5.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
            }
            ImageView imageViewL6 = L();
            if (imageViewL6 != null) {
                imageViewL6.setVisibility(0);
            }
        } else if (iOrdinal == 4) {
            ImageView imageViewL7 = L();
            if (imageViewL7 != null) {
                imageViewL7.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
            }
            ImageView imageViewL8 = L();
            if (imageViewL8 != null) {
                imageViewL8.setVisibility(0);
            }
            SnsMethodCalculate.markStartTimeMs("getMErrorTv", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
            TextView textView2 = (TextView) ((oh5.n) gVar).getValue();
            SnsMethodCalculate.markEndTimeMs("getMErrorTv", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateVideoUIModel", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015d  */
    @Override // n04.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r17, int r18) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.z0.d(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int):void");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.TimeLineItem", "onUIPause", null);
        H();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        ViewGroup viewGroupK;
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        if ((J() != 5 && J() != 15) || (viewGroupK = K()) == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
            return null;
        }
        int[] iArr = new int[2];
        viewGroupK.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, viewGroupK.getMeasuredWidth() + i16, viewGroupK.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return rect;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.TimeLineItem", "AdDynamicViewHolder build content is called", null);
        if (!(baseViewHolder instanceof p0)) {
            com.tencent.mm.sdk.platformtools.m2.e("DynamicView.TimeLineItem", "buildContent::the holder is not type of AdDynamicViewHolder!!!", null);
            SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
            return;
        }
        this.A = (p0) baseViewHolder;
        try {
            if (BaseTimeLineItem.s(baseViewHolder) != null) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cu0);
                if (!((p0) baseViewHolder).f159386q) {
                    View viewInflate = BaseTimeLineItem.s(baseViewHolder).inflate();
                    kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                    SnsMethodCalculate.markStartTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                    ((p0) baseViewHolder).H0 = (ViewGroup) viewInflate;
                    SnsMethodCalculate.markEndTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                    if (((p0) baseViewHolder).c() == null) {
                        ViewGroup viewGroup = (ViewGroup) ad.b(this.f159342f).inflate(R.layout.cu1, (ViewGroup) null);
                        SnsMethodCalculate.markStartTimeMs("setMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                        ((p0) baseViewHolder).I0 = viewGroup;
                        SnsMethodCalculate.markEndTimeMs("setMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                    }
                    ((p0) baseViewHolder).f159386q = true;
                }
            } else if (!((p0) baseViewHolder).f159386q) {
                ViewGroup viewGroup2 = (ViewGroup) ((p0) baseViewHolder).f159370i.findViewById(R.id.n2e);
                SnsMethodCalculate.markStartTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                ((p0) baseViewHolder).H0 = viewGroup2;
                SnsMethodCalculate.markEndTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                if (((p0) baseViewHolder).c() == null) {
                    ViewGroup viewGroup3 = (ViewGroup) ad.b(this.f159342f).inflate(R.layout.cu1, (ViewGroup) null);
                    SnsMethodCalculate.markStartTimeMs("setMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                    ((p0) baseViewHolder).I0 = viewGroup3;
                    SnsMethodCalculate.markEndTimeMs("setMainContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem$AdDynamicViewHolder");
                }
                ((p0) baseViewHolder).f159386q = true;
            }
        } catch (Throwable th6) {
            pw3.p.c("build Content timeline item", th6);
        }
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.TimeLineItem", "pause", null);
        if (H()) {
            M(q0.f375986g);
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:284:0x01f7  */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r1v44, types: [com.tencent.mm.plugin.sns.ui.f9] */
    /* JADX WARN: Type inference failed for: r1v48, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [androidx.lifecycle.y] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [mt3.a1] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1, types: [com.tencent.mm.plugin.sns.model.k4] */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v26 */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r32, int r33, com.tencent.mm.plugin.sns.ui.vs r34, com.tencent.mm.protocal.protobuf.TimeLineObject r35, int r36, com.tencent.mm.plugin.sns.ui.pp r37) {
        /*
            Method dump skipped, instructions count: 927
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uu3.z0.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // n04.d
    public void stop() {
        m2 m2Var;
        com.tencent.mm.plugin.sns.ad.widget.living.v vVarP;
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        com.tencent.mm.sdk.platformtools.m2.j("DynamicView.TimeLineItem", "stop\uff0c hash=" + hashCode(), null);
        this.f376097w = false;
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f376096v) && (m2Var = this.B) != null && (vVarP = m2Var.P()) != null) {
            vVarP.f();
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AdDynamicViewTimeLineItem");
        return "AdDynamicView";
    }
}
