package bv;

/* loaded from: classes.dex */
public class u implements xu4.c0 {
    public u(w wVar) {
    }

    @Override // xu4.c0
    public String[] a() {
        ((tv.a) ((uv.d0) bv4.n0.c(uv.d0.class))).getClass();
        ht4.e0 e0Var = nl1.b.f312644r1;
        kotlin.jvm.internal.o.f(e0Var, "<get-info>(...)");
        String createSQLs = ht4.l0.getCreateSQLs(e0Var, "bizfansmessage");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        return new String[]{createSQLs, "CREATE INDEX IF NOT EXISTS  bizfansmessageSvrIdIndex ON bizfansmessage ( msgSvrId )", "CREATE INDEX IF NOT EXISTS  bizfansmessageTalkerIndex ON bizfansmessage ( talker )", "CREATE INDEX IF NOT EXISTS  bizfansmessageTalkerStatusIndex ON bizfansmessage ( talker,status )", "CREATE INDEX IF NOT EXISTS  bizfansmessageCreateTimeIndex ON bizfansmessage ( createTime )", "CREATE INDEX IF NOT EXISTS  bizfansmessageCreateTalkerTimeIndex ON bizfansmessage ( talker,createTime )", "CREATE INDEX IF NOT EXISTS  bizfansmessageSendCreateTimeIndex ON bizfansmessage ( status,isSend,createTime )", "CREATE INDEX IF NOT EXISTS  bizfansmessageTalkerTypeIndex ON bizfansmessage ( talker,type )"};
    }
}
