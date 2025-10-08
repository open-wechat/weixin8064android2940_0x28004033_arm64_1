package lc5;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.iam_scan.q;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public String f297477a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f297478b;

    public final void a(q action) {
        o.g(action, "action");
        m2.j("MicroMsg.ScanKeyActionReporter", "reportScanKeyAction action: " + action, null);
        g0.INSTANCE.kvStat(33631, this.f297477a + ',' + this.f297478b + ',' + action.f202920d + ',' + System.currentTimeMillis());
    }
}
