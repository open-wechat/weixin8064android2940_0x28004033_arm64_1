package t90;

import com.tencent.mm.autogen.events.StatusNotifyFunctionEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class i6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ StatusNotifyFunctionEvent f362505d;

    public i6(j6 j6Var, StatusNotifyFunctionEvent statusNotifyFunctionEvent) {
        this.f362505d = statusNotifyFunctionEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListener$1");
        int i16 = (int) this.f362505d.f52208g.f214509c;
        com.tencent.mm.plugin.sns.storage.r1 r1VarQb = com.tencent.mm.plugin.sns.model.l4.Qb();
        r1VarQb.getClass();
        SnsMethodCalculate.markStartTimeMs("updateToRead", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        String str = " update SnsComment set isRead = 1, isReminding = 0 where isRead = 0 and  createTime <= " + i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentStorage", "updateToread " + str, null);
        boolean zI = r1VarQb.f156381d.i("SnsComment", str);
        SnsMethodCalculate.markEndTimeMs("updateToRead", "com.tencent.mm.plugin.sns.storage.SnsCommentStorage");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StatusNotifyFunctionListener", "update msg read " + zI, null);
        com.tencent.mm.plugin.sns.model.c3.L();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.feature.sns.listener.StatusNotifyFunctionListener$1");
    }
}
