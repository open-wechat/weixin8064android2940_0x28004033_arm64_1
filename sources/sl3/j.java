package sl3;

import com.tencent.mars.smc.SmcLogic;

/* loaded from: classes11.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f357249d;

    public j(h hVar) {
        this.f357249d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SmcLogic.OnReportResp(3, -1, null, this.f357249d.f357242h);
    }
}
