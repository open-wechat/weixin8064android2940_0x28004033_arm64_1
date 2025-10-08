package com.tencent.mm.plugin.voip.model;

import java.util.Arrays;
import java.util.TimerTask;

/* loaded from: classes13.dex */
public class d extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f166318d;

    public d(e eVar) {
        this.f166318d = eVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        System.currentTimeMillis();
        e eVar = this.f166318d;
        if (eVar.f166375s == 1 && eVar.f166357a) {
            System.currentTimeMillis();
            e eVar2 = this.f166318d;
            int i16 = eVar2.f166381y;
            int i17 = eVar2.f166370n;
            if (i16 + i17 >= eVar2.f166361e || eVar2.Q != 0 || eVar2.f166373q == null) {
                return;
            }
            eVar2.P = 1;
            if (eVar2.S) {
                Arrays.fill(eVar2.f166365i, 0, i17, (byte) 0);
            }
            e eVar3 = this.f166318d;
            int iA = eVar3.f166373q.a(eVar3.f166366j, eVar3.f166370n);
            e eVar4 = this.f166318d;
            eVar4.P = 0;
            if (iA < 0) {
                return;
            }
            synchronized (eVar4.K) {
                e eVar5 = this.f166318d;
                System.arraycopy(eVar5.f166366j, 0, eVar5.f166363g, eVar5.f166381y, eVar5.f166370n);
                e eVar6 = this.f166318d;
                eVar6.f166381y += eVar6.f166370n;
            }
        }
    }
}
