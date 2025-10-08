package p53;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.l8;

/* loaded from: classes7.dex */
public abstract class p1 {
    public static final void a(l8 l8Var, i8 msgInfo) {
        kotlin.jvm.internal.o.g(l8Var, "<this>");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        n1 n1Var = o1.f324448a;
        String strV0 = msgInfo.V0();
        long msgId = msgInfo.getMsgId();
        if (strV0 == null) {
            m2.e("MicroMsg.MsgProcessingManager", "msgTalker is null, msgId: " + msgId, null);
        } else {
            l8Var.f183610m = System.currentTimeMillis();
            String strF = n1Var.f(strV0, msgId);
            o1.f324451d.d(strF, l8Var);
            ((r4) ((oh5.n) o1.f324450c).getValue()).D(strF, l8Var.toByteArray());
        }
    }
}
