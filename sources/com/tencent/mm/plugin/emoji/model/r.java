package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.autogen.events.EmojiSyncTaskEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r4;
import dl.q4;
import java.util.Set;
import rg0.j1;

/* loaded from: classes10.dex */
public final class r extends com.tencent.mm.sdk.event.n {
    public r() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        EmojiSyncTaskEvent event = (EmojiSyncTaskEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        Set set = y0.f92234a;
        kotlin.jvm.internal.o.d(set);
        q4 q4Var = event.f51450g;
        if (!set.contains(q4Var.f213899b)) {
            return false;
        }
        Set set2 = y0.f92236c;
        kotlin.jvm.internal.o.d(set2);
        set2.remove(q4Var.f213899b);
        if (q4Var.f213900c) {
            m2.j("MicroMsg.emoji.WearEmojiLogic", "emoji downloaded %s success", q4Var.f213899b);
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            r4.f().b().S0(q4Var.f213899b);
            j1.n().f345592b.g(new du1.w(q4Var.f213899b, 2));
        } else {
            m2.j("MicroMsg.emoji.WearEmojiLogic", "emoji downloaded %s fail", q4Var.f213899b);
        }
        y0.a();
        return false;
    }
}
