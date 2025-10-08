package dv0;

import com.tencent.mm.autogen.events.SendMsgFailEvent;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class r0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f216406d;

    public r0(s0 s0Var) {
        this.f216406d = s0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.setHasCallbackToQueue(true);
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        s0 s0Var = this.f216406d;
        Integer numValueOf3 = Integer.valueOf(((ArrayList) s0Var.f216414e.f216427o).size());
        t0 t0Var = s0Var.f216414e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendMsg", "summerdktext verifypsw onSceneEnd[%d, %d] needVerifyPswList size[%d] errMsg[%s] verifyingPsw[%b], retryVerifyCount[%d]", numValueOf, numValueOf2, numValueOf3, str, Boolean.valueOf(t0Var.f216426n), Integer.valueOf(t0Var.f216425m));
        if (i16 == 0 && i17 == 0) {
            ((ArrayList) t0Var.f216427o).clear();
            t0Var.K(str);
        } else {
            List list = t0Var.f216427o;
            int i18 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i18 >= arrayList.size()) {
                    break;
                }
                t0Var.M((i8) arrayList.get(i18));
                i18++;
            }
            t0Var.f216419d.onSceneEnd(4, -49, s0Var.f216413d, t0Var);
            List list2 = t0Var.f216427o;
            int i19 = 0;
            while (true) {
                ArrayList arrayList2 = (ArrayList) list2;
                if (i19 >= arrayList2.size()) {
                    break;
                }
                i8 i8Var = (i8) arrayList2.get(i19);
                SendMsgFailEvent sendMsgFailEvent = new SendMsgFailEvent();
                sendMsgFailEvent.f52095g.f213711a = i8Var;
                sendMsgFailEvent.e();
                i8Var.getMsgId();
                i19++;
            }
            ((ArrayList) t0Var.f216427o).clear();
        }
        t0Var.f216426n = false;
        yy0.o1.K = false;
    }
}
