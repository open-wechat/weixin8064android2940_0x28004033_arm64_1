package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.autogen.events.FinderCreateAccountResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.ab;

/* loaded from: classes9.dex */
public final class c2 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static final b2 f96572d = new b2(null);

    /* renamed from: e, reason: collision with root package name */
    public static pp2.m4 f96573e;

    public c2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FinderCreateAccountResultEvent event = (FinderCreateAccountResultEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        StringBuilder sb6 = new StringBuilder("createResultEvent callback :");
        ab abVar = event.f51616g;
        sb6.append(abVar != null ? Integer.valueOf(abVar.f212296a) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CreateAccountStarter", sb6.toString(), null);
        pp2.m4 m4Var = f96573e;
        if (m4Var == null) {
            return true;
        }
        m4Var.a(Integer.valueOf(abVar != null ? abVar.f212296a : 0));
        return true;
    }
}
