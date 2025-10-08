package com.tencent.mm.ui.chatting.viewitems;

import android.content.ComponentCallbacks2;
import android.view.View;
import com.tencent.mm.sdk.coroutines.LifecycleScope;

/* loaded from: classes3.dex */
public final class q8 {
    public q8(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(View view, nx4.c cVar, com.tencent.mm.storage.i8 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (rn0.q.u(msg.X1()) == null || cVar == null) {
            q8 q8Var = w8.f192944a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgFinderProduct", "onItemClick content is null", null);
        } else {
            q8 q8Var2 = w8.f192944a;
            String str = "MicroMsg.ChattingItemAppMsgFinderProduct";
            ComponentCallbacks2 componentCallbacks2G = cVar.g();
            kotlinx.coroutines.l.d(new LifecycleScope(str, componentCallbacks2G instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) componentCallbacks2G : null, 0, 4, null), null, null, new p8(cVar, msg, null), 3, null);
        }
        com.tencent.mm.ui.chatting.component.g0.f187392r.a(cVar, view, msg);
        return true;
    }
}
