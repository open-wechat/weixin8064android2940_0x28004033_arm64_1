package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.autogen.events.FinderGamePostEvent;

/* loaded from: classes3.dex */
public final class q0 implements com.tencent.mm.pluginsdk.model.app.t4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a1 f110881a;

    public q0(a1 a1Var) {
        this.f110881a = a1Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.t4
    public final void a(boolean z16, boolean z17) {
        if (z16) {
            this.f110881a.C = true;
            if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
                com.tencent.mm.plugin.finder.assist.x2.f97169a.b(6);
            }
            FinderGamePostEvent finderGamePostEvent = new FinderGamePostEvent();
            finderGamePostEvent.f51625g.f213266a = true;
            finderGamePostEvent.e();
        }
    }
}
