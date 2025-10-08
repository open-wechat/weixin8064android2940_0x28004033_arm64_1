package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.Map;

/* loaded from: classes6.dex */
public final class q0 implements ws4.a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f187980a;

    public q0(com.tencent.mm.storage.i8 msgInfo, View itemView) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f187980a = ph5.c1.k(new oh5.l(msgInfo, itemView));
    }

    @Override // ws4.a
    /* renamed from: getKey */
    public String get_key() {
        return "RecordEvent";
    }

    @Override // ws4.a
    public ws4.a mergeEvent(ws4.a newEvent) {
        kotlin.jvm.internal.o.g(newEvent, "newEvent");
        if (newEvent instanceof q0) {
            this.f187980a.putAll(((q0) newEvent).f187980a);
        }
        return this;
    }
}
