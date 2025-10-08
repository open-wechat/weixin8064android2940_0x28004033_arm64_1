package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.autogen.events.FinderIpcResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.lb;

/* loaded from: classes2.dex */
public final class d3 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static pp2.m4 f96607d;

    public d3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FinderIpcResultEvent event = (FinderIpcResultEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("createResultEvent callback :");
        lb lbVar = event.f51627g;
        sb6.append(lbVar != null ? 0 : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CreateAccountStarter", sb6.toString(), null);
        pp2.m4 m4Var = f96607d;
        if (m4Var != null) {
            String str = lbVar != null ? lbVar.f213496a : null;
            if (str == null) {
                str = "";
            }
            m4Var.a(new oh5.l(0, str));
        }
        f96607d = null;
        return true;
    }
}
