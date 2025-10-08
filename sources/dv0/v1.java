package dv0;

import com.tencent.mm.repairer.config.msgsend.RepairerConfigSendMsgPPC;
import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public abstract class v1 {
    public static final boolean a(String toUser) {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        Integer numValueOf = Integer.valueOf(qy1.d.g().c(new RepairerConfigSendMsgPPC()));
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return (toUser.length() == 0) || !d3.F3(toUser);
        }
        return false;
    }
}
