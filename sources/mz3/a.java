package mz3;

import com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public static final void a(a aVar, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$addUploadSight", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        aVar.getClass();
        SnsMethodCalculate.markStartTimeMs("addUploadSight", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        VideoExportStateView.c().put(str, Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("addUploadSight", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        SnsMethodCalculate.markEndTimeMs("access$addUploadSight", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
    }

    public final int b(String str) {
        SnsMethodCalculate.markStartTimeMs("getPublishProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("getPublishProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
            return 0;
        }
        Integer num = (Integer) VideoExportStateView.c().get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        SnsMethodCalculate.markEndTimeMs("getPublishProgress", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        return iIntValue;
    }

    public final boolean c(String localIdStr) {
        SnsMethodCalculate.markStartTimeMs("isPublish", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        o.g(localIdStr, "localIdStr");
        boolean zContainsKey = VideoExportStateView.c().containsKey(localIdStr);
        SnsMethodCalculate.markEndTimeMs("isPublish", "com.tencent.mm.plugin.sns.ui.improve.item.header.view.VideoExportStateView$Companion");
        return zContainsKey;
    }
}
