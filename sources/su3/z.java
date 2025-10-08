package su3;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.AdSlideRecyclerView;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final Context f359225a;

    /* renamed from: b, reason: collision with root package name */
    public final c0 f359226b;

    /* renamed from: c, reason: collision with root package name */
    public final String f359227c;

    /* renamed from: d, reason: collision with root package name */
    public SnsInfo f359228d;

    /* renamed from: e, reason: collision with root package name */
    public uq3.x0 f359229e;

    /* renamed from: f, reason: collision with root package name */
    public final View f359230f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f359231g;

    /* renamed from: h, reason: collision with root package name */
    public final View f359232h;

    /* renamed from: i, reason: collision with root package name */
    public final int f359233i;

    /* renamed from: j, reason: collision with root package name */
    public final Handler f359234j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f359235k;

    /* renamed from: l, reason: collision with root package name */
    public final w f359236l;

    /* renamed from: m, reason: collision with root package name */
    public final y f359237m;

    public z(Context context, c0 mAdContext) {
        ViewGroup.LayoutParams layoutParams;
        kotlin.jvm.internal.o.g(mAdContext, "mAdContext");
        this.f359225a = context;
        this.f359226b = mAdContext;
        this.f359227c = "OverSlideLeftLogic";
        this.f359233i = is4.a.b(a3.f181960a, 16);
        this.f359234j = new Handler(Looper.getMainLooper());
        View viewG = bv3.y0.g(mAdContext.f359073b);
        this.f359230f = viewG;
        TextView textView = viewG != null ? (TextView) viewG.findViewById(R.id.qpi) : null;
        this.f359231g = textView;
        View viewFindViewById = viewG != null ? viewG.findViewById(R.id.qph) : null;
        this.f359232h = viewFindViewById;
        float fB = is4.a.b(a3.f181960a, 12);
        if (textView != null) {
            textView.setTextSize(0, fB);
        }
        Point point = mAdContext.f359079h;
        int i16 = point != null ? point.y : 0;
        int i17 = point != null ? point.x : 0;
        if (i16 > 0 && i17 > 0) {
            Object layoutParams2 = viewG != null ? viewG.getLayoutParams() : null;
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.height = i16;
                int iA = (((mAdContext.f359080i - i17) - ((viewFindViewById == null || (layoutParams = viewFindViewById.getLayoutParams()) == null) ? er3.b.a(12) : layoutParams.width)) - er3.b.a(10)) - er3.b.a(10);
                marginLayoutParams.rightMargin = iA >= 0 ? iA : 0;
                if (viewG != null) {
                    viewG.setLayoutParams(marginLayoutParams);
                }
            }
        }
        this.f359236l = new w(this);
        this.f359237m = new y(this);
    }

    public static final /* synthetic */ String a(z zVar) {
        SnsMethodCalculate.markStartTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        String str = zVar.f359227c;
        SnsMethodCalculate.markEndTimeMs("access$getTAG$p", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        return str;
    }

    public static final void b(z zVar, boolean z16) {
        String str;
        String string;
        String string2;
        SnsMethodCalculate.markStartTimeMs("access$updateTipText", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        zVar.getClass();
        SnsMethodCalculate.markStartTimeMs("updateTipText", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        m2.j(zVar.f359227c, "updateTipText, isOverSlide=" + z16, null);
        TextView textView = zVar.f359231g;
        if (textView != null) {
            String str2 = "";
            Context context = zVar.f359225a;
            if (z16) {
                uq3.x0 x0Var = zVar.f359229e;
                str = x0Var != null ? x0Var.f375056d : null;
                if (str == null || str.length() == 0) {
                    if (context != null && (string2 = context.getString(R.string.ly7)) != null) {
                        str2 = string2;
                    }
                    str = str2;
                }
                textView.setText(str);
            } else {
                uq3.x0 x0Var2 = zVar.f359229e;
                str = x0Var2 != null ? x0Var2.f375055c : null;
                if (str == null || str.length() == 0) {
                    if (context != null && (string = context.getString(R.string.ly6)) != null) {
                        str2 = string;
                    }
                    str = str2;
                }
                textView.setText(str);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateTipText", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        SnsMethodCalculate.markEndTimeMs("access$updateTipText", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
    }

    public final c0 c() {
        SnsMethodCalculate.markStartTimeMs("getMAdContext", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        SnsMethodCalculate.markEndTimeMs("getMAdContext", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        return this.f359226b;
    }

    public final void d(SnsInfo snsInfo, uq3.x0 x0Var) {
        String str;
        boolean z16;
        boolean z17;
        Context context;
        SnsMethodCalculate.markStartTimeMs("refresh", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
        this.f359228d = snsInfo;
        this.f359229e = x0Var;
        StringBuilder sb6 = new StringBuilder("refresh, overSlideJumpInfo==null?");
        sb6.append((x0Var != null ? x0Var.overSlideJumpInfo : null) == null);
        String string = sb6.toString();
        String str2 = this.f359227c;
        m2.j(str2, string, null);
        AdClickActionInfo adClickActionInfo = x0Var != null ? x0Var.overSlideJumpInfo : null;
        View view = this.f359230f;
        c0 c0Var = this.f359226b;
        if (adClickActionInfo != null) {
            AdSlideRecyclerView adSlideRecyclerView = c0Var.f359072a;
            if (adSlideRecyclerView != null) {
                adSlideRecyclerView.setTouchActionListener(this.f359237m);
            }
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                str = "refresh";
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/OverSlideLeftLogic", "refresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/adxml/AdSliderFullCardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/OverSlideLeftLogic", "refresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/adxml/AdSliderFullCardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                CardLayoutManager cardLayoutManager = c0Var.f359075d;
                if (cardLayoutManager != null && cardLayoutManager.u()) {
                    m2.j(str2, "refresh, overSlideTipLayout alpha=1", null);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Float.valueOf(1.0f));
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/OverSlideLeftLogic", "refresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/adxml/AdSliderFullCardInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/OverSlideLeftLogic", "refresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/adxml/AdSliderFullCardInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                } else {
                    m2.j(str2, "refresh, overSlideTipLayout alpha=0", null);
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(Float.valueOf(0.0f));
                    Collections.reverse(arrayList3);
                    ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/OverSlideLeftLogic", "refresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/adxml/AdSliderFullCardInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                    view.setAlpha(((Float) arrayList3.get(0)).floatValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/OverSlideLeftLogic", "refresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/adxml/AdSliderFullCardInfo;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                }
            } else {
                str = "refresh";
            }
            TextView textView = this.f359231g;
            if (textView != null) {
                String string2 = x0Var != null ? x0Var.f375055c : null;
                if ((string2 == null || string2.length() == 0) && ((context = this.f359225a) == null || (string2 = context.getString(R.string.ly6)) == null)) {
                    string2 = "";
                }
                textView.setText(string2);
            }
            b1 b1Var = c0Var.f359074c;
            if (b1Var != null) {
                SnsMethodCalculate.markStartTimeMs("setIsAutoLoopNextItem", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                z17 = false;
                b1Var.f359064f = false;
                SnsMethodCalculate.markEndTimeMs("setIsAutoLoopNextItem", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            } else {
                z17 = false;
            }
            CardLayoutManager cardLayoutManager2 = c0Var.f359075d;
            if (cardLayoutManager2 != null) {
                SnsMethodCalculate.markStartTimeMs("setInfiniteLoopMode", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                cardLayoutManager2.f154013z = z17;
                SnsMethodCalculate.markEndTimeMs("setInfiniteLoopMode", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            }
            vv3.k kVar = c0Var.f359076e;
            if (kVar != null) {
                SnsMethodCalculate.markStartTimeMs("setOverSlideTipLayout", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                kVar.f386970i = view;
                SnsMethodCalculate.markEndTimeMs("setOverSlideTipLayout", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                SnsMethodCalculate.markStartTimeMs("setOnSlideDistanceChangeListener", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                kVar.f386972k = this.f359236l;
                SnsMethodCalculate.markEndTimeMs("setOnSlideDistanceChangeListener", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                SnsMethodCalculate.markStartTimeMs("setInfiniteLoopMode", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                kVar.f386969h = false;
                SnsMethodCalculate.markEndTimeMs("setInfiniteLoopMode", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
            }
        } else {
            str = "refresh";
            AdSlideRecyclerView adSlideRecyclerView2 = c0Var.f359072a;
            if (adSlideRecyclerView2 != null) {
                adSlideRecyclerView2.setTouchActionListener(null);
            }
            if (view != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/OverSlideLeftLogic", "refresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/adxml/AdSliderFullCardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ad/timeline/item/adSlideFullCard/OverSlideLeftLogic", "refresh", "(Lcom/tencent/mm/plugin/sns/storage/SnsInfo;Lcom/tencent/mm/plugin/sns/ad/adxml/AdSliderFullCardInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            b1 b1Var2 = c0Var.f359074c;
            if (b1Var2 != null) {
                SnsMethodCalculate.markStartTimeMs("setIsAutoLoopNextItem", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
                z16 = true;
                b1Var2.f359064f = true;
                SnsMethodCalculate.markEndTimeMs("setIsAutoLoopNextItem", "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.SlideFullCardVideoPlayHelper");
            } else {
                z16 = true;
            }
            CardLayoutManager cardLayoutManager3 = c0Var.f359075d;
            if (cardLayoutManager3 != null) {
                SnsMethodCalculate.markStartTimeMs("setInfiniteLoopMode", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
                cardLayoutManager3.f154013z = z16;
                SnsMethodCalculate.markEndTimeMs("setInfiniteLoopMode", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
            }
            vv3.k kVar2 = c0Var.f359076e;
            if (kVar2 != null) {
                SnsMethodCalculate.markStartTimeMs("setOverSlideTipLayout", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                kVar2.f386970i = null;
                SnsMethodCalculate.markEndTimeMs("setOverSlideTipLayout", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                SnsMethodCalculate.markStartTimeMs("setOnSlideDistanceChangeListener", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                kVar2.f386972k = null;
                SnsMethodCalculate.markEndTimeMs("setOnSlideDistanceChangeListener", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                SnsMethodCalculate.markStartTimeMs("setInfiniteLoopMode", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
                kVar2.f386969h = true;
                SnsMethodCalculate.markEndTimeMs("setInfiniteLoopMode", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.ScaleCardLayoutHelper");
            }
        }
        SnsMethodCalculate.markEndTimeMs(str, "com.tencent.mm.plugin.sns.ad.timeline.item.adSlideFullCard.OverSlideLeftLogic");
    }
}
