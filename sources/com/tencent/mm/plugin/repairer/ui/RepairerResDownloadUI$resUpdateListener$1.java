package com.tencent.mm.plugin.repairer.ui;

import ah0.v;
import cl3.b4;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.vfs.w6;
import dl.s2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/plugin/repairer/ui/RepairerResDownloadUI$resUpdateListener$1", "Lcom/tencent/mm/sdk/event/IListener;", "Lcom/tencent/mm/autogen/events/CheckResUpdateCacheFileEvent;", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class RepairerResDownloadUI$resUpdateListener$1 extends IListener<CheckResUpdateCacheFileEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerResDownloadUI f148739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepairerResDownloadUI$resUpdateListener$1(RepairerResDownloadUI repairerResDownloadUI, b0 b0Var) {
        super(b0Var);
        this.f148739d = repairerResDownloadUI;
        this.__eventId = 905296653;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        o.g(event, "event");
        RepairerResDownloadUI repairerResDownloadUI = this.f148739d;
        repairerResDownloadUI.e.append("========================\n");
        StringBuilder sb6 = new StringBuilder("type:");
        s2 s2Var = event.f51400g;
        sb6.append(s2Var != null ? Integer.valueOf(s2Var.f214046a) : null);
        sb6.append(" subtype:");
        sb6.append(s2Var != null ? Integer.valueOf(s2Var.f214047b) : null);
        sb6.append(" version:");
        sb6.append(s2Var != null ? Integer.valueOf(s2Var.f214049d) : null);
        sb6.append(" updated:");
        sb6.append(s2Var != null ? Boolean.valueOf(s2Var.f214050e) : null);
        sb6.append(" fileSize:");
        sb6.append(w6.l(s2Var != null ? s2Var.f214048c : null));
        sb6.append('\n');
        repairerResDownloadUI.e.append(sb6.toString());
        v.V(new b4(repairerResDownloadUI));
        return false;
    }
}
