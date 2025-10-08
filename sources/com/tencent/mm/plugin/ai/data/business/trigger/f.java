package com.tencent.mm.plugin.ai.data.business.trigger;

import com.tencent.mm.autogen.events.KvReportEvent;

/* loaded from: classes9.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ KvReportEvent f70300d;

    /* renamed from: e */
    public final /* synthetic */ FinderTrigger$3 f70301e;

    public f(FinderTrigger$3 finderTrigger$3, KvReportEvent kvReportEvent) {
        this.f70301e = finderTrigger$3;
        this.f70300d = kvReportEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            g.e(this.f70301e.f70290d, this.f70300d.f51807g.f213419b);
        } catch (Exception unused) {
        }
    }
}
