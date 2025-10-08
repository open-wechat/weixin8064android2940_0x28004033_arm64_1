package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.ListView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;

/* loaded from: classes4.dex */
public class pq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsTimeLineUI f160269d;

    public pq(SnsTimeLineUI snsTimeLineUI) {
        this.f160269d = snsTimeLineUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int headerViewsCount;
        String str;
        String str2;
        pp ppVar;
        int i16;
        String str3;
        int i17;
        String str4 = "run";
        String str5 = "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$31";
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$31");
        SnsTimeLineUI snsTimeLineUI = this.f160269d;
        if (SnsTimeLineUI.M6(snsTimeLineUI) == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$31");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        boolean z16 = snsTimeLineUI.Y1;
        SnsMethodCalculate.markEndTimeMs("access$2400", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "zeustest update onFling notify resume %s", Integer.valueOf(SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getFirstVisiblePosition() - SnsTimeLineUI.e7(snsTimeLineUI).f157757d.getHeaderViewsCount()));
            com.tencent.mm.plugin.sns.model.l4.Na().o0();
            pp ppVarG = SnsTimeLineUI.M6(snsTimeLineUI).g();
            ppVarG.getClass();
            SnsMethodCalculate.markStartTimeMs("reConverItem", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            ListView listView = ppVarG.M;
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            SnsMethodCalculate.markStartTimeMs("getHeaderViewsCount", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            int headerViewsCount2 = 1;
            if (listView != null) {
                headerViewsCount = listView.getHeaderViewsCount();
                SnsMethodCalculate.markEndTimeMs("getHeaderViewsCount", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            } else {
                SnsMethodCalculate.markEndTimeMs("getHeaderViewsCount", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
                headerViewsCount = 1;
            }
            int i18 = firstVisiblePosition - headerViewsCount;
            int lastVisiblePosition = listView.getLastVisiblePosition();
            SnsMethodCalculate.markStartTimeMs("getHeaderViewsCount", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            if (listView != null) {
                headerViewsCount2 = listView.getHeaderViewsCount();
                SnsMethodCalculate.markEndTimeMs("getHeaderViewsCount", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            } else {
                SnsMethodCalculate.markEndTimeMs("getHeaderViewsCount", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            }
            int i19 = lastVisiblePosition - headerViewsCount2;
            StringBuilder sb6 = new StringBuilder("%s reConverItem start ~ end ");
            sb6.append(i18);
            String str6 = " ";
            sb6.append(" ");
            sb6.append(i19);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", sb6.toString(), "[image-flow]");
            int count = ppVarG.f160243a.getCount();
            while (i18 <= i19 && i18 < count) {
                SnsInfo snsInfoI = ppVarG.i(i18);
                View view = (View) ppVarG.f160263u.get(Integer.valueOf(i18));
                if (view == null || snsInfoI == null || view.getTag() == null) {
                    str = str4;
                    str2 = str5;
                    ppVar = ppVarG;
                    i16 = count;
                    str3 = str6;
                    i17 = i19;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsTimeLineBaseAdapter", " passe " + i18, null);
                } else {
                    BaseTimeLineItem.BaseViewHolder baseViewHolder = (BaseTimeLineItem.BaseViewHolder) view.getTag();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineBaseAdapter", "reConverItem " + i18 + str6 + baseViewHolder.f159358c, null);
                    BaseTimeLineItem baseTimeLineItem = baseViewHolder.f159379m0;
                    vs vsVarL1 = ppVarG.h().l1(i18);
                    baseTimeLineItem.getClass();
                    SnsMethodCalculate.markStartTimeMs("quickFillItem", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
                    ppVar = ppVarG;
                    TimeLineObject timeLine = snsInfoI.getTimeLine();
                    i16 = count;
                    str3 = str6;
                    i17 = i19;
                    str = str4;
                    str2 = str5;
                    baseTimeLineItem.q(baseViewHolder, i18, vsVarL1, timeLine, baseViewHolder.f159356b, baseTimeLineItem.f159344h);
                    baseTimeLineItem.t(baseViewHolder, snsInfoI);
                    yu3.b bVar = baseTimeLineItem.f159341e;
                    if (bVar != null) {
                        bVar.c(snsInfoI);
                    }
                    BaseTimeLineItem.n(baseViewHolder, vsVarL1);
                    baseTimeLineItem.y(vsVarL1, timeLine);
                    SnsMethodCalculate.markEndTimeMs("quickFillItem", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem");
                }
                i18++;
                ppVarG = ppVar;
                count = i16;
                str6 = str3;
                i19 = i17;
                str4 = str;
                str5 = str2;
            }
            SnsMethodCalculate.markEndTimeMs("reConverItem", "com.tencent.mm.plugin.sns.ui.SnsTimeLineBaseAdapter");
            str4 = str4;
            str5 = str5;
        }
        SnsMethodCalculate.markEndTimeMs(str4, str5);
    }
}
