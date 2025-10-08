package me4;

import com.tencent.mm.autogen.events.GetFTFNecessaryElementsEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.vf;
import pb0.a3;
import rf4.v1;

/* loaded from: classes10.dex */
public class m0 extends com.tencent.mm.sdk.event.n {
    public m0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetFTFNecessaryElementsEvent getFTFNecessaryElementsEvent = (GetFTFNecessaryElementsEvent) iEvent;
        if (!(getFTFNecessaryElementsEvent instanceof GetFTFNecessaryElementsEvent)) {
            return false;
        }
        vf vfVar = getFTFNecessaryElementsEvent.f51740g;
        v1 v1Var = ((a3) bv4.n0.c(a3.class)).Ma().f345168f;
        vfVar.getClass();
        String strQ = ((a3) bv4.n0.c(a3.class)).Ma().q();
        boolean zK0 = x8.K0(strQ);
        vf vfVar2 = getFTFNecessaryElementsEvent.f51740g;
        if (zK0) {
            vfVar2.getClass();
        } else {
            String str = "";
            for (int i16 = 0; i16 < strQ.length() - 1; i16++) {
                str = str + "*";
            }
            strQ.substring(strQ.length() - 1, strQ.length());
            vfVar2.getClass();
        }
        return true;
    }
}
