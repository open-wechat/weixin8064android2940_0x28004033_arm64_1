package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f183674d;

    public p1(n1 n1Var) {
        this.f183674d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var = this.f183674d;
        int count = n1Var.getCount();
        if (count > 0) {
            int i16 = n1Var.f183629f;
            n1Var.f183629f = i16 - 1;
            if (i16 > 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSingleMsgStorage", "deleteTable start", null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSingleMsgStorage", "deleteTable end ret=%b", Boolean.valueOf(n1Var.f183627d.i("BizTimeLineSingleMsgInfo", String.format("DELETE FROM %s WHERE %s IN ( SELECT %s FROM %s ORDER BY %s LIMIT %d )", "BizTimeLineSingleMsgInfo", "msgSvrId", "msgSvrId", "BizTimeLineSingleMsgInfo", "createTime", 100))));
                ((rd5.t0) rd5.t0.f344539d).k(new p1(n1Var), 10L, "BizTimeLineInfoStorageDeleteThread");
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeLineSingleMsgStorage", "deleteTable count: %d", Integer.valueOf(count));
    }
}
