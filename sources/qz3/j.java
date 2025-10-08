package qz3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import xv.z;

/* loaded from: classes3.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f341235d;

    public j(Map.Entry entry) {
        this.f341235d = entry;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$removeTask$1$1");
        z zVar = (z) n0.c(z.class);
        Map.Entry entry = this.f341235d;
        ((wv.l) zVar).ga((String) entry.getValue());
        m2.j("MicroMsg.ImproveImageDownloadUtil", "exec removeTask task id:" + ((String) entry.getKey()), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveImageDownloadUtil$removeTask$1$1");
    }
}
