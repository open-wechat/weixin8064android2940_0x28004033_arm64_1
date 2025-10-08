package o73;

import bv4.n0;
import com.tencent.mm.repairer.config.global.RepairerConfigSendMMFGFileSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import qr.b1;
import v55.c1;

/* loaded from: classes4.dex */
public class t implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f317211d;

    public t(r rVar) {
        this.f317211d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList linkedList = (LinkedList) obj;
        r rVar = this.f317211d;
        if (c1.f378898a.g(new RepairerConfigSendMMFGFileSwitch()) == 1) {
            StringBuilder sb6 = new StringBuilder();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                sb6.append((Float) it.next());
                sb6.append("\n");
            }
            ((l80.h) ((b1) n0.c(b1.class))).Fa(String.format("mmfg_rpt_%s.txt", Long.valueOf(System.currentTimeMillis())), sb6.toString().getBytes(), true);
        }
        LinkedList linkedList2 = new LinkedList();
        if (linkedList.size() > 38400) {
            linkedList = new LinkedList(linkedList.subList(0, 38400));
        }
        m mVar = new m();
        mVar.f317175d = linkedList;
        linkedList2.add(mVar);
        n nVar = new n();
        nVar.f317176d = linkedList2;
        try {
            byte[] byteArray = nVar.toByteArray();
            m2.j("MicroMsg.NetSceneMultiMediaReport", "[checkImg] byte size = " + byteArray.length, null);
            rVar.f317203e.B = new com.tencent.mm.protobuf.g(byteArray, 0, byteArray.length);
        } catch (IOException e16) {
            m2.n("MicroMsg.NetSceneMultiMediaReport", e16, String.format("error %s", rVar.f317204f), new Object[0]);
        }
        String str = rVar.f317204f;
        s sVar = new s(this);
        l lVar = l.f317168a;
        kotlinx.coroutines.l.f(null, new h(str, sVar, null), 1, null);
        return null;
    }
}
