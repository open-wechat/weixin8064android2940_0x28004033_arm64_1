package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f183693d;

    public q1(n1 n1Var) {
        this.f183693d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var = this.f183693d;
        n1Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int count = n1Var.getCount();
        if (count > 2000) {
            n1Var.f183627d.i("BizTimeLineSingleMsgInfo", String.format("DELETE FROM %s WHERE %s IN ( SELECT %s FROM %s ORDER BY %s LIMIT %d )", "BizTimeLineSingleMsgInfo", "msgSvrId", "msgSvrId", "BizTimeLineSingleMsgInfo", "createTime", 100));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSingleMsgStorage", "deleteTooOldData delete cost: %d, count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(count));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSingleMsgStorage", "deleteTooOldData count: %d", Integer.valueOf(count));
        }
        n1Var.f183630g = false;
    }
}
