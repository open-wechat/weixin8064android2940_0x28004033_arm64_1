package sl3;

import com.tencent.mars.smc.SmcLogic;

/* loaded from: classes11.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f357248d;

    public i(h hVar) {
        this.f357248d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SmcLogic.OnReportResp(3, -1, null, this.f357248d.f357242h);
    }
}
