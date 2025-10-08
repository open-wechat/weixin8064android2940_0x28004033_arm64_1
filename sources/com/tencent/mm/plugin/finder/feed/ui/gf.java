package com.tencent.mm.plugin.finder.feed.ui;

import wq4.na2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class gf implements pp2.xa {
    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        na2 req = (na2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_ACCOUNT_SELF_HISTORY_SETTING_BOOLEAN_SYNC, Boolean.TRUE);
    }
}
