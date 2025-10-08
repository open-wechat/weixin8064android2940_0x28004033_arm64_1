package hw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f265481d;

    public h(i iVar) {
        this.f265481d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$2$1");
        i iVar = this.f265481d;
        if (iVar.f265482d.i()) {
            m2.j("HalfSubscribeController", "mmBottomSheet tryHide due to closeIv click", null);
            iVar.f265482d.t();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.controller.HalfSubscribeController$2$1");
    }
}
