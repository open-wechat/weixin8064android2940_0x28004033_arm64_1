package com.tencent.mm.ui.chatting.component;

import wq4.if6;
import wq4.jf6;

/* loaded from: classes2.dex */
public final class te extends com.tencent.mm.modelbase.i {
    public te(String userName, String url, int i16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(url, "url");
        oh5.g gVarA = oh5.h.a(new se(i16, userName, url));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = (if6) ((oh5.n) gVarA).getValue();
        lVar.f66575b = new jf6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/updateopenimarchivestatus";
        lVar.f66577d = 6924;
        k(lVar.a());
    }
}
