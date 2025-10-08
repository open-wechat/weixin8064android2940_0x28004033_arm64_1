package c11;

import com.tencent.mm.plugin.announcement.r;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import gl.x1;
import java.util.Iterator;
import java.util.Map;
import s53.a0;
import s53.d0;
import s53.e0;
import vz1.d2;
import vz1.o1;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class e implements a0 {
    public static void b(i8 i8Var) {
        Map mapC;
        d2 d2VarA;
        tl0 tl0Var;
        if (i8Var.getType() != 1107296305 || (mapC = da.c(i8Var.Q0(), "msg", null)) == null || mapC.get(".msg.appmsg.announcement") == null || (tl0Var = (d2VarA = o1.A(((String) mapC.get(".msg.appmsg.announcement")).replace("<group_notice_item", "<favitem").replace("group_notice_item>", "favitem>"), 18)).field_favProto) == null || tl0Var.f410838f.size() <= 0) {
            return;
        }
        Iterator it = d2VarA.field_favProto.f410838f.iterator();
        while (it.hasNext()) {
            zk0 zk0Var = (zk0) it.next();
            int i16 = zk0Var.I;
            if (i16 == 2 || i16 == 4 || i16 == 8) {
                x1 x1Var = new x1();
                x1Var.field_msgId = i8Var.getMsgId();
                x1Var.field_dataId = zk0Var.T;
                x1Var.field_dataPath = pp1.b.c(zk0Var);
                x1Var.field_thumbPath = pp1.b.e(zk0Var);
                x1Var.field_size = zk0Var.R + zk0Var.f416118x0;
                new it4.c(x1Var, true, null, null, "MicroMsg.SDK.BaseChatroomNoticeAttachIndex").a(r.f70369e.L2());
                m2.j("MicroMsg.MsgListener", "insert item. msgId:%d, dataId:%s, dataPath:%s, thumbPath:%s", Long.valueOf(i8Var.getMsgId()), zk0Var.T, x1Var.field_dataPath, x1Var.field_thumbPath);
            }
        }
    }

    @Override // s53.a0
    public void T0(e0 e0Var, d0 d0Var) {
        if (d0Var.f351945b == "insert") {
            Iterator it = d0Var.f351946c.iterator();
            while (it.hasNext()) {
                b((i8) it.next());
            }
        }
    }
}
