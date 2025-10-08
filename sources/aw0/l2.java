package aw0;

/* loaded from: classes7.dex */
public class l2 implements Runnable {
    public l2(m2 m2Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rg0.j1.a()) {
            u2 u2VarYa = m2.ya();
            u2VarYa.getClass();
            String str = "UPDATE videoinfo2 SET status = 198, lastmodifytime = " + (System.currentTimeMillis() / 1000) + " WHERE masssendid > 0  AND status = 200";
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoInfoStorage", "fail all massSendInfos, sql %s", str);
            u2VarYa.f10016a.i("videoinfo2", str);
        }
    }
}
