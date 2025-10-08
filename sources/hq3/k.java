package hq3;

import com.tencent.mm.plugin.shake.ui.ShakeReportUI;
import eq3.h0;
import eq3.x;

/* loaded from: classes9.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f264384d;

    public k(m mVar) {
        this.f264384d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        m mVar = this.f264384d;
        d dVar = mVar.f264389g;
        dVar.f264355a = 3;
        mVar.f264388f = 3;
        dVar.f264367m = h0.fa().f264354f;
        x xVar = mVar.f223185d;
        if (xVar != null) {
            ((ShakeReportUI) xVar).Q6(1250, mVar.f264389g, 2L);
        }
    }
}
