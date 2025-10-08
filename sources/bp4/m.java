package bp4;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import nt0.ac;
import nt0.w1;
import r53.i3;
import rg0.j1;
import wq4.b4;

/* loaded from: classes6.dex */
public final class m implements ac {
    @Override // nt0.ac
    public void D0(p0 addMsgInfo) {
        String xml;
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        if (j1.a()) {
            boolean z16 = false;
            b4 b4Var = addMsgInfo.f66635a;
            if (b4Var != null && b4Var.f395286g == 10002) {
                z16 = true;
            }
            if (z16) {
                String strG = yy0.j1.g(b4Var.f395287h);
                zn4.c cVar = new zn4.c();
                kotlin.jvm.internal.o.d(strG);
                cVar.fromXml(strG);
                zn4.b bVarK = cVar.k();
                if (bVarK != null) {
                    i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(kotlin.jvm.internal.o.b(w1.s(), bVarK.getToUsername()) ? bVarK.getFromUsername() : bVarK.getToUsername(), bVarK.k());
                    m2.j("MicroMsg.FileUploadFinishStaticSysCmdMsgNewXmlListener", "uploadfinishmsg, svrid:" + bVarK.k() + ", msgId:" + i8VarH2.getMsgId() + ", from:" + bVarK.getFromUsername() + ", to:" + bVarK.getToUsername(), null);
                    if (i8VarH2.getMsgId() > 0) {
                        qn4.c cVar2 = new qn4.c();
                        String strJ = i8VarH2.j();
                        if (strJ == null) {
                            strJ = "";
                        }
                        cVar2.fromXml(strJ);
                        bn4.b bVarM = cVar2.m();
                        bn4.a aVar = bVarM != null ? (bn4.a) bVarM.getCustom(bVarM.f17155e + 8) : null;
                        if (aVar != null) {
                            aVar.S(2);
                        }
                        String strY1 = i8VarH2.Y1();
                        if (x8.K0(strY1)) {
                            xml = cVar2.toXml();
                        } else {
                            xml = strY1 + ":\n" + cVar2.toXml();
                        }
                        i8VarH2.g1(xml);
                        ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarH2.getMsgId(), i8VarH2, true);
                    }
                }
            }
        }
    }

    @Override // nt0.ac
    public void U0(r0 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
    }
}
