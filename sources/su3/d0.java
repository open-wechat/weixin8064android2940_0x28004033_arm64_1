package su3;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.AdFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;

/* loaded from: classes4.dex */
public final class d0 implements com.tencent.mm.plugin.sns.ui.b {

    /* renamed from: a */
    public final Context f359081a;

    /* renamed from: b */
    public SnsInfo f359082b;

    /* renamed from: c */
    public final AdFrameLayout f359083c;

    /* renamed from: d */
    public final FrameLayout f359084d;

    /* renamed from: e */
    public final s0 f359085e;

    /* JADX WARN: Multi-variable type inference failed */
    public d0(Context mContext, int i16, ViewGroup recycleViewContainer, View itemRootView, mt3.a1 a1Var, au3.n nVar, AdSlideRecyclerView adSlideRecyclerView, vv3.h hVar) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(recycleViewContainer, "recycleViewContainer");
        kotlin.jvm.internal.o.g(itemRootView, "itemRootView");
        this.f359081a = mContext;
        s0 s0Var = new s0(mContext, i16, recycleViewContainer, itemRootView, nVar, adSlideRecyclerView, hVar);
        this.f359085e = s0Var;
        ViewStub viewStub = (ViewStub) itemRootView.findViewById(R.id.rb7);
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        this.f359084d = viewInflate instanceof FrameLayout ? (FrameLayout) viewInflate : null;
        ViewStub viewStub2 = (ViewStub) itemRootView.findViewById(R.id.rb5);
        KeyEvent.Callback callbackInflate = viewStub2 != null ? viewStub2.inflate() : null;
        AdFrameLayout adFrameLayout = callbackInflate instanceof AdFrameLayout ? (AdFrameLayout) callbackInflate : null;
        this.f359083c = adFrameLayout;
        SnsMethodCalculate.markStartTimeMs("createContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        if (adFrameLayout == null) {
            SnsMethodCalculate.markEndTimeMs("createContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        } else {
            s0Var.f359139h = adFrameLayout;
            s0Var.f359140i = (FrameLayout) adFrameLayout.findViewById(R.id.rbv);
            s0Var.f359141j = (FrameLayout) adFrameLayout.findViewById(R.id.raf);
            s0Var.f359142k = (ImageView) adFrameLayout.findViewById(R.id.rag);
            s0Var.f359157z = new t(s0Var.f359132a, s0Var.f359133b, (ViewGroup) adFrameLayout.findViewById(R.id.rb4), s0Var.f359136e, s0Var.f359137f, s0Var.f359138g);
            SnsMethodCalculate.markEndTimeMs("createContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        }
        SnsMethodCalculate.markStartTimeMs("listenDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
        try {
            if (mContext instanceof androidx.lifecycle.y) {
                ((androidx.lifecycle.y) mContext).getLifecycle().a(new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic$listenDestroy$1$1
                    @Override // androidx.lifecycle.f, androidx.lifecycle.h
                    public void onDestroy(y owner) {
                        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic$listenDestroy$1$1");
                        o.g(owner, "owner");
                        m2.j("SlideFullCardBreakFrameLogic", "onDestroy", null);
                        this.f153484d.c();
                        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic$listenDestroy$1$1");
                    }
                });
            }
        } catch (Throwable th6) {
            pw3.p.c("SlideFullCardBreakFrameLogic_listenDestroy", th6);
        }
        SnsMethodCalculate.markEndTimeMs("listenDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
    }

    public final void a(SnsInfo snsInfo) {
        ADXml adXml;
        uq3.x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("bindData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
        if (!uq3.w0.f375043c.a(snsInfo)) {
            m2.j("SlideFullCardBreakFrameLogic", "bindData, snsInfo is not slideItemProduct type", null);
            c();
            SnsMethodCalculate.markEndTimeMs("bindData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
            return;
        }
        boolean zO = pw3.l0.O(snsInfo, this.f359082b);
        s0 s0Var = this.f359085e;
        if (zO) {
            s0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("initScope", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            kotlinx.coroutines.x0 x0Var2 = s0Var.f359151t;
            if (x0Var2 != null) {
                kotlinx.coroutines.y0.c(x0Var2, null);
            }
            s0Var.f359151t = kotlinx.coroutines.y0.b();
            SnsMethodCalculate.markEndTimeMs("initScope", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
            d();
            StringBuilder sb6 = new StringBuilder("bindData, same snsInfo");
            sb6.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
            m2.j("SlideFullCardBreakFrameLogic", sb6.toString(), null);
            SnsMethodCalculate.markEndTimeMs("bindData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
            return;
        }
        this.f359082b = snsInfo;
        s0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("initScope", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        kotlinx.coroutines.x0 x0Var3 = s0Var.f359151t;
        if (x0Var3 != null) {
            kotlinx.coroutines.y0.c(x0Var3, null);
        }
        s0Var.f359151t = kotlinx.coroutines.y0.b();
        SnsMethodCalculate.markEndTimeMs("initScope", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        SnsMethodCalculate.markStartTimeMs("bindData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        s0Var.f359144m = snsInfo;
        s0Var.f359145n = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null || (x0Var = adXml.adSliderFullCardInfo) == null) ? null : x0Var.f375057e;
        s0Var.f359143l = false;
        t tVar = s0Var.f359157z;
        if (tVar != null) {
            SnsMethodCalculate.markStartTimeMs("bindSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
            tVar.f359174p = snsInfo;
            SnsMethodCalculate.markEndTimeMs("bindSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideProductItemViewLogic");
        }
        SnsMethodCalculate.markEndTimeMs("bindData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        d();
        AdFrameLayout adFrameLayout = this.f359083c;
        if (adFrameLayout != null) {
            adFrameLayout.setNotifyConfigurationChangedCallback(this);
        }
        s0Var.h();
        StringBuilder sb7 = new StringBuilder("bindData, snsInfo is not same, snsId is ");
        sb7.append(pw3.x0.t0(snsInfo != null ? snsInfo.field_snsId : 0L));
        m2.j("SlideFullCardBreakFrameLogic", sb7.toString(), null);
        SnsMethodCalculate.markEndTimeMs("bindData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
    }

    public final void b(int i16) {
        ADXml adXml;
        SnsMethodCalculate.markStartTimeMs("notifyBindCurrentProductViewData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
        if (!uq3.w0.f375043c.a(this.f359082b)) {
            m2.j("SlideFullCardBreakFrameLogic", "notifyBindCurrentProductViewData, is not slideItemProduct type", null);
            SnsMethodCalculate.markEndTimeMs("notifyBindCurrentProductViewData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
            return;
        }
        SnsInfo snsInfo = this.f359082b;
        uq3.x0 x0Var = (snsInfo == null || (adXml = snsInfo.getAdXml()) == null) ? null : adXml.adSliderFullCardInfo;
        if (x0Var == null) {
            SnsMethodCalculate.markEndTimeMs("notifyBindCurrentProductViewData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getCardPosition", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        int i17 = i16 % x0Var.f375053a;
        SnsMethodCalculate.markEndTimeMs("getCardPosition", "com.tencent.mm.plugin.sns.ad.adxml.AdSliderFullCardInfo");
        s0 s0Var = this.f359085e;
        s0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("notifyBindCurrentProductViewData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        kotlinx.coroutines.x0 x0Var2 = s0Var.f359151t;
        if (x0Var2 != null) {
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            kotlinx.coroutines.l.d(x0Var2, kotlinx.coroutines.internal.b0.f293133a, null, new o0(s0Var, i17, null), 2, null);
        }
        SnsMethodCalculate.markEndTimeMs("notifyBindCurrentProductViewData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameUICtrl");
        SnsMethodCalculate.markEndTimeMs("notifyBindCurrentProductViewData", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
        try {
            FrameLayout frameLayout = this.f359084d;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            AdFrameLayout adFrameLayout = this.f359083c;
            if (adFrameLayout != null) {
                adFrameLayout.setVisibility(8);
            }
            this.f359085e.n();
            m2.j("SlideFullCardBreakFrameLogic", "reset", null);
        } catch (Throwable th6) {
            pw3.p.c("SlideFullCardBreakFrameLogic_reset", th6);
        }
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardBreakFrameLogic");
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: su3.d0.d():void");
    }
}
