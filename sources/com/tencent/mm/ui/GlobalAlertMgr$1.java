package com.tencent.mm.ui;

import com.tencent.mm.autogen.events.GlobalAlertEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.HomeUI;

/* loaded from: classes9.dex */
class GlobalAlertMgr$1 extends IListener<GlobalAlertEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f7 f185147d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GlobalAlertMgr$1(f7 f7Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f185147d = f7Var;
        this.__eventId = 1638723793;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        dl.ah ahVar;
        final GlobalAlertEvent globalAlertEvent = (GlobalAlertEvent) iEvent;
        if (globalAlertEvent == null || (ahVar = globalAlertEvent.f51771g) == null || ahVar.f212315a == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "summeralert event is illegal event[%s]", globalAlertEvent);
        } else {
            HomeUI.ActivityStatus activityStatus = ((HomeUI) this.f185147d.f195461b).f185167p;
            HomeUI.ActivityStatus activityStatus2 = HomeUI.ActivityStatus.ACTIVITY_RESUME;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "summeralert event launcherUI isResumeStatus[%b], tid[%d]", Boolean.valueOf(activityStatus == activityStatus2), Long.valueOf(Thread.currentThread().getId()));
            f7 f7Var = this.f185147d;
            if (((HomeUI) f7Var.f195461b).f185167p == activityStatus2) {
                f7Var.f195462c = null;
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.GlobalAlertMgr$1$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalAlertMgr$1 globalAlertMgr$1 = this.f185145d;
                        globalAlertMgr$1.getClass();
                        globalAlertMgr$1.f185147d.f(globalAlertEvent.f51771g);
                    }
                });
            } else {
                f7Var.f195462c = globalAlertEvent.f51771g;
            }
        }
        return false;
    }
}
