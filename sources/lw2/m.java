package lw2;

import bv4.n0;
import com.tencent.mm.storage.d3;
import ht4.e0;
import ht4.l0;
import s53.c0;
import uv.d0;

/* loaded from: classes7.dex */
public final class m extends com.tencent.mm.storage.f {

    /* renamed from: c */
    public static final String[] f301183c;

    static {
        ((tv.a) ((d0) n0.c(d0.class))).getClass();
        e0 e0Var = nl1.b.f312644r1;
        kotlin.jvm.internal.o.f(e0Var, "<get-info>(...)");
        f301183c = new String[]{l0.getCreateSQLs(e0Var, "gamelifemessage"), "CREATE INDEX IF NOT EXISTS  gamelifemessageSvrIdIndex ON gamelifemessage ( msgSvrId )", "CREATE INDEX IF NOT EXISTS  gamelifemessageTalkerIndex ON gamelifemessage ( talker )", "CREATE INDEX IF NOT EXISTS  gamelifemessageTalkerStatusIndex ON gamelifemessage ( talker,status )", "CREATE INDEX IF NOT EXISTS  gamelifemessageCreateTimeIndex ON gamelifemessage ( createTime )", "CREATE INDEX IF NOT EXISTS  gamelifemessageCreateTalkerTimeIndex ON gamelifemessage ( talker,createTime )", "CREATE INDEX IF NOT EXISTS  gamelifemessageSendCreateTimeIndex ON gamelifemessage ( status,isSend,createTime )", "CREATE INDEX IF NOT EXISTS  gamelifemessageTalkerTypeIndex ON gamelifemessage ( talker,type )"};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(s53.e0 storage) {
        super(storage);
        kotlin.jvm.internal.o.g(storage, "storage");
        g(d(), "gamelifemessage");
        a(new c0(1024, "gamelifemessage", c0.a(4500001L, 5000000L, 208000001L, 308000000L, -1L, -1L)));
    }

    @Override // com.tencent.mm.storage.f
    public String f(String str) {
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        nh5.a.g(null, z16);
        if (d3.T3(str)) {
            return "gamelifemessage";
        }
        return null;
    }
}
