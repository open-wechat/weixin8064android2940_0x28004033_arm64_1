package com.tencent.mm.plugin.profile.ui.tab;

import java.util.Map;

/* loaded from: classes9.dex */
public final class h4 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ ContactWidgetTabBizInfo f145240a;

    public h4(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145240a = contactWidgetTabBizInfo;
    }

    @Override // tq1.a
    public final Map b(String str) {
        com.tencent.mm.storage.d3 d3Var = this.f145240a.f145148m;
        kotlin.jvm.internal.o.d(d3Var);
        return ph5.b1.d(new oh5.l("bizusername", d3Var.h1()));
    }
}
