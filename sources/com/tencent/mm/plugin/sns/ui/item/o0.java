package com.tencent.mm.plugin.sns.ui.item;

import android.app.Activity;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.MaskImageView;
import com.tencent.mm.plugin.sns.ui.MaskImageWithLivePhotoTagView;
import com.tencent.mm.plugin.sns.ui.PhotosContent;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sk;
import com.tencent.mm.plugin.sns.ui.x4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.List;
import qu3.l1;

/* loaded from: classes4.dex */
public class o0 extends BaseTimeLineItem implements x4 {
    public SnsInfo A;
    public l1 B;
    public CommonShakeLogic C;

    /* renamed from: t, reason: collision with root package name */
    public int f159481t;

    /* renamed from: u, reason: collision with root package name */
    public MaskImageView f159482u;

    /* renamed from: v, reason: collision with root package name */
    public ImageView f159483v;

    /* renamed from: w, reason: collision with root package name */
    public ImageView f159484w;

    /* renamed from: y, reason: collision with root package name */
    public cr3.k f159486y;

    /* renamed from: z, reason: collision with root package name */
    public n0 f159487z;

    /* renamed from: x, reason: collision with root package name */
    public final List f159485x = new ArrayList();
    public final boolean D = CommonShakeLogic.e();

    public static /* synthetic */ MaskImageView G(o0 o0Var) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        MaskImageView maskImageView = o0Var.f159482u;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        return maskImageView;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public boolean E() {
        SnsMethodCalculate.markStartTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        SnsMethodCalculate.markEndTimeMs("shouldItemRecordAdClickQuality", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        return true;
    }

    public final void H(PhotosContent photosContent, int i16) {
        SnsMethodCalculate.markStartTimeMs("addAdWeAppIcon", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        if (photosContent == null) {
            SnsMethodCalculate.markEndTimeMs("addAdWeAppIcon", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
            return;
        }
        try {
            if (this.f159484w == null) {
                this.f159484w = new ImageView(this.f159342f);
            }
            photosContent.removeView(this.f159484w);
            int iB = is4.a.b(this.f159342f, 24);
            int iB2 = is4.a.b(this.f159342f, 4);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB, iB);
            layoutParams.leftMargin = iB2;
            layoutParams.topMargin = iB2;
            this.f159484w.setImageResource(i16);
            this.f159484w.setLayoutParams(layoutParams);
            this.f159484w.setVisibility(0);
            photosContent.addView(this.f159484w);
        } catch (Throwable th6) {
            m2.e("MiroMsg.PhotoTimeLineItem", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("addAdWeAppIcon", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
    }

    public final void I() {
        SnsMethodCalculate.markStartTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        n0 n0Var = this.f159487z;
        if (n0Var == null) {
            m2.e("MiroMsg.PhotoTimeLineItem", "initCommonShakeLogic, holder==null", null);
            SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
            return;
        }
        PhotosContent photosContent = n0Var.T;
        View view = n0Var.f159397v0;
        Activity activity = this.f159342f;
        if (activity == null || photosContent == null || view == null) {
            m2.e("MiroMsg.PhotoTimeLineItem", "initCommonShakeLogic, params err", null);
        } else {
            this.C = new CommonShakeLogic(activity, photosContent, view, 0, new uz3.t(this));
        }
        SnsMethodCalculate.markEndTimeMs("initCommonShakeLogic", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.x4
    public void d2() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        CommonShakeLogic commonShakeLogic = this.C;
        if (commonShakeLogic != null) {
            commonShakeLogic.d2();
        }
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.f159342f.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        m2.j("MiroMsg.PhotoTimeLineItem", "viewtype" + this.f159343g, null);
        Point point = new Point();
        point.x = displayMetrics.widthPixels;
        point.y = displayMetrics.heightPixels;
        l4.Md(point);
        this.f159481t = l4.Ra();
        if (BaseTimeLineItem.s(baseViewHolder) == null || BaseTimeLineItem.s(baseViewHolder).getParent() == null || !(BaseTimeLineItem.s(baseViewHolder).getParent() instanceof ViewGroup)) {
            baseViewHolder.T = (PhotosContent) baseViewHolder.f159370i.findViewById(R.id.f42635kv3);
            baseViewHolder.f159386q = true;
        } else {
            int i16 = this.f159343g;
            if (i16 == 2) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cue);
            } else if (i16 == 3) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cub);
            } else if (i16 == 4) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cuc);
            } else if (i16 == 5) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.cud);
            } else {
                m2.e("MiroMsg.PhotoTimeLineItem", "error viewtyoe in photo item  " + this.f159343g, null);
            }
            if (!baseViewHolder.f159386q) {
                baseViewHolder.T = (PhotosContent) BaseTimeLineItem.s(baseViewHolder).inflate();
                baseViewHolder.f159386q = true;
            }
        }
        baseViewHolder.T.d();
        for (int i17 = 0; i17 < sk.f160586d[this.f159343g]; i17++) {
            MaskImageWithLivePhotoTagView maskImageWithLivePhotoTagView = (MaskImageWithLivePhotoTagView) baseViewHolder.T.findViewById(sk.f160590h[i17]);
            MaskImageView imageView = maskImageWithLivePhotoTagView.getImageView();
            baseViewHolder.T.b(imageView);
            baseViewHolder.T.c(maskImageWithLivePhotoTagView.getLivePhotoTagView());
            baseViewHolder.T.a(maskImageWithLivePhotoTagView);
            imageView.setOnClickListener(this.f159344h.f160248f.f159807o);
            o55.r rVarK = this.f159344h.k();
            com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f159344h.f160248f;
            rVarK.j(imageView, iVar.f159817y, iVar.f159803k);
        }
        baseViewHolder.T.setParentImageViewWidth(this.f159481t);
        if (baseViewHolder instanceof n0) {
            n0 n0Var = (n0) baseViewHolder;
            this.f159487z = n0Var;
            n0Var.H0 = (ViewStub) baseViewHolder.f159370i.findViewById(R.id.g6y);
        }
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(42:6|(1:29)(5:9|(1:11)(1:12)|13|(1:27)(4:18|(4:21|(2:23|302)(2:24|301)|25|19)|300|26)|28)|30|(1:32)|33|(1:35)|(1:39)|40|(3:42|(1:44)|45)(34:46|(1:48)|50|(1:52)|53|(2:56|54)|303|57|(4:59|(1:61)(1:62)|63|(3:69|(2:72|70)|304))(1:73)|74|(1:76)|77|(1:131)(8:80|(2:82|(2:86|(3:88|(1:90)|91)(1:(5:93|(1:95)|96|(1:98)|99)(2:100|(5:102|(1:104)|105|(1:107)|108)))))|(1:119)(4:112|(1:114)(1:115)|116|(1:118))|120|(1:122)(4:123|(1:125)|127|(1:129)(1:130))|126|127|(0)(0))|132|(2:134|(1:140)(19:139|143|(1:145)(4:146|(3:148|(1:312)(2:151|(2:153|(2:155|311)(2:156|309))(1:310))|157)|308|158)|159|(1:183)(4:298|163|(4:167|(1:169)|170|(2:172|(1:176)))|183)|184|(4:186|296|187|(1:195)(2:191|192))(0)|196|293|197|(2:209|(1:211))(4:203|(1:205)|206|(1:208))|215|(2:221|(1:253)(5:294|226|(5:228|(2:232|(1:234))|235|(4:238|(3:240|(1:242)(2:243|(1:245))|246)(1:247)|248|306)(2:237|307)|249)|305|252))|254|(3:258|(1:260)|261)|262|(4:272|(4:274|(1:276)|277|(1:287)(2:284|(1:286)))|288|(1:290))|291|292))(1:141)|142|143|(0)(0)|159|(2:161|183)(0)|184|(0)(0)|196|293|197|(3:199|209|(0))(0)|215|(3:217|221|(2:223|253)(0))|254|(4:256|258|(0)|261)|262|(5:264|272|(0)|288|(0))|291|292)|49|50|(0)|53|(1:54)|303|57|(0)(0)|74|(0)|77|(1:131)(0)|132|(0)(0)|142|143|(0)(0)|159|(0)(0)|184|(0)(0)|196|293|197|(0)(0)|215|(0)|254|(0)|262|(0)|291|292) */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x068f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0690, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r13, "refreshCommonShakeView, exp=" + r0, r5);
        pw3.p.c("refreshCommonShakeView, photoAdItem", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0651  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x065f A[Catch: Exception -> 0x068f, TryCatch #0 {Exception -> 0x068f, blocks: (B:197:0x065b, B:199:0x065f, B:203:0x066a, B:205:0x066e, B:206:0x0671, B:208:0x0675, B:209:0x0683, B:211:0x0689), top: B:293:0x065b }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0683 A[Catch: Exception -> 0x068f, TryCatch #0 {Exception -> 0x068f, blocks: (B:197:0x065b, B:199:0x065f, B:203:0x066a, B:205:0x066e, B:206:0x0671, B:208:0x0675, B:209:0x0683, B:211:0x0689), top: B:293:0x065b }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0689 A[Catch: Exception -> 0x068f, TRY_LEAVE, TryCatch #0 {Exception -> 0x068f, blocks: (B:197:0x065b, B:199:0x065f, B:203:0x066a, B:205:0x066e, B:206:0x0671, B:208:0x0675, B:209:0x0683, B:211:0x0689), top: B:293:0x065b }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0274 A[LOOP:1: B:54:0x026e->B:56:0x0274, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02e0  */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.tencent.mm.plugin.sns.ui.qw, java.lang.Object[], xv3.a] */
    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem.BaseViewHolder r43, int r44, com.tencent.mm.plugin.sns.ui.vs r45, com.tencent.mm.protocal.protobuf.TimeLineObject r46, int r47, final com.tencent.mm.plugin.sns.ui.pp r48) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2105
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.item.o0.q(com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$BaseViewHolder, int, com.tencent.mm.plugin.sns.ui.vs, com.tencent.mm.protocal.protobuf.TimeLineObject, int, com.tencent.mm.plugin.sns.ui.pp):void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ui.item.PhotoTimeLineItem");
        return "PhotoTimeLineItem";
    }
}
