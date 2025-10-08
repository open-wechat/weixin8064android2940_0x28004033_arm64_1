package qv3;

import com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GLViewContainer f340527d;

    public f(GLViewContainer gLViewContainer) {
        this.f340527d = gLViewContainer;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$4");
        int i16 = GLViewContainer.f153789q;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        GLViewContainer gLViewContainer = this.f340527d;
        boolean z16 = gLViewContainer.f153793g;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        if (z16 && GLViewContainer.b(gLViewContainer) != 0 && GLViewContainer.c(gLViewContainer) != 0) {
            Iterator it = GLViewContainer.a(gLViewContainer).iterator();
            while (it.hasNext()) {
                ((a) it.next()).e(GLViewContainer.b(gLViewContainer), GLViewContainer.c(gLViewContainer));
            }
            gLViewContainer.g(GLViewContainer.b(gLViewContainer), GLViewContainer.c(gLViewContainer));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$4");
    }
}
