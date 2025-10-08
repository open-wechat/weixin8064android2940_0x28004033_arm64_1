package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.autogen.events.WearDownloadEmojiEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.i20;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes10.dex */
public final class v0 extends com.tencent.mm.sdk.event.n {
    public v0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WearDownloadEmojiEvent event = (WearDownloadEmojiEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        i20 i20Var = event.f52323g;
        if (i20Var.f213122a != 1) {
            return false;
        }
        Set set = y0.f92234a;
        kotlin.jvm.internal.o.d(set);
        ArrayList arrayListP1 = x8.P1(i20Var.f213123b);
        kotlin.jvm.internal.o.f(arrayListP1, "stringsToList(...)");
        set.addAll(arrayListP1);
        Set set2 = y0.f92235b;
        kotlin.jvm.internal.o.d(set2);
        set2.addAll(set);
        y0.a();
        return false;
    }
}
