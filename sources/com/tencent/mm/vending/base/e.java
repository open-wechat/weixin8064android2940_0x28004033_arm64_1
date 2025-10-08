package com.tencent.mm.vending.base;

import android.content.res.Resources;
import android.widget.ListView;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.SnsHeader;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.SnsUIAction;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.mr;
import com.tencent.mm.plugin.sns.ui.zq;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import pw3.x0;

/* loaded from: classes4.dex */
public class e extends z55.d {
    public e(Vending vending, f65.d dVar) {
        super(dVar);
    }

    @Override // z55.d
    public void y(Object obj, h65.j jVar) throws Resources.NotFoundException {
        mr mrVar = (mr) ((p) obj);
        mrVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onVendingDataChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$4");
        SnsTimeLineUI snsTimeLineUI = mrVar.f159950a;
        if (SnsTimeLineUI.M6(snsTimeLineUI) != null) {
            fy3.z zVarM6 = SnsTimeLineUI.M6(snsTimeLineUI);
            zVarM6.getClass();
            SnsMethodCalculate.markStartTimeMs("getPlayAnimation", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            boolean z16 = zVarM6.f234244g;
            SnsMethodCalculate.markEndTimeMs("getPlayAnimation", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            if (!z16) {
                SnsTimeLineUI.M6(snsTimeLineUI).notifyDataSetChanged();
                if (SnsTimeLineUI.e7(snsTimeLineUI).getSnsListView() != null) {
                    int iA = nk.a(snsTimeLineUI.getContext());
                    nk.h(snsTimeLineUI.getContext());
                    SnsTimeLineUI.e7(snsTimeLineUI).f157766p.getLoadingGroupHeight();
                    lk.a(snsTimeLineUI.getContext(), 44);
                    int i16 = l4.Nc().f154309q;
                    SnsTimeLineUI.e7(snsTimeLineUI).f157766p.getLoadingGroupHeight();
                    if (l4.Nc().f154309q == 0) {
                        m2.j("MicroMsg.SnsTimeLineUI", "curFetchMode == FETCH_MODE_SPECIFIC", null);
                        long j16 = SnsTimeLineUI.M6(snsTimeLineUI).j();
                        l4.Jc().u(j16, -1);
                        SnsTimeLineUI.M6(snsTimeLineUI).k().x(x0.s0(j16));
                        long jH = SnsTimeLineUI.M6(snsTimeLineUI).h(true);
                        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                        snsTimeLineUI.f157695l1 = jH;
                        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                        SnsTimeLineUI.e7(snsTimeLineUI).E(true);
                        l4.Na().o0();
                        SnsTimeLineUI.e7(snsTimeLineUI).getSnsListView().post(new zq(mrVar, iA));
                    } else if (l4.Nc().f154309q == 1) {
                        int measuredHeight = 0;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= SnsTimeLineUI.M6(snsTimeLineUI).getCount()) {
                                i17 = 0;
                                break;
                            }
                            long j17 = SnsTimeLineUI.M6(snsTimeLineUI).getItem(i17).field_snsId;
                            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                            long j18 = snsTimeLineUI.f157695l1;
                            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                            if (j17 == j18) {
                                break;
                            } else {
                                i17++;
                            }
                        }
                        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                        long j19 = snsTimeLineUI.f157695l1;
                        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
                        m2.j("MicroMsg.SnsTimeLineUI", "curFetchMode == FETCH_MODE_UP upFetchRightId:%s, rightIndex:%s", Long.valueOf(j19), Integer.valueOf(i17));
                        ListView snsListView = SnsTimeLineUI.e7(snsTimeLineUI).getSnsListView();
                        int headerViewsCount = i17 + SnsTimeLineUI.e7(snsTimeLineUI).getSnsListView().getHeaderViewsCount();
                        SnsUIAction snsUIActionE7 = SnsTimeLineUI.e7(snsTimeLineUI);
                        snsUIActionE7.getClass();
                        SnsMethodCalculate.markStartTimeMs("getHeaderHeight", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                        SnsHeader snsHeader = snsUIActionE7.f157766p;
                        if (snsHeader != null) {
                            measuredHeight = snsHeader.getMeasuredHeight();
                            SnsMethodCalculate.markEndTimeMs("getHeaderHeight", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                        } else {
                            SnsMethodCalculate.markEndTimeMs("getHeaderHeight", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                        }
                        snsListView.setSelectionFromTop(headerViewsCount, measuredHeight);
                    } else if (l4.Nc().f154309q == 2) {
                        d6 d6VarJc = l4.Jc();
                        d6VarJc.getClass();
                        SnsMethodCalculate.markStartTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        long j26 = d6VarJc.f154369i;
                        SnsMethodCalculate.markEndTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        if (j26 == 0) {
                            l4.Jc().u(SnsTimeLineUI.M6(snsTimeLineUI).j(), -1);
                        }
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onVendingDataChanged", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$4");
    }
}
