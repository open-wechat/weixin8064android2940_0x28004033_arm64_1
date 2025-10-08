package tu3;

import android.app.Activity;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import bv3.y0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pp;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.AssetExtension;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import mt3.a1;
import mt3.i0;
import n04.e0;
import pw3.l0;
import pw3.x0;
import qu3.l1;
import qu3.z1;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public final class k extends BaseTimeLineItem implements n04.d, i0 {
    public a0 A;
    public com.tencent.mm.plugin.sns.ui.widget.l B;
    public cr3.k C;
    public l1 D;
    public com.tencent.mm.plugin.sns.ad.widget.living.v E;

    /* renamed from: t, reason: collision with root package name */
    public a f367048t;

    /* renamed from: u, reason: collision with root package name */
    public SnsInfo f367049u;

    /* renamed from: v, reason: collision with root package name */
    public q84 f367050v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f367051w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f367052x = oh5.h.a(new i(this));

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f367053y = oh5.h.a(new h(this));

    /* renamed from: z, reason: collision with root package name */
    public String f367054z = "";

    public static final /* synthetic */ Activity G(k kVar) {
        SnsMethodCalculate.markStartTimeMs("access$getMActivity$p$s22868293", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        Activity activity = kVar.f159342f;
        SnsMethodCalculate.markEndTimeMs("access$getMActivity$p$s22868293", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        return activity;
    }

    public final boolean H() {
        com.tencent.mm.plugin.sns.ui.l1 l1Var;
        a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        if (!l0.Q(J())) {
            SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return false;
        }
        m2.j("AdCombineGridCardItem", "%s GridCardAd doPause", this);
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f367049u)) {
            com.tencent.mm.plugin.sns.ad.widget.living.v vVar = this.E;
            if (vVar != null) {
                vVar.g();
            }
            SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return false;
        }
        SnsInfo snsInfo = this.f367049u;
        SnsMethodCalculate.markStartTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        pp ppVar = this.f159344h;
        if (ppVar != null && (l1Var = ppVar.f160244b) != null && (a1Var = l1Var.f159688c) != null && snsInfo != null) {
            a1Var.s(snsInfo.field_snsId);
        }
        SnsMethodCalculate.markEndTimeMs("pauseStaticVideoPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        this.f367051w = false;
        SnsMethodCalculate.markEndTimeMs("doPause", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I(tu3.a r14, wq4.q84 r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tu3.k.I(tu3.a, wq4.q84):void");
    }

    public final int J() {
        TimeLineObject timeLineObject;
        r50 r50Var;
        SnsMethodCalculate.markStartTimeMs("getMContentStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        a aVar = this.f367048t;
        int i16 = (aVar == null || (timeLineObject = aVar.timeLineObject) == null || (r50Var = timeLineObject.ContentObj) == null) ? 0 : r50Var.f408747e;
        SnsMethodCalculate.markEndTimeMs("getMContentStyle", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        return i16;
    }

    public final ImageView K() {
        SnsMethodCalculate.markStartTimeMs("getMMainImage", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        ImageView imageView = (ImageView) ((oh5.n) this.f367053y).getValue();
        SnsMethodCalculate.markEndTimeMs("getMMainImage", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        return imageView;
    }

    public final ViewGroup L() {
        SnsMethodCalculate.markStartTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) this.f367052x).getValue();
        SnsMethodCalculate.markEndTimeMs("getMVideoContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        return viewGroup;
    }

    public final ViewGroup M() {
        ViewGroup viewGroup;
        SnsMethodCalculate.markStartTimeMs("getRootContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        a aVar = this.f367048t;
        if (aVar != null) {
            SnsMethodCalculate.markStartTimeMs("getContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
            viewGroup = aVar.H0;
            SnsMethodCalculate.markEndTimeMs("getContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
        } else {
            viewGroup = null;
        }
        SnsMethodCalculate.markEndTimeMs("getRootContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        return viewGroup;
    }

    @Override // mt3.i0
    public void c(String str) {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVar;
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f367049u) && (vVar = this.E) != null) {
            vVar.b();
        }
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
    }

    @Override // n04.d
    public void d(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16) {
        SnsMethodCalculate.markStartTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        if (baseViewHolder == null) {
            SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return;
        }
        if (l0.Q(J())) {
            if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f367049u)) {
                SnsMethodCalculate.markStartTimeMs("playLiveStream", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
                m2.s("AdCombineGridCardItem", "%s isAdLivingStream, gridCardAd autoPlay pos %d", this, Integer.valueOf(i16));
                e0.d().k();
                n04.g.a().e(this);
                com.tencent.mm.plugin.sns.ad.widget.living.v vVar = this.E;
                if (vVar != null) {
                    vVar.i();
                }
                SnsMethodCalculate.markEndTimeMs("playLiveStream", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            } else {
                SnsMethodCalculate.markStartTimeMs("playSightVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
                n04.g.a().d();
                m2.s("AdCombineGridCardItem", "%s GridCardAd autoPlay pos %d", this, Integer.valueOf(i16));
                SnsInfo snsInfo = this.f367049u;
                q84 q84VarA = z1.a(baseViewHolder);
                String strD = z1.d(baseViewHolder);
                a1 a1VarC = z1.c(this.f159344h);
                ViewGroup viewGroupL = L();
                String str = baseViewHolder.f159366g;
                if (snsInfo != null && q84VarA != null && viewGroupL != null) {
                    m2.s("AdCombineGridCardItem", "the sns info is " + snsInfo + " the media is " + q84VarA, null);
                    av3.h hVar = new av3.h("AdCombineGridCardItem");
                    hVar.a(viewGroupL);
                    hVar.b(q84VarA);
                    hVar.c(snsInfo);
                    hVar.d(str);
                    hVar.g(strD);
                    hVar.f(a1VarC);
                    hVar.e(4, new j(this));
                }
                a0 a0Var = this.A;
                if (a0Var != null) {
                    a0Var.m(l.f367055d);
                }
                this.f367051w = true;
                a aVar = this.f367048t;
                if (aVar != null) {
                    SnsMethodCalculate.markStartTimeMs("setForbidShowPlayBtn", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
                    aVar.I0 = false;
                    SnsMethodCalculate.markEndTimeMs("setForbidShowPlayBtn", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
                }
                SnsMethodCalculate.markEndTimeMs("playSightVideo", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            }
        }
        SnsMethodCalculate.markEndTimeMs(AssetExtension.SCENE_PLAY, "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
    }

    @Override // n04.d
    public void e() {
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        m2.j("AdCombineGridCardItem", "onUIPause", null);
        H();
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
    }

    @Override // n04.d
    public Rect getDisplayRect() {
        ViewGroup viewGroupL;
        SnsMethodCalculate.markStartTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        if (!l0.Q(J()) || (viewGroupL = L()) == null) {
            SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return null;
        }
        int[] iArr = new int[2];
        viewGroupL.getLocationOnScreen(iArr);
        int i16 = iArr[0];
        int i17 = iArr[1];
        Rect rect = new Rect(i16, i17, viewGroupL.getMeasuredWidth() + i16, viewGroupL.getMeasuredHeight() + i17);
        SnsMethodCalculate.markEndTimeMs("getDisplayRect", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        return rect;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void i(ViewStub viewStub, BaseTimeLineItem.BaseViewHolder baseViewHolder) {
        SnsMethodCalculate.markStartTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        m2.j("AdCombineGridCardItem", "AdCombineGridCardItemHolder build content is called", null);
        if (!(baseViewHolder instanceof a)) {
            m2.e("AdCombineGridCardItem", "buildContent::the holder is not type of AdCombineGridCardItemHolder!!!", null);
            SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return;
        }
        this.f367048t = (a) baseViewHolder;
        try {
            if (BaseTimeLineItem.s(baseViewHolder) != null) {
                BaseTimeLineItem.s(baseViewHolder).setLayoutResource(R.layout.ctz);
                if (!((a) baseViewHolder).f159386q) {
                    a aVar = this.f367048t;
                    if (aVar != null) {
                        View viewInflate = BaseTimeLineItem.s(baseViewHolder).inflate();
                        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                        SnsMethodCalculate.markStartTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
                        aVar.H0 = (ViewGroup) viewInflate;
                        SnsMethodCalculate.markEndTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
                    }
                    ((a) baseViewHolder).f159386q = true;
                }
            } else if (!((a) baseViewHolder).f159386q) {
                a aVar2 = this.f367048t;
                if (aVar2 != null) {
                    ViewGroup viewGroup = (ViewGroup) ((a) baseViewHolder).f159370i.findViewById(R.id.f43196n22);
                    SnsMethodCalculate.markStartTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
                    aVar2.H0 = viewGroup;
                    SnsMethodCalculate.markEndTimeMs("setContentContainer", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
                }
                ((a) baseViewHolder).f159386q = true;
            }
            ViewStub viewStub2 = (ViewStub) ((a) baseViewHolder).f159370i.findViewById(R.id.g6y);
            SnsMethodCalculate.markStartTimeMs("setComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
            ((a) baseViewHolder).J0 = viewStub2;
            SnsMethodCalculate.markEndTimeMs("setComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
            a aVar3 = (a) baseViewHolder;
            ViewStub viewStub3 = (ViewStub) ((a) baseViewHolder).f159370i.findViewById(R.id.n4i);
            SnsMethodCalculate.markStartTimeMs("setAdLivingContainerStub", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
            aVar3.K0 = viewStub3;
            SnsMethodCalculate.markEndTimeMs("setAdLivingContainerStub", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("buildContent", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
    }

    @Override // n04.d
    public void pause() {
        a0 a0Var;
        SnsMethodCalculate.markStartTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        m2.j("AdCombineGridCardItem", "pause", null);
        if (H() && (a0Var = this.A) != null) {
            a0Var.m(l.f367058g);
        }
        SnsMethodCalculate.markEndTimeMs("pause", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public void q(BaseTimeLineItem.BaseViewHolder baseViewHolder, int i16, vs vsVar, TimeLineObject timeLineObject, int i17, pp ppVar) throws Throwable {
        a aVar;
        com.tencent.mm.plugin.sns.storage.i0 i0Var;
        boolean z16;
        a1 a1VarT7;
        a0 a0Var;
        ViewStub viewStub;
        com.tencent.mm.plugin.sns.ui.l1 l1Var;
        com.tencent.mm.plugin.sns.ui.l1 l1Var2;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        if (!(baseViewHolder instanceof a)) {
            m2.j("AdCombineGridCardItem", "holder is null!", null);
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return;
        }
        if (vsVar == null || this.f159342f == null) {
            m2.e("AdCombineGridCardItem", "fillItem::the struct or mActivity is null!!!", null);
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return;
        }
        SnsInfo snsInfo = vsVar.f160842a;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return;
        }
        kotlin.jvm.internal.o.d(timeLineObject);
        r50 r50Var = timeLineObject.ContentObj;
        q84 q84Var = (r50Var == null || r50Var.f408750h.size() < 1) ? null : (q84) timeLineObject.ContentObj.f408750h.get(0);
        com.tencent.mm.plugin.sns.storage.i0 i0Var2 = snsInfo.getAdXml().adCombinedGridInfo;
        if (i0Var2 == null) {
            SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            return;
        }
        Integer numValueOf = q84Var != null ? Integer.valueOf(q84Var.f408100e) : null;
        a aVar2 = (a) baseViewHolder;
        aVar2.f159399w0 = true;
        String str = timeLineObject.Id;
        if (str == null) {
            str = "";
        }
        this.f367054z = str;
        this.f367049u = snsInfo;
        this.f367050v = q84Var;
        m2.j("AdCombineGridCardItem", "ad fillItem, gridCardAd, pos=" + i16 + ", snsId=" + this.f367054z + ", mediaType=" + numValueOf + ", hash=" + hashCode(), null);
        String str2 = aVar2.f159366g;
        ImageView imageViewK = K();
        Object tag = imageViewK != null ? imageViewK.getTag() : null;
        if (!(tag instanceof String)) {
            y0.o(K(), false);
            ImageView imageViewK2 = K();
            if (imageViewK2 != null) {
                imageViewK2.setImageDrawable(null);
            }
        } else if (x8.K0((String) tag) || !kotlin.jvm.internal.o.b(tag, this.f367054z)) {
            y0.o(K(), false);
            ImageView imageViewK3 = K();
            if (imageViewK3 != null) {
                imageViewK3.setImageDrawable(null);
            }
        }
        i0Var2.b();
        ViewGroup viewGroupM = M();
        Activity mActivity = this.f159342f;
        kotlin.jvm.internal.o.f(mActivity, "mActivity");
        this.A = new a0(viewGroupM, mActivity, this.f367049u, (ppVar == null || (l1Var2 = ppVar.f160244b) == null) ? null : l1Var2.f159688c, 0, new b(baseViewHolder), new c(this), (ppVar == null || (l1Var = ppVar.f160244b) == null) ? null : l1Var.f159689d);
        if (l0.Q(J())) {
            av3.g gVar = new av3.g("AdCombineGridCardItem");
            ViewGroup viewGroupL = L();
            SnsMethodCalculate.markStartTimeMs("container", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            gVar.f9656b = viewGroupL;
            SnsMethodCalculate.markEndTimeMs("container", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            SnsMethodCalculate.markStartTimeMs("mediaObject", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            gVar.f9658d = q84Var;
            SnsMethodCalculate.markEndTimeMs("mediaObject", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            SnsMethodCalculate.markStartTimeMs("timelineObject", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            gVar.f9657c = timeLineObject;
            SnsMethodCalculate.markEndTimeMs("timelineObject", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            SnsMethodCalculate.markStartTimeMs("snsLocalId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            gVar.f9659e = str2;
            SnsMethodCalculate.markEndTimeMs("snsLocalId", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            SnsMethodCalculate.markStartTimeMs("layout", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
            try {
                gVar.a();
            } catch (Throwable unused) {
            }
            SnsMethodCalculate.markEndTimeMs("layout", "com.tencent.mm.plugin.sns.ad.timeline.video.online.OnlineVideoLayoutBuilder");
        }
        if (this.D == null) {
            this.D = new l1();
        }
        a0 a0Var2 = this.A;
        if (a0Var2 != null) {
            aVar = aVar2;
            i0Var = i0Var2;
            z16 = true;
            a0Var2.l(i0Var2, numValueOf, snsInfo, q84Var, timeLineObject, str2, aVar2.A, this.D);
        } else {
            aVar = aVar2;
            i0Var = i0Var2;
            z16 = true;
        }
        if (this.C == null) {
            a aVar3 = this.f367048t;
            if (aVar3 != null) {
                SnsMethodCalculate.markStartTimeMs("getComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
                viewStub = aVar3.J0;
                SnsMethodCalculate.markEndTimeMs("getComplianceManagementViewStub", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$AdCombineGridCardItemHolder");
            } else {
                viewStub = null;
            }
            this.C = new cr3.k(viewStub, aVar.f159382o, false);
        }
        SnsInfo snsInfo2 = this.f367049u;
        SnsMethodCalculate.markStartTimeMs("addOnAdRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        if (snsInfo2 == null) {
            SnsMethodCalculate.markEndTimeMs("addOnAdRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        } else {
            SnsMethodCalculate.markStartTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            if ((ppVar != null ? ppVar.f160244b : null) == null || (a1VarT7 = ppVar.f160244b.f159688c) == null) {
                Activity activity = this.f159342f;
                if (activity instanceof SnsTimeLineUI) {
                    kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                    a1VarT7 = ((SnsTimeLineUI) activity).t7();
                } else {
                    a1VarT7 = null;
                }
            }
            SnsMethodCalculate.markEndTimeMs("getSnsAdStatistic", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            if (a1VarT7 != null) {
                String strV = x0.V(snsInfo2);
                if (!TextUtils.isEmpty(strV) && !kotlin.jvm.internal.o.b("0", strV)) {
                    a1VarT7.a(strV, this);
                }
            }
            SnsMethodCalculate.markEndTimeMs("addOnAdRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        }
        a0 a0Var3 = this.A;
        if (a0Var3 != null) {
            a0Var3.k(i0Var, new d(this));
        }
        if (this.B == null) {
            this.B = new g(baseViewHolder, this, this.f159342f, M());
        }
        com.tencent.mm.plugin.sns.ui.widget.l lVar = this.B;
        if (lVar != null) {
            lVar.f(this.f367049u);
        }
        if (l0.Q(J())) {
            SnsInfo snsInfo3 = this.f367049u;
            if (((snsInfo3 == null || snsInfo3.isAdForbidAutoPlay() != z16) ? false : z16) && (a0Var = this.A) != null) {
                a0Var.m(l.f367058g);
            }
        }
        aVar.f159399w0 = false;
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
    }

    @Override // n04.d
    public void stop() {
        com.tencent.mm.plugin.sns.ad.widget.living.v vVar;
        SnsMethodCalculate.markStartTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        m2.j("AdCombineGridCardItem", "%s GridCardAd stop", this);
        this.f367051w = false;
        if (com.tencent.mm.plugin.sns.ad.widget.living.v.f153980e.a(this.f367049u) && (vVar = this.E) != null) {
            vVar.f();
        }
        SnsMethodCalculate.markEndTimeMs("stop", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem
    public String w() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        return "AdCombineGridCardItem";
    }
}
