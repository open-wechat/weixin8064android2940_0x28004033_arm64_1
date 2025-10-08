package com.tencent.mm.plugin.sns.ui.item;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.item.b1;
import com.tencent.mm.plugin.sns.ui.l1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ie0.a;
import java.util.ArrayList;
import pq3.g3;
import rg0.j1;

/* loaded from: classes4.dex */
public class b1 extends BaseTimeLineItem implements n04.d {

    /* renamed from: t, reason: collision with root package name */
    public boolean f159416t;

    /* renamed from: v, reason: collision with root package name */
    public SnsInfo f159418v;

    /* renamed from: x, reason: collision with root package name */
    public BaseTimeLineItem.BaseViewHolder f159420x;

    /* renamed from: u, reason: collision with root package name */
    public boolean f159417u = false;

    /* renamed from: w, reason: collision with root package name */
    public final View.OnClickListener f159419w = new View.OnClickListener() { // from class: uz3.a0$$a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b1 b1Var = this.f377113d;
            b1Var.getClass();
            SnsMethodCalculate.markStartTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
            ArrayList arrayList = new ArrayList();
            arrayList.add(view);
            Object[] array = arrayList.toArray();
            arrayList.clear();
            a.b("com/tencent/mm/plugin/sns/ui/item/VideoTimeLineItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", b1Var, array);
            m2.j("MicroMsg.VideoTimeLineItem", "VideoTimeLineItem click to post finder", null);
            SnsInfo snsInfo = b1Var.f159418v;
            if (snsInfo == null) {
                a.h(b1Var, "com/tencent/mm/plugin/sns/ui/item/VideoTimeLineItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
                return;
            }
            TimeLineObject timeLine = snsInfo.getTimeLine();
            String str = timeLine.ContentDesc;
            String strJ = r2.j("sns_table_", b1Var.f159418v.localid);
            if (g3.f329942a.j(b1Var.f159344h.f160251i, strJ, str, b1Var.f159418v.field_snsId, r7.localid, timeLine.videoTemplate, false, false)) {
                view.post(new b0(b1Var, view));
            }
            a.h(b1Var, "com/tencent/mm/plugin/sns/ui/item/VideoTimeLineItem", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("lambda$new$0", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        }
    };

    /* renamed from: y, reason: collision with root package name */
    public View f159421y = null;

    /* renamed from: z, reason: collision with root package name */
    public String f159422z = "";
    public View A = null;
    public boolean B = false;
    public final View.OnClickListener C = new uz3.c0(this);

    public void G() {
        f9 f9Var;
        l1 l1Var;
        mt3.a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        m2.j("MicroMsg.VideoTimeLineItem", "%s Ad Video doPause", this);
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f159420x;
        if (baseViewHolder != null && (f9Var = baseViewHolder.f159365f0) != null) {
            f9Var.f158534e.pause();
            SnsInfo snsInfo = this.f159418v;
            SnsMethodCalculate.markStartTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
            pp ppVar = this.f159344h;
            if (ppVar != null && (l1Var = ppVar.f160244b) != null && (a1Var = l1Var.f159688c) != null && snsInfo != null) {
                a1Var.s(snsInfo.field_snsId);
            }
            SnsMethodCalculate.markEndTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        }
        this.f159416t = false;
        SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
    }

    public final void H(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setVideoStatusIvVisibility", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        if (z16) {
            m2.j("MicroMsg.VideoTimeLineItem", "lxl setVideoStatusIvVisibility %s, but isPlaying", Integer.valueOf(i16));
            SnsMethodCalculate.markEndTimeMs("setVideoStatusIvVisibility", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        } else {
            baseViewHolder.f159365f0.f158538i.setVisibility(i16);
            SnsMethodCalculate.markEndTimeMs("setVideoStatusIvVisibility", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        }
    }

    public void I() {
        SnsMethodCalculate.markStartTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        m2.j("MicroMsg.VideoTimeLineItem", "try show play btn", null);
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f159420x;
        if (baseViewHolder != null && baseViewHolder.f159365f0 != null && !this.f159416t) {
            m2.j("MicroMsg.VideoTimeLineItem", "show play btn", null);
            this.f159420x.f159365f0.f158538i.setVisibility(0);
            this.f159420x.f159365f0.f158539j.setVisibility(8);
            this.f159420x.f159365f0.f158538i.setImageDrawable(is4.a.i(this.f159342f, R.raw.shortvideo_play_btn));
            this.f159420x.f159365f0.f158538i.setContentDescription(this.f159342f.getString(R.string.hjf));
        }
        SnsMethodCalculate.markEndTimeMs("showPlayBtn", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x021a  */
    @Override // n04.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r25, int r26) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.b1.d(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int):void");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        m2.j("MicroMsg.VideoTimeLineItem", "onUIPause", null);
        G();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        View view = this.f159421y;
        if (view == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
            return null;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, this.f159421y.getMeasuredWidth() + i16, this.f159421y.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        return rect;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        this.f159342f.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        this.f159420x = baseViewHolder;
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
        f9Var2.f158534e = (VideoSightView) f9Var2.f158533d.findViewById(R.id.h88);
        baseViewHolder.f159365f0.f158534e.setMute(true);
        baseViewHolder.f159365f0.f158537h.setOnClickListener(this.C);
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
        j1.i();
        if (((Boolean) j1.u().d().l(344065, Boolean.FALSE)).booleanValue()) {
            baseViewHolder.f159365f0.f158534e.setSightInfoView((TextView) ((ViewStub) baseViewHolder.f159365f0.f158533d.findViewById(R.id.mwl)).inflate());
        }
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
    }

    @Override // n04.d
    public void pause() {
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        m2.j("MicroMsg.VideoTimeLineItem", "pause", null);
        G();
        I();
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x077d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0842  */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r36, int r37, com.tencent.mm.plugin.sns.ui.vs r38, com.tencent.mm.protocal.protobuf.TimeLineObject r39, int r40, com.tencent.mm.plugin.sns.ui.pp r41) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2146
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.b1.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // n04.d
    public void stop() {
        f9 f9Var;
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        m2.j("MicroMsg.VideoTimeLineItem", "%s Ad Video stop", this);
        BaseTimeLineItem.BaseViewHolder baseViewHolder = this.f159420x;
        if (baseViewHolder != null && (f9Var = baseViewHolder.f159365f0) != null) {
            f9Var.f158534e.o();
        }
        this.f159416t = false;
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.VideoTimeLineItem");
        return "VideoTimeLineItem";
    }
}
