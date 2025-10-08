package com.tencent.mm.ui.chatting.component;

import java.util.LinkedHashSet;
import java.util.Set;

@ym.c(exportInterface = hx4.o1.class)
/* loaded from: classes7.dex */
public final class fh extends a implements hx4.o1 {

    /* renamed from: e, reason: collision with root package name */
    public final Set f187381e = new LinkedHashSet();

    @Override // ym.d
    public void X() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServiceNotifyFoldOptComponent", "onFinish", null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        Set set = this.f187381e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ServiceNotifyFoldOptComponent", "onChattingInit %s, exposedMsgs: %d", this, Integer.valueOf(set.size()));
        set.clear();
    }
}
