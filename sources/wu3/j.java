package wu3;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.OverScrollRecyclerView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import iv3.e6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class j extends ry3.v implements mt3.i0 {
    public int A;
    public final h B;

    /* renamed from: p, reason: collision with root package name */
    public final SnsInfo f417410p;

    /* renamed from: q, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.listener.i f417411q;

    /* renamed from: r, reason: collision with root package name */
    public final mt3.a1 f417412r;

    /* renamed from: s, reason: collision with root package name */
    public final Activity f417413s;

    /* renamed from: t, reason: collision with root package name */
    public final int f417414t;

    /* renamed from: u, reason: collision with root package name */
    public final k0 f417415u;

    /* renamed from: v, reason: collision with root package name */
    public e6 f417416v;

    /* renamed from: w, reason: collision with root package name */
    public ViewGroup f417417w;

    /* renamed from: x, reason: collision with root package name */
    public OverScrollRecyclerView f417418x;

    /* renamed from: y, reason: collision with root package name */
    public ViewStub f417419y;

    /* renamed from: z, reason: collision with root package name */
    public final Handler f417420z;

    public j(TimeLineObject timeLineObject, SnsInfo snsInfo, com.tencent.mm.plugin.sns.ui.listener.i iVar, mt3.a1 a1Var, Activity mActivity, int i16) {
        kotlin.jvm.internal.o.g(mActivity, "mActivity");
        this.f417410p = snsInfo;
        this.f417411q = iVar;
        this.f417412r = a1Var;
        this.f417413s = mActivity;
        this.f417414t = i16;
        this.f417415u = new k0(1);
        this.f417420z = new Handler(Looper.getMainLooper());
        this.B = new h();
    }

    @Override // mt3.i0
    public void c(String str) {
        SnsMethodCalculate.markStartTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        m2.j("AdLookbookCardDetailItem", "onAdRemoved, snsId=" + str, null);
        this.f417415u.f();
        SnsMethodCalculate.markEndTimeMs("onAdRemoved", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
    }

    @Override // ry3.v
    public void d(View view, View view2) {
        SnsMethodCalculate.markStartTimeMs("initView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        m2.j("AdLookbookCardDetailItem", "initView, snsId=" + pw3.x0.y0(this.f417410p), null);
        if (view == null || view2 == null || this.f417412r == null) {
            m2.e("AdLookbookCardDetailItem", "initView, params err", null);
        }
        this.f350793f = view;
        this.f350794g = view2;
        this.f417417w = view != null ? (ViewGroup) view.findViewById(R.id.iqu) : null;
        this.f417418x = view != null ? (OverScrollRecyclerView) view.findViewById(R.id.iqv) : null;
        this.f417419y = view != null ? (ViewStub) view.findViewById(R.id.qlu) : null;
        ViewStub viewStub = view != null ? (ViewStub) view.findViewById(R.id.f43293ty2) : null;
        this.f417415u.g(new t(this.f417413s, this.f417412r, this.f417418x, this.f417417w, view2 instanceof ViewGroup ? (ViewGroup) view2 : null, this.f417419y, view != null ? (ImageView) view.findViewById(R.id.f42117rw0) : null, viewStub), new au3.n(this.f417413s, this.f417414t, this.f417412r, null, null), this.B);
        SnsMethodCalculate.markEndTimeMs("initView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
    }

    @Override // ry3.v
    public void e(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        super.e(configuration);
        m2.j("AdLookbookCardDetailItem", "onConfigurationChanged, snsId=" + pw3.x0.y0(this.f417410p), null);
        l(k0.E.b(this.f417413s, this.f350799o, 1));
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
    }

    @Override // ry3.v
    public void g() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        super.g();
        m2.j("AdLookbookCardDetailItem", "onPause", null);
        k0 k0Var = this.f417415u;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("pausePlayByActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        k0Var.l(false);
        s0 s0Var = k0Var.f417435o;
        if (s0Var != null) {
            s0Var.d();
        }
        SnsMethodCalculate.markEndTimeMs("pausePlayByActivity", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        e6 e6Var = this.f417416v;
        if (e6Var != null) {
            e6Var.b();
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
    }

    @Override // ry3.v
    public void i() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        super.i();
        this.f417420z.removeCallbacksAndMessages(null);
        k0 k0Var = this.f417415u;
        k0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onStopPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        m2.j("AdLookbookLogic", "onStopPlay", null);
        k0Var.f417430j.removeCallbacksAndMessages(null);
        SnsMethodCalculate.markEndTimeMs("onStopPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic");
        k0Var.k();
        m2.j("AdLookbookCardDetailItem", "onUIDestroy, snsId=" + pw3.x0.y0(this.f417410p), null);
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
    }

    @Override // ry3.v
    public void j() throws Resources.NotFoundException {
        mt3.a1 a1Var;
        SnsMethodCalculate.markStartTimeMs("refreshView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        SnsInfo snsInfo = this.f417410p;
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
            return;
        }
        m2.j("AdLookbookCardDetailItem", "refreshView, snsId=" + pw3.x0.y0(snsInfo), null);
        SnsMethodCalculate.markStartTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        String strV = pw3.x0.V(snsInfo);
        if (!TextUtils.isEmpty(strV) && !kotlin.jvm.internal.o.b("0", strV) && (a1Var = this.f417412r) != null) {
            a1Var.a(strV, this);
        }
        SnsMethodCalculate.markEndTimeMs("addOnRemovedListener", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        SnsMethodCalculate.markStartTimeMs("refreshOtherComponent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        if (snsInfo == null) {
            SnsMethodCalculate.markEndTimeMs("refreshOtherComponent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        } else {
            if (this.f417416v == null && snsInfo.isPatAd()) {
                m2.j("AdLookbookCardDetailItem", "create adSocialPatLogic", null);
                this.f417416v = new e6(this.f417414t);
            }
            e6 e6Var = this.f417416v;
            if (e6Var != null) {
                e6Var.a(this.f417413s, this.f350796i, com.tencent.mm.plugin.sns.storage.g1.a(snsInfo.getSnsId()), this.f417412r, this.f417411q, null);
            }
            SnsMethodCalculate.markEndTimeMs("refreshOtherComponent", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        }
        s sVarB = k0.E.b(this.f417413s, this.f350799o, 1);
        this.f417415u.i(snsInfo, sVarB, this.A, l(sVarB));
        Handler handler = this.f417420z;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new i(this, snsInfo), 600L);
        SnsMethodCalculate.markEndTimeMs("refreshView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    @Override // ry3.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.sns.storage.SnsInfo k(com.tencent.mm.plugin.sns.storage.SnsInfo r7) {
        /*
            r6 = this;
            java.lang.String r0 = "resetSnsInfoLikeFlag"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            iv3.e6 r2 = r6.f417416v
            if (r2 != 0) goto L10
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        L10:
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatLogic"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r3)
            iv3.c6 r4 = r2.f272787a
            if (r4 == 0) goto L23
            com.tencent.mm.plugin.sns.storage.SnsInfo r5 = r2.f272788b
            boolean r4 = r4.n(r5)
            r5 = 1
            if (r4 != r5) goto L23
            goto L24
        L23:
            r5 = 0
        L24:
            if (r5 == 0) goto L55
            iv3.c6 r2 = r2.f272787a
            if (r2 == 0) goto L50
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialPatComponent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r4)
            com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView r2 = r2.f272746s
            if (r2 != 0) goto L37
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r4)
            goto L51
        L37:
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdSocialAttitudeView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r5)
            if (r7 == 0) goto L49
            com.tencent.mm.plugin.sns.storage.SnsInfo r2 = r2.f153675u
            if (r2 == 0) goto L49
            int r2 = r2.getLikeFlag()
            r7.setLikeFlag(r2)
        L49:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r4)
            goto L51
        L50:
            r7 = 0
        L51:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r3)
            goto L58
        L55:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r3)
        L58:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.j.k(com.tencent.mm.plugin.sns.storage.SnsInfo):com.tencent.mm.plugin.sns.storage.SnsInfo");
    }

    public final boolean l(s sVar) {
        boolean z16;
        int i16;
        boolean z17;
        int color;
        int color2;
        SnsMethodCalculate.markStartTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        m2.j("AdLookbookCardDetailItem", "adjustContentContainerLayout, snsId=" + pw3.x0.y0(this.f417410p), null);
        ViewGroup viewGroup = (ViewGroup) this.f350796i.findViewById(R.id.n_6);
        ViewGroup viewGroup2 = (ViewGroup) this.f350796i.findViewById(R.id.afc);
        View view = this.f350793f;
        View viewFindViewById = view != null ? view.findViewById(R.id.iqw) : null;
        PBool pBool = new PBool();
        r rVar = k0.E;
        int iD = rVar.d(this.f417413s, this.f350799o, this.f417414t, sVar, pBool);
        boolean zE = rVar.e(this.f417413s);
        if (viewFindViewById == null) {
            z16 = false;
            i16 = iD;
        } else if (pBool.value || zE) {
            z16 = false;
            i16 = iD;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            View view2 = viewFindViewById;
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardDetailItem", "adjustContentContainerLayout", "(Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic$ItemSize;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardDetailItem", "adjustContentContainerLayout", "(Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic$ItemSize;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            SnsMethodCalculate.markStartTimeMs("getMaskBackground", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$Companion");
            if (oj.C()) {
                color = Color.parseColor("#00191919");
                color2 = Color.parseColor("#FF191919");
            } else {
                color = Color.parseColor("#00FFFFFF");
                color2 = Color.parseColor("#FFFFFFFF");
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{color, color2});
            gradientDrawable.setGradientType(0);
            SnsMethodCalculate.markEndTimeMs("getMaskBackground", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$Companion");
            viewFindViewById.setBackground(gradientDrawable);
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            View view3 = viewFindViewById;
            z16 = false;
            i16 = iD;
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardDetailItem", "adjustContentContainerLayout", "(Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic$ItemSize;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookCardDetailItem", "adjustContentContainerLayout", "(Lcom/tencent/mm/plugin/sns/ad/timeline/item/lookbookcard/AdLookbookLogic$ItemSize;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i17 = i16;
        if (this.A != i17) {
            rVar.a(this.f417417w, viewGroup, viewGroup2, null, i17, this.f417414t);
            z17 = true;
        } else {
            z17 = z16;
        }
        this.A = i17;
        m2.j("AdLookbookCardDetailItem", "initView, inLargeWindow=" + this.f350799o + ", displayW=" + this.A + ", isChanged=" + z17, null);
        SnsMethodCalculate.markEndTimeMs("adjustContentContainerLayout", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardDetailItem");
        return z17;
    }
}
