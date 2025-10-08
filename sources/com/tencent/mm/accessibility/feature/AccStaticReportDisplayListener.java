package com.tencent.mm.accessibility.feature;

import com.tencent.mm.accessibility.ReportDisplayManager;
import com.tencent.mm.autogen.events.ReportScreenRecordInfoEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.er;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/accessibility/feature/AccStaticReportDisplayListener;", "Lcom/tencent/mm/sdk/event/n;", "Lcom/tencent/mm/autogen/events/ReportScreenRecordInfoEvent;", "event", "", "callback", "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class AccStaticReportDisplayListener extends n {
    public AccStaticReportDisplayListener() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(ReportScreenRecordInfoEvent event) {
        o.g(event, "event");
        DisplayReportInfo displayReportInfo = new DisplayReportInfo();
        er erVar = event.f52035g;
        displayReportInfo.setDisplayId(erVar.f212736a);
        displayReportInfo.setDisplayName(erVar.f212738c);
        displayReportInfo.setDisplayOwnerPackage(erVar.f212737b);
        displayReportInfo.setDisplayEventType(erVar.f212740e);
        ReportDisplayManager.INSTANCE.pushPutMMKVData(displayReportInfo);
        m2.j("MicroMsg.AccStaticReportDisplayListener", "[push] record mmkv: " + displayReportInfo.toXml(), null);
        return false;
    }
}
