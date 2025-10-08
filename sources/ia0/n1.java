package ia0;

/* loaded from: classes.dex */
public final class n1 implements xu4.c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final n1 f268645a = new n1();

    @Override // xu4.c0
    public final String[] a() {
        String createSQLs = ht4.l0.getCreateSQLs(nl1.b.f312644r1, "textstatusmessage");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        return new String[]{createSQLs, "CREATE INDEX IF NOT EXISTS  textstatusmessageSvrIdIndex ON textstatusmessage ( msgSvrId )", "CREATE INDEX IF NOT EXISTS  textstatusmessageTalkerIndex ON textstatusmessage ( talker )", "CREATE INDEX IF NOT EXISTS  textstatusmessageTalkerStatusIndex ON textstatusmessage ( talker,status )", "CREATE INDEX IF NOT EXISTS  textstatusmessageCreateTimeIndex ON textstatusmessage ( createTime )", "CREATE INDEX IF NOT EXISTS  textstatusmessageCreateTalkerTimeIndex ON textstatusmessage ( talker,createTime )", "CREATE INDEX IF NOT EXISTS  textstatusmessageSendCreateTimeIndex ON textstatusmessage ( status,isSend,createTime )", "CREATE INDEX IF NOT EXISTS  textstatusmessageTalkerTypeIndex ON textstatusmessage ( talker,type )"};
    }
}
