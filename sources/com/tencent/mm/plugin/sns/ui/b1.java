package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.mv5;

/* loaded from: classes4.dex */
public class b1 extends com.tencent.mm.plugin.sns.ui.listener.i {
    public final /* synthetic */ l1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(l1 l1Var, int i16, Activity activity, com.tencent.mm.plugin.sns.model.k4 k4Var) {
        super(i16, activity, k4Var);
        this.Y = l1Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void A(View view) {
        BaseTimeLineItem.BaseViewHolder baseViewHolder;
        SnsMethodCalculate.markStartTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        l1 l1Var = this.Y;
        l1Var.f159696k.y();
        try {
            baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "In BaseTimeLine, do onCommentClick and exp is " + th6.toString(), null);
        }
        if (l1Var.f159696k.n() == null) {
            SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
            return;
        }
        l1Var.f159696k.n().d1();
        new SnsInfo();
        SnsInfo snsInfoI = l1Var.f159696k.i(baseViewHolder.f159358c);
        if (!snsInfoI.isValid()) {
            SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
            return;
        }
        com.tencent.mm.plugin.sns.model.q7.f154857a.b(snsInfoI, 1);
        tv0.w.d(741);
        com.tencent.mm.plugin.sns.model.s5.e(snsInfoI);
        pw3.x0.V(snsInfoI);
        snsInfoI.isAd();
        snsInfoI.getUxinfo();
        snsInfoI.getUserName();
        if (!snsInfoI.isAd() || (snsInfoI.getTimeLine().ContentObj.f408751i & 8) == 0) {
            l1Var.j(baseViewHolder, snsInfoI, new mv5());
        } else {
            l1Var.i(baseViewHolder, snsInfoI, new mv5());
        }
        SnsMethodCalculate.markEndTimeMs("onCommentClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void B(View view) {
        SnsMethodCalculate.markStartTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        l1 l1Var = this.Y;
        l1Var.f159696k.y();
        BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
        SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(baseViewHolder.f159366g);
        if (snsInfoJ1 != null && !snsInfoJ1.isInValid()) {
            SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            boolean z16 = l1Var.f159691f;
            SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.BaseTimeLine");
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimelineClickListener", "onLikeClick snsInfo:%s falg:%d", pw3.x0.t0(snsInfoJ1.field_snsId), Integer.valueOf(baseViewHolder.f159368h));
                new com.tencent.mm.sdk.platformtools.q3().postDelayed(new z0(this, snsInfoJ1, view, baseViewHolder), 0);
                SnsMethodCalculate.markEndTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
                return;
            }
        }
        SnsMethodCalculate.markEndTimeMs("onLikeClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void C() {
        SnsMethodCalculate.markStartTimeMs("onNotifyData", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        pp ppVar = this.Y.f159696k;
        if (ppVar != null) {
            ppVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onNotifyChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            ppVar.f160243a.a2("");
            SnsMethodCalculate.markEndTimeMs("onNotifyChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
        }
        SnsMethodCalculate.markEndTimeMs("onNotifyData", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void D(View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onOpenIMTagClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        l1 l1Var = this.Y;
        l1Var.f159708w.a();
        l1Var.f159704s.d();
        l1Var.f159705t.e();
        m7 m7Var = l1Var.f159707v;
        m7Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setIsFullScreen", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        m7Var.f159910h = true;
        SnsMethodCalculate.markEndTimeMs("setIsFullScreen", "com.tencent.mm.plugin.sns.ui.OpenIMUnlikeHelper");
        if (l1Var.m() == 0) {
            l1Var.f159707v.b(view, false, false);
        }
        SnsMethodCalculate.markEndTimeMs("onOpenIMTagClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void E(View view) {
        SnsMethodCalculate.markStartTimeMs("onOpenIMUnlikeClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        this.Y.f159707v.c();
        SnsMethodCalculate.markEndTimeMs("onOpenIMUnlikeClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0023  */
    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.String r0 = "onPhotoClick"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r3 = r14
            android.view.View r3 = (android.view.View) r3
            java.lang.Object r14 = r3.getTag()
            boolean r2 = r14 instanceof com.tencent.mm.plugin.sns.ui.qh
            com.tencent.mm.plugin.sns.ui.l1 r4 = r13.Y
            if (r2 == 0) goto L23
            com.tencent.mm.plugin.sns.ui.qh r14 = (com.tencent.mm.plugin.sns.ui.qh) r14
            mt3.a1 r2 = r4.f159688c
            if (r2 == 0) goto L23
            java.lang.String r14 = r14.f160373a
            r5 = 6
            long r5 = r2.j(r14, r5)
            goto L25
        L23:
            r5 = 0
        L25:
            r7 = r5
            com.tencent.mm.plugin.sns.ui.mh r2 = r4.f159700o
            r14 = 1
            r5 = 0
            com.tencent.mm.plugin.sns.model.s7 r6 = r4.f159689d
            r2.getClass()
            java.lang.String r11 = "showImg"
            java.lang.String r12 = "com.tencent.mm.plugin.sns.ui.SnsImageDialogShowerMgr"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r11, r12)
            r9 = 0
            r10 = 0
            r4 = r14
            r2.e(r3, r4, r5, r6, r7, r9, r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r11, r12)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.b1.F(java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void G(View view) {
        SnsMethodCalculate.markStartTimeMs("onUnLickClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        this.Y.f159705t.f();
        SnsMethodCalculate.markEndTimeMs("onUnLickClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void H(View view) {
        SnsMethodCalculate.markStartTimeMs("onUnLikeFinish", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        l1 l1Var = this.Y;
        l1Var.f159705t.e();
        if (view.getTag() != null) {
            pw3.i iVar = (pw3.i) view.getTag();
            l1Var.f159688c.q(iVar.f331486b, iVar.f331487c, iVar.f331488d, 1);
            try {
                SnsInfo snsInfoJ1 = com.tencent.mm.plugin.sns.model.l4.ic().J1(iVar.f331487c);
                if (snsInfoJ1 != null && snsInfoJ1.isAd()) {
                    pw3.b0.b(2, iVar.f331488d, snsInfoJ1.getAdInfo(), snsInfoJ1.getAdXml());
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "reportAdFeedBackDel: info is null or not ad", null);
                SnsMethodCalculate.markEndTimeMs("onUnLikeFinish", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
                return;
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TimelineClickListener", "reportAdFeedBackDel: " + th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onUnLikeFinish", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void I(View view) {
        SnsMethodCalculate.markStartTimeMs("onUnLikeFinishError", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        this.Y.f159705t.e();
        SnsMethodCalculate.markEndTimeMs("onUnLikeFinishError", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.i
    public void J(View view) throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("onUnLikeHelperClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
        l1 l1Var = this.Y;
        iy iyVar = l1Var.f159708w;
        if (iyVar != null) {
            iyVar.a();
        }
        dy dyVar = l1Var.f159704s;
        if (dyVar != null) {
            dyVar.d();
        }
        m7 m7Var = l1Var.f159707v;
        if (m7Var != null) {
            m7Var.c();
        }
        j jVar = l1Var.f159705t;
        if (jVar != null) {
            jVar.getClass();
            SnsMethodCalculate.markStartTimeMs("setIsFullScreen", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            jVar.f159545j = true;
            SnsMethodCalculate.markEndTimeMs("setIsFullScreen", "com.tencent.mm.plugin.sns.ui.AdNotLikeHelper");
            l1Var.f159705t.b(view);
        }
        SnsMethodCalculate.markEndTimeMs("onUnLikeHelperClick", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$1");
    }
}
