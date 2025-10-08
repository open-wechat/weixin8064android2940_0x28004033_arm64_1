package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ListView;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class AdListView extends ListView {

    /* renamed from: d, reason: collision with root package name */
    public mt3.j0 f156459d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.model.h1 f156460e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.sns.model.g1 f156461f;

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f156462g;

    /* renamed from: h, reason: collision with root package name */
    public int f156463h;

    /* renamed from: i, reason: collision with root package name */
    public int f156464i;

    /* renamed from: m, reason: collision with root package name */
    public int f156465m;

    /* renamed from: n, reason: collision with root package name */
    public d f156466n;

    public AdListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f156462g = new HashSet();
        this.f156463h = -1;
        this.f156464i = -1;
        this.f156465m = -1;
    }

    public static String c(View view) {
        String string;
        vr3.r baseDataProvider;
        SnsMethodCalculate.markStartTimeMs("getNameFromAdItemView", "com.tencent.mm.plugin.sns.ui.AdListView");
        if (!(view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) || (baseDataProvider = ((com.tencent.mm.plugin.sns.ad.improve.base.item.a) view).getBaseDataProvider()) == null) {
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            ur3.b bVar = (ur3.b) baseDataProvider;
            sb6.append(bVar.e());
            sb6.append(" ");
            sb6.append(bVar.c());
            string = sb6.toString();
        }
        SnsMethodCalculate.markEndTimeMs("getNameFromAdItemView", "com.tencent.mm.plugin.sns.ui.AdListView");
        return string;
    }

    @Override // android.view.ViewGroup
    public void attachViewToParent(View view, int i16, ViewGroup.LayoutParams layoutParams) {
        BaseTimeLineItem.BaseViewHolder baseViewHolder;
        SnsMethodCalculate.markStartTimeMs("attachViewToParent", "com.tencent.mm.plugin.sns.ui.AdListView");
        super.attachViewToParent(view, i16, layoutParams);
        String uxinfo = "";
        if (view.getTag() != null && (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder2 = (BaseTimeLineItem.BaseViewHolder) view.getTag();
            String str = baseViewHolder2.f159358c + " " + baseViewHolder2.f159366g;
            TimeLineObject timeLineObject = baseViewHolder2.timeLineObject;
            boolean z16 = true;
            if (timeLineObject.sightFolded != 1 && timeLineObject.showFlag != 1) {
                z16 = false;
            }
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.q(timeLineObject.Id, z16);
            TimeLineObject timeLineObject2 = baseViewHolder2.timeLineObject;
            String str2 = timeLineObject2.Id;
            wq4.d8 d8Var = timeLineObject2.AppInfo;
            l0Var.r(str2, d8Var == null ? "" : d8Var.f397209d);
            l0Var.s(baseViewHolder2.f159362e);
            mt3.j0 j0Var = this.f156459d;
            if (j0Var == null || !baseViewHolder2.isAd) {
                baseViewHolder = baseViewHolder2;
            } else {
                baseViewHolder = baseViewHolder2;
                ((mt3.a1) j0Var).p(baseViewHolder2.f159358c, baseViewHolder2.f159366g, baseViewHolder2.f159364f, view, baseViewHolder2.f159362e, baseViewHolder2.snsobj, baseViewHolder2.f159356b, 1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdListView", "3childview  onAdded " + str + " count:" + getChildCount(), null);
            }
            HashSet hashSet = this.f156462g;
            if (!hashSet.contains(baseViewHolder.f159360d) && ((baseViewHolder.isAd && baseViewHolder.timeLineObject.ContentObj.f408747e == 15) || baseViewHolder.timeLineObject.ContentObj.f408747e == 18)) {
                mt3.s1.c(com.tencent.mm.plugin.sns.model.l4.ic().g1(baseViewHolder.f159360d), false, false, 0);
                hashSet.add(baseViewHolder.f159360d);
            }
            com.tencent.mm.plugin.sns.model.h1 h1Var = this.f156460e;
            if (h1Var != null) {
                ((com.tencent.mm.plugin.sns.model.w7) h1Var).c(baseViewHolder.f159358c, baseViewHolder.f159366g, baseViewHolder.timeLineObject);
            }
            com.tencent.mm.plugin.sns.model.g1 g1Var = this.f156461f;
            if (g1Var != null) {
                int i17 = baseViewHolder.f159358c;
                String str3 = baseViewHolder.f159366g;
                long j16 = baseViewHolder.f159362e;
                TimeLineObject timeLineObject3 = baseViewHolder.timeLineObject;
                boolean z17 = baseViewHolder.isAd;
                SnsMethodCalculate.markStartTimeMs("getUxInfoFromHolder", "com.tencent.mm.plugin.sns.ui.AdListView");
                SnsInfo snsInfo = baseViewHolder.f159371i0;
                if (snsInfo != null) {
                    uxinfo = snsInfo.getUxinfo();
                    SnsMethodCalculate.markEndTimeMs("getUxInfoFromHolder", "com.tencent.mm.plugin.sns.ui.AdListView");
                } else {
                    SnsMethodCalculate.markEndTimeMs("getUxInfoFromHolder", "com.tencent.mm.plugin.sns.ui.AdListView");
                }
                g1Var.b(i17, str3, j16, timeLineObject3, z17, uxinfo);
            }
            d(baseViewHolder.f159362e);
        } else if (view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) {
            c(view);
            vr3.r baseDataProvider = ((com.tencent.mm.plugin.sns.ad.improve.base.item.a) view).getBaseDataProvider();
            if (baseDataProvider != null) {
                ur3.b bVar = (ur3.b) baseDataProvider;
                int iE = bVar.e();
                String strC = bVar.c();
                String strG = bVar.g();
                long jD = bVar.d();
                TimeLineObject timeLineObjectK = bVar.k();
                SnsObject snsObjectI = bVar.i();
                int iM = bVar.m();
                SnsMethodCalculate.markStartTimeMs("isExposure", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
                vs vsVar = bVar.f375256b;
                boolean z18 = vsVar != null ? vsVar.f160860n : false;
                SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
                SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
                ADInfo aDInfoA = bVar.a();
                String str4 = aDInfoA != null ? aDInfoA.uxInfo : null;
                String str5 = str4 == null ? "" : str4;
                SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
                b(view, true, iE, strC, strG, jD, timeLineObjectK, snsObjectI, iM, z18, str5);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdListView", "attachViewToParent, provider==null", null);
            }
        }
        if (yy0.o1.G) {
            getChildCount();
        }
        SnsMethodCalculate.markEndTimeMs("attachViewToParent", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public final void b(View view, boolean z16, int i16, String str, String str2, long j16, TimeLineObject timeLineObject, SnsObject snsObject, int i17, boolean z17, String str3) {
        String str4;
        String str5;
        ?? r152;
        SnsMethodCalculate.markStartTimeMs("doOnViewAdded", "com.tencent.mm.plugin.sns.ui.AdListView");
        boolean z18 = true;
        if (timeLineObject.sightFolded != 1 && timeLineObject.showFlag != 1) {
            z18 = false;
        }
        com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
        l0Var.q(timeLineObject.Id, z18);
        String str6 = timeLineObject.Id;
        wq4.d8 d8Var = timeLineObject.AppInfo;
        l0Var.r(str6, d8Var == null ? "" : d8Var.f397209d);
        l0Var.s(j16);
        mt3.j0 j0Var = this.f156459d;
        if (j0Var == null || !z16) {
            str4 = "com.tencent.mm.plugin.sns.ui.AdListView";
            str5 = "doOnViewAdded";
            r152 = 0;
        } else {
            str5 = "doOnViewAdded";
            r152 = 0;
            str4 = "com.tencent.mm.plugin.sns.ui.AdListView";
            ((mt3.a1) j0Var).p(i16, str, z17, view, j16, snsObject, i17, 1);
        }
        HashSet hashSet = this.f156462g;
        if (!hashSet.contains(str2) && ((z16 && timeLineObject.ContentObj.f408747e == 15) || timeLineObject.ContentObj.f408747e == 18)) {
            mt3.s1.c(com.tencent.mm.plugin.sns.model.l4.ic().g1(str2), r152, r152, r152);
            hashSet.add(str2);
        }
        com.tencent.mm.plugin.sns.model.h1 h1Var = this.f156460e;
        if (h1Var != null) {
            ((com.tencent.mm.plugin.sns.model.w7) h1Var).c(i16, str, timeLineObject);
        }
        com.tencent.mm.plugin.sns.model.g1 g1Var = this.f156461f;
        if (g1Var != null) {
            g1Var.b(i16, str, j16, timeLineObject, z16, str3);
        }
        d(j16);
        SnsMethodCalculate.markEndTimeMs(str5, str4);
    }

    public final void d(long j16) {
        SnsMethodCalculate.markStartTimeMs("updateUnreadTipFaultRange", "com.tencent.mm.plugin.sns.ui.AdListView");
        com.tencent.mm.plugin.sns.model.l4.Nc().d(j16);
        SnsMethodCalculate.markEndTimeMs("updateUnreadTipFaultRange", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    @Override // android.view.ViewGroup
    public void detachViewFromParent(View view) {
        SnsMethodCalculate.markStartTimeMs("detachViewFromParent", "com.tencent.mm.plugin.sns.ui.AdListView");
        if (view.getTag() != null && (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(baseViewHolder.f159358c);
            sb6.append(" ");
            sb6.append(baseViewHolder.f159366g);
        } else if (view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) {
            c(view);
        }
        if (yy0.o1.G) {
            getChildCount();
        }
        super.detachViewFromParent(view);
        SnsMethodCalculate.markEndTimeMs("detachViewFromParent", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    @Override // android.view.ViewGroup
    public void detachViewsFromParent(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("detachViewsFromParent", "com.tencent.mm.plugin.sns.ui.AdListView");
        for (int i18 = i16; i18 < i16 + i17; i18++) {
            View childAt = getChildAt(i18);
            if (childAt.getTag() != null && (childAt.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
                BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) childAt.getTag();
                String str = baseViewHolder.f159358c + " " + baseViewHolder.f159366g;
                mt3.j0 j0Var = this.f156459d;
                if (j0Var != null && baseViewHolder.isAd) {
                    ((mt3.a1) j0Var).q(baseViewHolder.f159358c, baseViewHolder.f159366g, baseViewHolder.f159362e, 1);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdListView", "8removeView  detachViewsFromParent " + str + " count:" + getChildCount(), null);
                }
                com.tencent.mm.plugin.sns.model.h1 h1Var = this.f156460e;
                if (h1Var != null) {
                    ((com.tencent.mm.plugin.sns.model.w7) h1Var).d(baseViewHolder.f159358c, baseViewHolder.f159366g, baseViewHolder.timeLineObject);
                }
                com.tencent.mm.plugin.sns.model.g1 g1Var = this.f156461f;
                if (g1Var != null) {
                    g1Var.a(baseViewHolder.f159358c, baseViewHolder.f159366g, baseViewHolder.f159362e, baseViewHolder.timeLineObject, baseViewHolder.isAd);
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(baseViewHolder.f159358c);
                sb6.append(" ");
                sb6.append(baseViewHolder.f159366g);
            } else if (childAt instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) {
                c(childAt);
                vr3.r baseDataProvider = ((com.tencent.mm.plugin.sns.ad.improve.base.item.a) childAt).getBaseDataProvider();
                if (baseDataProvider != null) {
                    ur3.b bVar = (ur3.b) baseDataProvider;
                    int iE = bVar.e();
                    String strC = bVar.c();
                    long jD = bVar.d();
                    TimeLineObject timeLineObjectK = bVar.k();
                    SnsMethodCalculate.markStartTimeMs("doDetachViewsFromParent", "com.tencent.mm.plugin.sns.ui.AdListView");
                    mt3.j0 j0Var2 = this.f156459d;
                    if (j0Var2 != null) {
                        ((mt3.a1) j0Var2).q(iE, strC, jD, 1);
                    }
                    com.tencent.mm.plugin.sns.model.h1 h1Var2 = this.f156460e;
                    if (h1Var2 != null) {
                        ((com.tencent.mm.plugin.sns.model.w7) h1Var2).d(iE, strC, timeLineObjectK);
                    }
                    com.tencent.mm.plugin.sns.model.g1 g1Var2 = this.f156461f;
                    if (g1Var2 != null) {
                        g1Var2.a(iE, strC, jD, timeLineObjectK, true);
                    }
                    SnsMethodCalculate.markEndTimeMs("doDetachViewsFromParent", "com.tencent.mm.plugin.sns.ui.AdListView");
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdListView", "detachViewsFromParent, provider==null", null);
                }
            }
            if (yy0.o1.G) {
                getChildCount();
            }
        }
        super.detachViewsFromParent(i16, i17);
        SnsMethodCalculate.markEndTimeMs("detachViewsFromParent", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01cb  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.AdListView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void layoutChildren() {
        SnsMethodCalculate.markStartTimeMs("layoutChildren", "com.tencent.mm.plugin.sns.ui.AdListView");
        super.layoutChildren();
        SnsMethodCalculate.markEndTimeMs("layoutChildren", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.AdListView");
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (this.f156465m < 0) {
            this.f156465m = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        }
        int actionMasked = motionEvent.getActionMasked();
        int x16 = (int) motionEvent.getX();
        int y16 = (int) motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 2) {
            }
            SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.AdListView");
            return zOnInterceptTouchEvent;
        }
        this.f156464i = x16;
        this.f156463h = y16;
        int iAbs = Math.abs(x16 - this.f156464i);
        int iAbs2 = Math.abs(y16 - this.f156463h);
        if (zOnInterceptTouchEvent && iAbs > iAbs2 && iAbs2 < this.f156465m * 2) {
            zOnInterceptTouchEvent = false;
        }
        SnsMethodCalculate.markEndTimeMs("onInterceptTouchEvent", "com.tencent.mm.plugin.sns.ui.AdListView");
        return zOnInterceptTouchEvent;
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.AdListView");
        super.onLayout(z16, i16, i17, i18, i19);
        SnsMethodCalculate.markEndTimeMs("onLayout", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        BaseTimeLineItem.BaseViewHolder baseViewHolder;
        SnsMethodCalculate.markStartTimeMs("onViewAdded", "com.tencent.mm.plugin.sns.ui.AdListView");
        String uxinfo = "";
        if (view.getTag() != null && (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder2 = (BaseTimeLineItem.BaseViewHolder) view.getTag();
            String str = baseViewHolder2.f159358c + " " + baseViewHolder2.f159366g;
            TimeLineObject timeLineObject = baseViewHolder2.timeLineObject;
            boolean z16 = true;
            if (timeLineObject.sightFolded != 1 && timeLineObject.showFlag != 1) {
                z16 = false;
            }
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.q(timeLineObject.Id, z16);
            TimeLineObject timeLineObject2 = baseViewHolder2.timeLineObject;
            String str2 = timeLineObject2.Id;
            wq4.d8 d8Var = timeLineObject2.AppInfo;
            l0Var.r(str2, d8Var == null ? "" : d8Var.f397209d);
            l0Var.s(baseViewHolder2.f159362e);
            mt3.j0 j0Var = this.f156459d;
            if (j0Var == null || !baseViewHolder2.isAd) {
                baseViewHolder = baseViewHolder2;
            } else {
                baseViewHolder = baseViewHolder2;
                ((mt3.a1) j0Var).p(baseViewHolder2.f159358c, baseViewHolder2.f159366g, baseViewHolder2.f159364f, view, baseViewHolder2.f159362e, baseViewHolder2.snsobj, baseViewHolder2.f159356b, 1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdListView", "4childview  onViewAdded " + str + " count:" + getChildCount(), null);
            }
            HashSet hashSet = this.f156462g;
            if (!hashSet.contains(baseViewHolder.f159360d) && ((baseViewHolder.isAd && baseViewHolder.timeLineObject.ContentObj.f408747e == 15) || baseViewHolder.timeLineObject.ContentObj.f408747e == 18)) {
                mt3.s1.c(com.tencent.mm.plugin.sns.model.l4.ic().g1(baseViewHolder.f159360d), false, false, 0);
                hashSet.add(baseViewHolder.f159360d);
            }
            com.tencent.mm.plugin.sns.model.h1 h1Var = this.f156460e;
            if (h1Var != null) {
                ((com.tencent.mm.plugin.sns.model.w7) h1Var).c(baseViewHolder.f159358c, baseViewHolder.f159366g, baseViewHolder.timeLineObject);
            }
            com.tencent.mm.plugin.sns.model.g1 g1Var = this.f156461f;
            if (g1Var != null) {
                int i16 = baseViewHolder.f159358c;
                String str3 = baseViewHolder.f159366g;
                long j16 = baseViewHolder.f159362e;
                TimeLineObject timeLineObject3 = baseViewHolder.timeLineObject;
                boolean z17 = baseViewHolder.isAd;
                SnsMethodCalculate.markStartTimeMs("getUxInfoFromHolder", "com.tencent.mm.plugin.sns.ui.AdListView");
                SnsInfo snsInfo = baseViewHolder.f159371i0;
                if (snsInfo != null) {
                    uxinfo = snsInfo.getUxinfo();
                    SnsMethodCalculate.markEndTimeMs("getUxInfoFromHolder", "com.tencent.mm.plugin.sns.ui.AdListView");
                } else {
                    SnsMethodCalculate.markEndTimeMs("getUxInfoFromHolder", "com.tencent.mm.plugin.sns.ui.AdListView");
                }
                g1Var.b(i16, str3, j16, timeLineObject3, z17, uxinfo);
            }
            d(baseViewHolder.f159362e);
        } else if (view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) {
            c(view);
            vr3.r baseDataProvider = ((com.tencent.mm.plugin.sns.ad.improve.base.item.a) view).getBaseDataProvider();
            if (baseDataProvider != null) {
                ur3.b bVar = (ur3.b) baseDataProvider;
                int iE = bVar.e();
                String strC = bVar.c();
                String strG = bVar.g();
                long jD = bVar.d();
                TimeLineObject timeLineObjectK = bVar.k();
                SnsObject snsObjectI = bVar.i();
                int iM = bVar.m();
                SnsMethodCalculate.markStartTimeMs("isExposure", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
                vs vsVar = bVar.f375256b;
                boolean z18 = vsVar != null ? vsVar.f160860n : false;
                SnsMethodCalculate.markEndTimeMs("isExposure", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
                SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
                ADInfo aDInfoA = bVar.a();
                String str4 = aDInfoA != null ? aDInfoA.uxInfo : null;
                String str5 = str4 == null ? "" : str4;
                SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
                b(view, true, iE, strC, strG, jD, timeLineObjectK, snsObjectI, iM, z18, str5);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdListView", "onViewAdded, provider==null", null);
            }
        }
        if (yy0.o1.G) {
            getChildCount();
        }
        SnsMethodCalculate.markEndTimeMs("onViewAdded", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onViewRemoved", "com.tencent.mm.plugin.sns.ui.AdListView");
        if (view.getTag() != null && (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
            String str2 = baseViewHolder.f159358c + " " + baseViewHolder.f159366g;
            mt3.j0 j0Var = this.f156459d;
            if (j0Var != null && baseViewHolder.isAd) {
                ((mt3.a1) j0Var).q(baseViewHolder.f159358c, baseViewHolder.f159366g, baseViewHolder.f159362e, 1);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdListView", "5childview  onViewRemoved " + str2 + " count:" + getChildCount(), null);
            }
            com.tencent.mm.plugin.sns.model.h1 h1Var = this.f156460e;
            if (h1Var != null) {
                ((com.tencent.mm.plugin.sns.model.w7) h1Var).d(baseViewHolder.f159358c, baseViewHolder.f159366g, baseViewHolder.timeLineObject);
            }
            com.tencent.mm.plugin.sns.model.g1 g1Var = this.f156461f;
            if (g1Var != null) {
                g1Var.a(baseViewHolder.f159358c, baseViewHolder.f159366g, baseViewHolder.f159362e, baseViewHolder.timeLineObject, baseViewHolder.isAd);
            }
            if (baseViewHolder.timeLineObject.ContentObj.f408747e == 3) {
                SnsInfo snsInfoG1 = com.tencent.mm.plugin.sns.model.l4.ic().g1(baseViewHolder.f159360d);
                com.tencent.mm.modelstat.n0.k(com.tencent.mm.modelstat.m0.Sns, baseViewHolder.timeLineObject.statExtStr, snsInfoG1 == null ? 0 : snsInfoG1.getAdRecSrc(), pw3.x0.t0(baseViewHolder.f159362e), snsInfoG1);
            }
        } else if (view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) {
            c(view);
            vr3.r baseDataProvider = ((com.tencent.mm.plugin.sns.ad.improve.base.item.a) view).getBaseDataProvider();
            if (baseDataProvider != null) {
                ur3.b bVar = (ur3.b) baseDataProvider;
                int iE = bVar.e();
                String strC = bVar.c();
                String strG = bVar.g();
                long jD = bVar.d();
                TimeLineObject timeLineObjectK = bVar.k();
                SnsMethodCalculate.markStartTimeMs("doOnViewRemoved", "com.tencent.mm.plugin.sns.ui.AdListView");
                mt3.j0 j0Var2 = this.f156459d;
                if (j0Var2 != null) {
                    str = "doOnViewRemoved";
                    ((mt3.a1) j0Var2).q(iE, strC, jD, 1);
                } else {
                    str = "doOnViewRemoved";
                }
                com.tencent.mm.plugin.sns.model.h1 h1Var2 = this.f156460e;
                if (h1Var2 != null) {
                    ((com.tencent.mm.plugin.sns.model.w7) h1Var2).d(iE, strC, timeLineObjectK);
                }
                com.tencent.mm.plugin.sns.model.g1 g1Var2 = this.f156461f;
                if (g1Var2 != null) {
                    g1Var2.a(iE, strC, jD, timeLineObjectK, true);
                }
                if (timeLineObjectK != null && timeLineObjectK.ContentObj.f408747e == 3) {
                    SnsInfo snsInfoG12 = com.tencent.mm.plugin.sns.model.l4.ic().g1(strG);
                    com.tencent.mm.modelstat.n0.k(com.tencent.mm.modelstat.m0.Sns, timeLineObjectK.statExtStr, snsInfoG12 == null ? 0 : snsInfoG12.getAdRecSrc(), pw3.x0.t0(jD), snsInfoG12);
                }
                SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ui.AdListView");
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AdListView", "onViewRemoved, provider==null", null);
            }
        }
        if (yy0.o1.G) {
            getChildCount();
        }
        SnsMethodCalculate.markEndTimeMs("onViewRemoved", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        SnsMethodCalculate.markStartTimeMs("removeView", "com.tencent.mm.plugin.sns.ui.AdListView");
        super.removeView(view);
        if (view.getTag() != null && (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(baseViewHolder.f159358c);
            sb6.append(" ");
            sb6.append(baseViewHolder.f159366g);
        } else if (view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) {
            c(view);
        }
        if (yy0.o1.G) {
            getChildCount();
        }
        SnsMethodCalculate.markEndTimeMs("removeView", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        SnsMethodCalculate.markStartTimeMs("removeViewInLayout", "com.tencent.mm.plugin.sns.ui.AdListView");
        if (view.getTag() != null && (view.getTag() instanceof BaseTimeLineItem.BaseViewHolder)) {
            BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(baseViewHolder.f159358c);
            sb6.append(" ");
            sb6.append(baseViewHolder.f159366g);
        } else if (view instanceof com.tencent.mm.plugin.sns.ad.improve.base.item.a) {
            c(view);
        }
        if (yy0.o1.G) {
            getChildCount();
        }
        super.removeViewInLayout(view);
        SnsMethodCalculate.markEndTimeMs("removeViewInLayout", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    public void setOnDispatchTouchListener(d dVar) {
        SnsMethodCalculate.markStartTimeMs("setOnDispatchTouchListener", "com.tencent.mm.plugin.sns.ui.AdListView");
        this.f156466n = dVar;
        SnsMethodCalculate.markEndTimeMs("setOnDispatchTouchListener", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    public void setTimelineEvent(com.tencent.mm.plugin.sns.model.g1 g1Var) {
        SnsMethodCalculate.markStartTimeMs("setTimelineEvent", "com.tencent.mm.plugin.sns.ui.AdListView");
        this.f156461f = g1Var;
        SnsMethodCalculate.markEndTimeMs("setTimelineEvent", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    public void setTimelineStat(com.tencent.mm.plugin.sns.model.h1 h1Var) {
        SnsMethodCalculate.markStartTimeMs("setTimelineStat", "com.tencent.mm.plugin.sns.ui.AdListView");
        this.f156460e = h1Var;
        SnsMethodCalculate.markEndTimeMs("setTimelineStat", "com.tencent.mm.plugin.sns.ui.AdListView");
    }

    public AdListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f156462g = new HashSet();
        this.f156463h = -1;
        this.f156464i = -1;
        this.f156465m = -1;
    }

    @Override // android.view.ViewGroup
    public void detachViewFromParent(int i16) {
        SnsMethodCalculate.markStartTimeMs("detachViewFromParent", "com.tencent.mm.plugin.sns.ui.AdListView");
        if (yy0.o1.G) {
            getChildCount();
        }
        super.detachViewFromParent(i16);
        SnsMethodCalculate.markEndTimeMs("detachViewFromParent", "com.tencent.mm.plugin.sns.ui.AdListView");
    }
}
