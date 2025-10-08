package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: classes8.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f73734d;

    public w(x xVar) {
        this.f73734d = xVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        u uVar = this.f73734d.f73737e;
        uVar.f73724k = true;
        if (uVar.f73725l) {
            m2.s("MicroMsg.AppBrandFloatBallLogic", "back release:" + this.f73734d.f73736d.f70470m, null);
            ((LinkedBlockingDeque) this.f73734d.f73737e.f73715b).clear();
            return;
        }
        while (true) {
            Deque deque = uVar.f73715b;
            if (deque.isEmpty()) {
                return;
            } else {
                ((Runnable) ((LinkedBlockingDeque) deque).removeFirst()).run();
            }
        }
    }
}
