package ja1;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ia1.j0;

/* loaded from: classes8.dex */
public class b extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f278785e;

    public b(f fVar) {
        this.f278785e = fVar;
    }

    @Override // de5.g
    public String getKey() {
        return "AppBrandDownloadWorker#TimerTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f278785e;
        m2.e("MicroMsg.AppBrandDownloadWorker", "call cronet time out taskid:%s,timeout:%d,url:%s", fVar.f278808v, Integer.valueOf(fVar.f278803q), this.f278785e.f278798i);
        if (this.f278785e.f278797h) {
            m2.e("MicroMsg.AppBrandDownloadWorker", "call cronet time out already callback", null);
        } else {
            this.f278785e.f278797h = true;
            f fVar2 = this.f278785e;
            fVar2.f278795f.d(fVar2.f278799m, fVar2.f278798i, "fail:time out", 5);
        }
        j0.D(1197L, 6L, 1L);
        if (x8.K0(this.f278785e.f278810x)) {
            return;
        }
        CronetLogic.cancelCronetTask(this.f278785e.f278810x);
    }
}
