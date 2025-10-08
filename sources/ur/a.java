package ur;

import com.tencent.mm.app.g2;
import com.tencent.mm.app.n7;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

@cv4.b
/* loaded from: classes7.dex */
public class a extends bv4.w implements g2 {
    public void aa() {
        int i16 = n7.f50969o - 1;
        n7.f50969o = i16;
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WorkerProfile", "startCheckAccountExpire: count:%s stack:%s", numValueOf, new c4());
    }

    public void da() {
        int i16 = n7.f50969o + 1;
        n7.f50969o = i16;
        Integer numValueOf = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WorkerProfile", "stopCheckAccountExpire: count:%s stack:%s", numValueOf, new c4());
    }
}
