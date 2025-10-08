package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Vibrator;
import android.text.format.DateUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class zj implements i82.h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f109302a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ rk f109303b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f109304c;

    public zj(rk rkVar, ViewGroup viewGroup) {
        this.f109303b = rkVar;
        this.f109304c = viewGroup;
    }

    @Override // i82.h
    public void a(String giftId, int i16, String str) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        com.tencent.mm.sdk.platformtools.m2.j(this.f109303b.f108129r, "on gift batch send, giftId: " + giftId + ", batchNum: " + i16, null);
        rk.C1(this.f109303b, null, giftId, i16, false, false, null, false, 113, null);
    }

    @Override // i82.h
    public void b(ViewGroup view, String giftId) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        rk rkVar = this.f109303b;
        rkVar.L = giftId;
        qb2.w6 w6Var = qb2.w6.f335063a;
        w6Var.h(giftId, false);
        if (rkVar.L != null) {
            Object obj = rkVar.K;
            if (obj instanceof Vibrator) {
                ((Vibrator) obj).vibrate(50L);
            }
        }
        z52.h hVarE = w6Var.e(giftId);
        if (hVarE != null) {
            if (hVarE.G0().size() == 0) {
                ViewGroup viewGroup = this.f109304c;
                tw4.u7.m(viewGroup.getContext(), viewGroup.getContext().getString(R.string.dja));
                rkVar.z1();
                return;
            }
            ((k82.r) ((oh5.n) rkVar.f108123l1).getValue()).c();
            rkVar.A.c(giftId, 1);
            k82.q qVar = (k82.q) ((oh5.n) rkVar.f108126p1).getValue();
            qVar.getClass();
            qVar.f287230h = hVarE;
            LinkedList linkedListG0 = hVarE.G0();
            if (linkedListG0.size() == 0) {
                qVar.a();
                return;
            }
            View view2 = qVar.f287226d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/gift/widget/GiftBatchSelectPanelWidget", "showWidget", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/finder/live/api/storage/model/FinderLiveGiftInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/gift/widget/GiftBatchSelectPanelWidget", "showWidget", "(Landroid/view/ViewGroup;Lcom/tencent/mm/plugin/finder/live/api/storage/model/FinderLiveGiftInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = qVar.f287226d;
            view3.getViewTreeObserver().addOnPreDrawListener(new k82.p(qVar, view));
            LinkedList linkedList = qVar.f287228f;
            linkedList.clear();
            linkedList.addAll(linkedListG0);
            qVar.f287229g.notifyItemRangeChanged(0, linkedList.size());
            ViewGroup.LayoutParams layoutParams = qVar.f287231i.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.leftMargin = 0;
            }
            view3.requestLayout();
            ViewGroup viewGroup2 = qVar.f287224b;
            viewGroup2.removeView(view3);
            viewGroup2.addView(view3);
        }
    }

    @Override // i82.h
    public void c(ViewGroup view, String giftId, boolean z16, z52.h hVar, boolean z17) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(giftId, "giftId");
        rk.C1(this.f109303b, view, giftId, 0, false, z16, hVar, z17, 12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    @Override // i82.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.view.ViewGroup r23, java.lang.String r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.zj.d(android.view.ViewGroup, java.lang.String):void");
    }

    @Override // i82.h
    public void f(ViewGroup view, z52.h giftInfo) {
        boolean z16;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(giftInfo, "giftInfo");
        if (this.f109302a) {
            return;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        int i16 = k4Var.L0().getInt("BATCH_SELECT_SHOW_NUM_KEY", 0);
        if (i16 > 3) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveGiftUtil", "isEnableShowBatchToastWidget: " + i16, null);
            z16 = false;
        } else {
            z16 = !DateUtils.isToday(k4Var.L0().getLong("BATCH_SELECT_SHOW_TIME_KEY", 0L));
        }
        if (z16) {
            k82.r rVar = (k82.r) ((oh5.n) this.f109303b.f108123l1).getValue();
            String field_rewardProductId = giftInfo.field_rewardProductId;
            kotlin.jvm.internal.o.f(field_rewardProductId, "field_rewardProductId");
            rVar.d(view, field_rewardProductId);
            this.f109302a = true;
            k4Var.L0().putInt("BATCH_SELECT_SHOW_NUM_KEY", k4Var.L0().getInt("BATCH_SELECT_SHOW_NUM_KEY", 0) + 1);
            k4Var.L0().putLong("BATCH_SELECT_SHOW_TIME_KEY", System.currentTimeMillis());
        }
    }
}
