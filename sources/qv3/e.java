package qv3;

import com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GLViewContainer f340526d;

    public e(GLViewContainer gLViewContainer) {
        this.f340526d = gLViewContainer;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$2");
        GLViewContainer gLViewContainer = this.f340526d;
        Iterator it = GLViewContainer.a(gLViewContainer).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
            aVar.f340514r = false;
            aVar.f340510n = 0;
            aVar.f340504h = null;
            SnsMethodCalculate.markEndTimeMs("onDetach", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLDrawable");
        }
        GLViewContainer.a(gLViewContainer).clear();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$2");
    }
}
