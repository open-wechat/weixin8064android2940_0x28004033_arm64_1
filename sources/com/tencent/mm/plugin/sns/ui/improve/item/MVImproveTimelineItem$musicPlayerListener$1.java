package com.tencent.mm.plugin.sns.ui.improve.item;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import jz3.l2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/sns/ui/improve/item/MVImproveTimelineItem$musicPlayerListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/MusicPlayerEvent;", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MVImproveTimelineItem$musicPlayerListener$1 extends IListener<MusicPlayerEvent> {
    public MVImproveTimelineItem$musicPlayerListener$1(l2 l2Var, y yVar) {
        super(yVar);
        this.__eventId = -1155728636;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.MVImproveTimelineItem$musicPlayerListener$1");
        MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.MVImproveTimelineItem$musicPlayerListener$1");
        o.g(event, "event");
        int i16 = event.f51857g.f213155a;
        if (i16 == 0 || i16 == 1 || i16 == 2 || i16 == 3 || i16 == 4 || i16 == 7) {
            int i17 = l2.f285039p1;
            SnsMethodCalculate.markStartTimeMs("access$updatePlayIcon", "com.tencent.mm.plugin.sns.ui.improve.item.MVImproveTimelineItem");
            throw null;
        }
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.MVImproveTimelineItem$musicPlayerListener$1");
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.ui.improve.item.MVImproveTimelineItem$musicPlayerListener$1");
        return false;
    }
}
