package c02;

import bv4.n0;
import com.tencent.mm.autogen.events.FavNotifyEvent;
import com.tencent.mm.feature.emoji.b0$$b;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import g02.x0;
import rj.u;
import vz1.g4;
import zz1.a0;

/* loaded from: classes13.dex */
public class l extends com.tencent.mm.sdk.event.n {
    public l() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FavNotifyEvent favNotifyEvent = (FavNotifyEvent) iEvent;
        if (((x0) ((o) ((g4) n0.c(g4.class))).Mb()).f234706g) {
            m2.s("MicroMsg.FavNotifyListener", "sending item, do not do sync", null);
        } else {
            byte[] bArr = favNotifyEvent.f51587g.f214566a;
            ((a0) ((o) ((g4) n0.c(g4.class))).ob()).R3(bArr == null ? 5 : u.a(bArr, 0), 4, new b0$$b());
        }
        return false;
    }
}
