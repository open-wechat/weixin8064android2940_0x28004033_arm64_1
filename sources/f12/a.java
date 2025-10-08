package f12;

/* loaded from: classes.dex */
public final class a implements xu4.c0 {

    /* renamed from: a */
    public static final a f225455a = new a();

    @Override // xu4.c0
    public final String[] a() {
        ((tv.a) ((uv.d0) bv4.n0.c(uv.d0.class))).getClass();
        ht4.e0 e0Var = nl1.b.f312644r1;
        kotlin.jvm.internal.o.f(e0Var, "<get-info>(...)");
        String createSQLs = ht4.l0.getCreateSQLs(e0Var, "findermessage006");
        kotlin.jvm.internal.o.f(createSQLs, "getCreateSQLs(...)");
        return new String[]{createSQLs, "CREATE INDEX IF NOT EXISTS  findermessage006SvrIdIndex ON findermessage006 ( msgSvrId )", "CREATE INDEX IF NOT EXISTS  findermessage006TalkerIndex ON findermessage006 ( talker )", "CREATE INDEX IF NOT EXISTS  findermessage006TalkerStatusIndex ON findermessage006 ( talker,status )", "CREATE INDEX IF NOT EXISTS  findermessage006CreateTimeIndex ON findermessage006 ( createTime )", "CREATE INDEX IF NOT EXISTS  findermessage006CreateTalkerTimeIndex ON findermessage006 ( talker,createTime )", "CREATE INDEX IF NOT EXISTS  findermessage006SendCreateTimeIndex ON findermessage006 ( status,isSend,createTime )", "CREATE INDEX IF NOT EXISTS  findermessage006TalkerTypeIndex ON findermessage006 ( talker,type )"};
    }
}
