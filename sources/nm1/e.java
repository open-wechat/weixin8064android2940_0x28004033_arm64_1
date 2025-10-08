package nm1;

import com.tencent.mm.sdk.platformtools.m2;
import gm1.t0;

/* loaded from: classes2.dex */
public class e implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.ShareCardDataMgr", "begin to delelteAllIllegalStatusCard()", null);
        m2.j("MicroMsg.ShareCardInfoStorage", "delelteAllIllegalStatusCard updateRet is " + (t0.Sa().f320873d.i("ShareCardInfo", "delete from ShareCardInfo where (status=1 OR status=2 OR status=3 OR status=4 OR status=6)") ? 1 : 0), null);
        m2.j("MicroMsg.ShareCardDataMgr", "end to delelteAllIllegalStatusCard()", null);
    }
}
