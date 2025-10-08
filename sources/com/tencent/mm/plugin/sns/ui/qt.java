package com.tencent.mm.plugin.sns.ui;

import android.widget.AbsListView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class qt implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUIAction f160394d;

    public qt(SnsUIAction snsUIAction) {
        this.f160394d = snsUIAction;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0324  */
    @Override // android.widget.AbsListView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onScroll(android.widget.AbsListView r38, int r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 1093
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.qt.onScroll(android.widget.AbsListView, int, int, int):void");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        rx1.f fVar;
        SnsStoryHeaderView snsStoryHeaderView;
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUIAction$3", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        SnsUIAction snsUIAction = this.f160394d;
        if (SnsUIAction.g(snsUIAction) != null) {
            SnsUIAction.g(snsUIAction).onScrollStateChanged(absListView, i16);
        }
        SnsUIAction.d(snsUIAction).d(absListView, i16);
        mt3.a1 a1Var = SnsUIAction.a(snsUIAction) instanceof SnsTimeLineUI ? ((SnsTimeLineUI) SnsUIAction.a(snsUIAction)).N : null;
        if (i16 == 0) {
            if (a1Var != null) {
                a1Var.f(true);
            }
            SnsHeader snsHeader = snsUIAction.f157766p;
            if (snsHeader != null) {
                SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.SnsHeader");
                gh ghVar = snsHeader.f157400d;
                if (ghVar != null && (snsStoryHeaderView = ghVar.f158632f) != null && !snsHeader.f157416w) {
                    SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
                    snsStoryHeaderView.a();
                    SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.view.SnsStoryHeaderView");
                }
                SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.SnsHeader");
            }
            if (SnsUIAction.a(snsUIAction) instanceof SnsTimeLineUI) {
                snsUIAction.j(snsUIAction.f157757d);
            }
            snsUIAction.B();
            if (snsUIAction.f157757d.getLastVisiblePosition() == snsUIAction.f157757d.getCount() - 1) {
                snsUIAction.h();
            }
        }
        if (a1Var != null) {
            a1Var.u(i16 == 0);
        }
        if (i16 == 2) {
            SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            snsUIAction.f157774x.e(true);
            SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        } else {
            SnsMethodCalculate.markStartTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            snsUIAction.f157774x.e(false);
            SnsMethodCalculate.markEndTimeMs("onFling", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        }
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsMethodCalculate.markStartTimeMs("reportOnScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        nz.v vVar = snsUIAction.X;
        if (vVar != null && (fVar = ((rx1.d) vVar).f350596a) != null) {
            fVar.a(absListView, i16);
        }
        SnsMethodCalculate.markEndTimeMs("reportOnScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsUIAction$3", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.SnsUIAction$3");
    }
}
