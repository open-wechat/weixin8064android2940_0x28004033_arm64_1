package id3;

import com.tencent.mm.autogen.events.SnsPostFailEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class l1 extends com.tencent.mm.sdk.event.n {
    public l1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        hd3.o oVarGa = hd3.p.aa().ga();
        oVarGa.getClass();
        x3.h(new hd3.m(oVarGa, (SnsPostFailEvent) iEvent));
        return false;
    }
}
