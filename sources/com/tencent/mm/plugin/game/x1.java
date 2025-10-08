package com.tencent.mm.plugin.game;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class x1 implements Runnable {
    public x1(v1 v1Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            LinkedList linkedListR0 = ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().R0(0);
            if (x8.L0(linkedListR0)) {
                m2.j("MicroMsg.PluginGame", "checkHaowanPublishState none", null);
                return;
            }
            Iterator it = linkedListR0.iterator();
            while (it.hasNext()) {
                ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().e1(((rv2.x) it.next()).field_taskId, 1);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.PluginGame", e16, "", new Object[0]);
        }
    }
}
