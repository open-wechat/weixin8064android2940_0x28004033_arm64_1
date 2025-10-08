package pn3;

import com.tencent.qbar.WxQBarResult;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import w80.q2;
import w80.s2;

/* loaded from: classes11.dex */
public class c implements q2 {

    /* renamed from: a */
    public final /* synthetic */ String[][] f329067a;

    /* renamed from: b */
    public final /* synthetic */ CountDownLatch f329068b;

    public c(d dVar, String[][] strArr, CountDownLatch countDownLatch) {
        this.f329067a = strArr;
        this.f329068b = countDownLatch;
    }

    @Override // w80.q2
    public void a(long j16, s2 s2Var) {
        List list = s2Var.f389768a;
        if (list != null) {
            String[] strArr = new String[list.size()];
            Iterator it = s2Var.f389768a.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                strArr[i16] = ((WxQBarResult) it.next()).f237465f;
                i16++;
            }
            synchronized (this.f329067a) {
                this.f329067a[0] = strArr;
            }
        }
        this.f329068b.countDown();
    }
}
