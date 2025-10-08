package am;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import com.tencent.wechat.aff.cara.CaraNativeContact;
import com.tencent.wechat.aff.cara.CaraNativeContactFeatureCenterBase;
import java.util.Optional;
import nt0.b2;
import r53.i3;
import rg0.j1;

/* loaded from: classes14.dex */
public class c implements CaraNativeContactFeatureCenterBase {
    @Override // com.tencent.wechat.aff.cara.CaraNativeContactFeatureCenterBase
    public Optional getContactByUsername(String str) {
        j1.i();
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        b bVar = new b();
        bVar.f4278a = str;
        bVar.f4280c = d3VarN.t2();
        bVar.f4283f = b2.N(d3VarN);
        bVar.f4282e = b2.N(d3VarN);
        bVar.f4279b = !((d3VarN.getType() & 2) != 0);
        bVar.f4281d = !((d3VarN.f248428z1 & 2) > 0);
        bVar.f4284g = ((u1) ((i3) j1.s(i3.class))).ga().M(d3VarN.h1());
        bVar.f4285h = d3VarN.S0();
        return Optional.of(new CaraNativeContact(bVar));
    }
}
