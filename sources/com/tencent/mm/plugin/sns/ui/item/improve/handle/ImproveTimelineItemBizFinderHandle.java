package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import fg0.n;
import fg0.o;
import java.util.LinkedList;
import kotlin.Metadata;
import nf0.h;
import nf0.i;
import pq3.g3;
import pq3.v3;
import pq3.w3;
import rd5.t0;
import rj2.p;
import w00.e;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u000f\u0010\u0010J0\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveTimelineItemBizFinderHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveTimelineItemBizHandle;", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "info", "Landroid/view/View;", "view", "", "oldExposedId", "newExposedId", "", "isExposed", "Loh5/f0;", "onViewExposed", "snsinfo", "karaExposedEvent", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveTimelineItemBizFinderHandle extends ImproveTimelineItemBizHandle {
    public final void karaExposedEvent(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("karaExposedEvent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemBizFinderHandle");
        if (snsInfo != null) {
            String str = snsInfo.getTimeLine().Location != null ? snsInfo.getTimeLine().Location.f401272f : "";
            LinkedList linkedList = snsInfo.getTimeLine().ContentObj.f408750h;
            if (snsInfo.isPhoto() && !snsInfo.isAd() && linkedList != null) {
                linkedList.size();
            }
            String userName = snsInfo.getUserName();
            String snsId = snsInfo.getSnsId();
            int typeFlag = snsInfo.getTypeFlag();
            boolean zIsWsFold = snsInfo.isWsFold();
            snsInfo.toString();
            h hVar = i.f310821a;
            if (hVar != null) {
                ((t0) t0.f344539d).q(new n((o) hVar, snsId, zIsWsFold, str, typeFlag, userName), "KaraEvent");
            }
        }
        SnsMethodCalculate.markEndTimeMs("karaExposedEvent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemBizFinderHandle");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemBizHandle
    public void onViewExposed(SnsInfo info, View view, long j16, long j17, boolean z16) {
        v3 v3Var;
        SnsMethodCalculate.markStartTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemBizFinderHandle");
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(view, "view");
        boolean zC = g3.f329942a.c(info.getLocalid());
        m2.j("MicroMsg.Improve.ImproveTimelineItemBizHandle", "ImproveTimelineItemBizFinderHandle isExposed:" + z16 + " show:" + zC, null);
        if (z16 && zC) {
            e eVar = (e) n0.c(e.class);
            long j18 = info.field_snsId;
            long j19 = info.localid;
            String localid = info.getLocalid();
            SnsMethodCalculate.markStartTimeMs("getFinderPostData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            if (localid == null) {
                SnsMethodCalculate.markEndTimeMs("getFinderPostData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
                v3Var = null;
            } else {
                v3Var = (v3) g3.f329943b.get(localid);
                SnsMethodCalculate.markEndTimeMs("getFinderPostData", "com.tencent.mm.plugin.sns.SnsFinderPostManager");
            }
            ((p) eVar).vb(false, j18, "", j19, (v3Var != null ? v3Var.b() : null) == w3.f330106f, false);
        }
        if (z16) {
            karaExposedEvent(info);
        }
        SnsMethodCalculate.markEndTimeMs("onViewExposed", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveTimelineItemBizFinderHandle");
    }
}
