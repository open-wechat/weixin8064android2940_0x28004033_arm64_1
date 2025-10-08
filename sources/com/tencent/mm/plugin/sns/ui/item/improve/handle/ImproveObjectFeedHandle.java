package com.tencent.mm.plugin.sns.ui.item.improve.handle;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import gr1.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pw3.x0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0003J\b\u0010\u0004\u001a\u00020\u0002H\u0003J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0018\u0010\u000b\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000e\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveObjectFeedHandle;", "Lcom/tencent/mm/plugin/sns/ui/item/improve/handle/ImproveOtherTimelineItemHandle;", "Loh5/f0;", "bizUrlClick", "outsideUrlClick", "", "getContentStyle", "Landroid/view/View;", "layout", "Lcom/tencent/mm/plugin/sns/storage/SnsInfo;", "snsInfo", "postClickEvent", "", d4.COL_ID, "Ljava/lang/String;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveObjectFeedHandle extends ImproveOtherTimelineItemHandle {
    public static final ImproveObjectFeedHandle INSTANCE = new ImproveObjectFeedHandle();
    private static String id = "";

    private ImproveObjectFeedHandle() {
    }

    private final void bizUrlClick() {
        SnsMethodCalculate.markStartTimeMs("bizUrlClick", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectFeedHandle");
        SnsMethodCalculate.markEndTimeMs("bizUrlClick", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectFeedHandle");
        e eVar = e.f255482a;
        eVar.e(12076, "ClickBrandUrlFeedCount", id);
        eVar.d(12076, "BrowseMPArticleTime");
    }

    private final void outsideUrlClick() {
        SnsMethodCalculate.markStartTimeMs("outsideUrlClick", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectFeedHandle");
        SnsMethodCalculate.markEndTimeMs("outsideUrlClick", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectFeedHandle");
        e eVar = e.f255482a;
        eVar.e(12076, "ClickNotBrandUrlFeedCount", id);
        eVar.d(12076, "BrowseExternalArticleTime");
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public int getContentStyle() {
        SnsMethodCalculate.markStartTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectFeedHandle");
        SnsMethodCalculate.markEndTimeMs("getContentStyle", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectFeedHandle");
        return 3;
    }

    @Override // com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveOtherTimelineItemHandle
    public void postClickEvent(View layout, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("postClickEvent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectFeedHandle");
        o.g(layout, "layout");
        o.g(snsInfo, "snsInfo");
        super.postClickEvent(layout, snsInfo);
        String strT0 = x0.t0(snsInfo.field_snsId);
        o.f(strT0, "longToString(...)");
        id = strT0;
        if (x8.K0(snsInfo.getTimeLine().publicUserName)) {
            outsideUrlClick();
        } else {
            bizUrlClick();
        }
        SnsMethodCalculate.markEndTimeMs("postClickEvent", "com.tencent.mm.plugin.sns.ui.item.improve.handle.ImproveObjectFeedHandle");
    }
}
