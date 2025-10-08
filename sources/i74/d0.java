package i74;

import com.tencent.mm.sdk.platformtools.m2;
import gf5.ax;
import gf5.bx;
import vj.u9;
import vj.v9;

/* loaded from: classes8.dex */
public final class d0 extends com.tencent.mm.modelbase.i {
    public d0(int i16, ax axVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        bx bxVar = new bx();
        bxVar.f238707d = i16;
        boolean[] zArr = bxVar.f238710g;
        zArr[2] = true;
        if (axVar != null) {
            bxVar.f238709f = axVar;
            zArr[4] = true;
        }
        byte[] byteArray = bxVar.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        lVar.f66574a = new u9(byteArray);
        lVar.f66575b = new v9();
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listenaudiopush";
        lVar.f66577d = 11313;
        k(lVar.a());
        m2.j("MicroMsg.TingGetAudioPushCGI", "MMListenAudioPushRequese scene: " + i16, null);
    }
}
