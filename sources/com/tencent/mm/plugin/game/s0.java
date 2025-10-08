package com.tencent.mm.plugin.game;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class s0 implements Runnable {
    public s0(p0 p0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.GameMessageStorage", "deleteGameLifeChatMsg history ret:%s", Boolean.valueOf(((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().execSQL("GameRawMessage", "delete from GameRawMessage where rawXML like \"%<chatmsg%\"")));
    }
}
