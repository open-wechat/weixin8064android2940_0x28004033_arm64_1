package com.tencent.mm.plugin.game;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final /* synthetic */ class v1$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            ((p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).aa();
            m2.j("MicroMsg.PluginGame", "clearExpiredMiniGameVideo done", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.PluginGame", e16, "", new Object[0]);
        }
    }
}
