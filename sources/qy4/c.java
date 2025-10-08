package qy4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.b4;
import com.tencent.mm.ui.chatting.component.o2;
import hx4.p;
import nt0.kc;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class c implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f340936d;

    public c(d dVar) {
        this.f340936d = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        d dVar = this.f340936d;
        dVar.getClass();
        long jE0 = ((b4) ((u1) ((i3) j1.s(i3.class))).ma()).e0(dVar.f340938n);
        nx4.c cVar = dVar.f340937m;
        if (((o2) ((p) cVar.f315255c.a(p.class))).p0()) {
            long jN0 = ((o2) ((p) cVar.f315255c.a(p.class))).n0();
            if (jN0 > 0) {
                long jC = kc.c() - jN0;
                m2.j("MicroMsg.ChattingNormalDataPresenterV2", "[ChattingNormalDataSource] caseTime:%d, createTime:%d, createTimeLimit:%d", Long.valueOf(jC), Long.valueOf(jE0), Long.valueOf(jN0));
                if (jC > jE0) {
                    jE0 = jC;
                }
            }
        }
        return Long.valueOf(jE0);
    }
}
