package com.tencent.mm.plugin.game.chatroom.ui;

import bu2.y;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import java.util.ArrayDeque;

/* loaded from: classes9.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c f130427d;

    public a(c cVar) {
        this.f130427d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar = this.f130427d;
        if (cVar.f130431c || cVar.f130430b || System.currentTimeMillis() - cVar.f130432d < 10000) {
            return;
        }
        cVar.f130430b = true;
        ArrayDeque arrayDeque = (ArrayDeque) cVar.f130433e;
        JumpInfo jumpInfo = (JumpInfo) arrayDeque.poll();
        if (arrayDeque.isEmpty()) {
            de5.c cVar2 = cVar.f130434f;
            if (cVar2 != null) {
                cVar2.cancel(false);
            }
            cVar.f130434f = null;
        }
        cVar.f130432d = System.currentTimeMillis();
        y.i(cVar.f130429a, jumpInfo, 15, null);
    }
}
