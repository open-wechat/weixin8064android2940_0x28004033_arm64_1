package com.tencent.mm.plugin.collect.model.voice;

import com.tencent.mm.autogen.events.CollectRcvVoiceEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import ep1.l1;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes10.dex */
public class j implements q {

    /* renamed from: a */
    public final l f90762a;

    /* renamed from: b */
    public final ConcurrentLinkedQueue f90763b = new ConcurrentLinkedQueue();

    public j(m mVar, l lVar) {
        this.f90762a = lVar;
    }

    public void a(final int i16, final byte[] bArr) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        l lVar = this.f90762a;
        objArr[1] = Boolean.valueOf(lVar == null);
        m2.j("MicroMsg.F2fRcvVoiceOffLineLogic.Listener", "onGetResult() errorCode:%s (voiceLlistener == null):%s", objArr);
        if (lVar != null) {
            i iVar = (i) this.f90763b.poll();
            final String str = iVar.f90759b;
            final String str2 = iVar.f90760c;
            final String str3 = iVar.f90761d;
            final int i17 = iVar.f90758a;
            final String strE = m.d().e();
            final int i18 = 0;
            ((e) lVar).getClass();
            zq.g.b(k.class, new zq.o() { // from class: com.tencent.mm.plugin.collect.model.voice.e$$a
                @Override // zq.o
                public final boolean a(zq.n nVar) {
                    String str4 = str;
                    String str5 = str2;
                    String str6 = str3;
                    int i19 = i17;
                    String str7 = strE;
                    byte[] bArr2 = bArr;
                    int i26 = i18;
                    l1 l1Var = (l1) ((k) nVar);
                    l1Var.getClass();
                    int i27 = i16;
                    m2.j("MicroMsg.F2fRcvVoiceListener", "errorCode:%s outTradeNo:%s type:%s content:%s packId:%s overtimeFlag:%s", Integer.valueOf(i27), str4, str5, str6, str7, Integer.valueOf(i26));
                    int iQ = l1Var.q(str5);
                    CollectRcvVoiceEvent collectRcvVoiceEvent = (CollectRcvVoiceEvent) ((HashMap) l1Var.f222800p).remove(str4);
                    if (i27 >= 0) {
                        l1Var.w(iQ, bArr2, 1, str4, i26, true);
                        l1Var.v(5, str4, iQ, str6, i19, str7, 0, l1Var.r(collectRcvVoiceEvent));
                        return false;
                    }
                    if (collectRcvVoiceEvent == null) {
                        l1Var.u(iQ, str4);
                    } else if (collectRcvVoiceEvent.f51417g.f213240i) {
                        l1Var.n(collectRcvVoiceEvent, false, true);
                    } else {
                        m2.j("MicroMsg.F2fRcvVoiceListener", "onGetResult() needFailover:false", null);
                    }
                    l1Var.v(6, str4, iQ, str6, i19, str7, 9, l1Var.r(collectRcvVoiceEvent));
                    return false;
                }
            });
            if (i16 < 0) {
                g0.INSTANCE.idkeyStat(1143L, 20L, 1L, false);
            }
        }
    }
}
