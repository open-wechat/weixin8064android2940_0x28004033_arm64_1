package gz4;

import com.tencent.mm.repairer.config.chatting.RepairerConfigMsgListTopLoadPageCount;
import com.tencent.mm.sdk.platformtools.m2;
import qy1.d;

/* loaded from: classes7.dex */
public abstract class a {
    public static int a() {
        try {
            return Integer.parseInt(d.g().f(new RepairerConfigMsgListTopLoadPageCount()));
        } catch (Exception e16) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.ChattingDataConstants", e16, "", new Object[0]);
            new RepairerConfigMsgListTopLoadPageCount();
            return Integer.parseInt("48");
        }
    }
}
