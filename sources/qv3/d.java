package qv3;

import com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f340524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GLViewContainer f340525e;

    public d(GLViewContainer gLViewContainer, a aVar) {
        this.f340525e = gLViewContainer;
        this.f340524d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$1");
        GLViewContainer gLViewContainer = this.f340525e;
        ArrayList arrayListA = GLViewContainer.a(gLViewContainer);
        a aVar = this.f340524d;
        arrayListA.add(aVar);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        boolean z16 = gLViewContainer.f153793g;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
            int i16 = gLViewContainer.f153794h;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer");
            aVar.d(gLViewContainer, i16);
            if (GLViewContainer.b(gLViewContainer) != 0 && GLViewContainer.c(gLViewContainer) != 0) {
                aVar.e(GLViewContainer.b(gLViewContainer), GLViewContainer.c(gLViewContainer));
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.gllib.GLViewContainer$1");
    }
}
