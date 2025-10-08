package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.widget.ListView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public class vu implements lm {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsUserUI f160874a;

    public vu(SnsUserUI snsUserUI) {
        this.f160874a = snsUserUI;
    }

    public void a() throws Resources.NotFoundException {
        int measuredHeight;
        int iIntValue;
        SnsMethodCalculate.markStartTimeMs("onLoadDataFinish", "com.tencent.mm.plugin.sns.ui.SnsUserUI$10");
        SnsUserUI snsUserUI = this.f160874a;
        if (SnsUserUI.K6(snsUserUI) != null && SnsUserUI.K6(snsUserUI).M()) {
            if (SnsUserUI.K6(snsUserUI).getCount() == 0) {
                SnsMethodCalculate.markStartTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                snsUserUI.Y6();
                SnsMethodCalculate.markEndTimeMs("access$2000", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            } else {
                SnsMethodCalculate.markStartTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                snsUserUI.X6();
                SnsMethodCalculate.markEndTimeMs("access$2100", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            }
            SnsUIAction snsUIActionT6 = SnsUserUI.T6(snsUserUI);
            snsUIActionT6.getClass();
            SnsMethodCalculate.markStartTimeMs("getHeaderHeight", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            SnsHeader snsHeader = snsUIActionT6.f157766p;
            if (snsHeader != null) {
                measuredHeight = snsHeader.getMeasuredHeight();
                SnsMethodCalculate.markEndTimeMs("getHeaderHeight", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
            } else {
                SnsMethodCalculate.markEndTimeMs("getHeaderHeight", "com.tencent.mm.plugin.sns.ui.SnsUIAction");
                measuredHeight = 0;
            }
            int i16 = com.tencent.mm.plugin.sns.model.s5.f154916d;
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            int i17 = snsUserUI.G;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            if (i17 == 0) {
                SnsUserUI.T6(snsUserUI).getSnsListView().setSelectionFromTop(SnsUserUI.T6(snsUserUI).getSnsListView().getHeaderViewsCount(), com.tencent.mm.ui.lk.a(snsUserUI.getContext(), 90) + com.tencent.mm.ui.nk.h(snsUserUI.getContext()) + com.tencent.mm.ui.nk.a(snsUserUI.getContext()));
            } else {
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                int i18 = snsUserUI.G;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
                if (i18 == 1 && com.tencent.mm.plugin.sns.model.s5.f154915c != 0) {
                    ListView snsListView = SnsUserUI.T6(snsUserUI).getSnsListView();
                    mm mmVarK6 = SnsUserUI.K6(snsUserUI);
                    long j16 = com.tencent.mm.plugin.sns.model.s5.f154915c;
                    mmVarK6.getClass();
                    SnsMethodCalculate.markStartTimeMs("findListPositionBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    int i19 = 0;
                    while (true) {
                        ArrayList arrayList = (ArrayList) mmVarK6.f234103e;
                        if (i19 >= arrayList.size()) {
                            i19 = 0;
                            break;
                        }
                        SnsInfo snsInfo = (SnsInfo) arrayList.get(i19);
                        if (snsInfo != null && snsInfo.field_snsId == j16) {
                            break;
                        } else {
                            i19++;
                        }
                    }
                    Iterator it = ((HashMap) mmVarK6.f234106h).entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            iIntValue = 0;
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((Integer) entry.getValue()).intValue() >= i19) {
                            iIntValue = ((Integer) entry.getKey()).intValue();
                            break;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsphotoAdapter", "dataPos:%s, displayPos:%s", Integer.valueOf(i19), Integer.valueOf(iIntValue));
                    SnsMethodCalculate.markEndTimeMs("findListPositionBySnsId", "com.tencent.mm.plugin.sns.ui.SnsSelfAdapter");
                    snsListView.setSelectionFromTop(iIntValue + SnsUserUI.T6(snsUserUI).getSnsListView().getHeaderViewsCount(), measuredHeight + com.tencent.mm.plugin.sns.model.s5.f154916d);
                }
            }
            SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            snsUserUI.H = false;
            SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
            com.tencent.mm.plugin.sns.model.s5.f154916d = 0;
            com.tencent.mm.plugin.sns.model.s5.f154915c = 0L;
        }
        SnsMethodCalculate.markEndTimeMs("onLoadDataFinish", "com.tencent.mm.plugin.sns.ui.SnsUserUI$10");
    }
}
