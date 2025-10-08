package com.tencent.mm.plugin.lite.utils;

import com.tencent.liteapp.gen.LiteAppMetricsInfo;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.LiteAppReporterDependency;
import com.tencent.mm.plugin.lite.w;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import hi5.e;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import qy1.d;
import wk5.n0;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007\u00a2\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/lite/utils/LiteAppReporterDependencyImpl;", "Lcom/tencent/liteapp/gen/LiteAppReporterDependency;", "", "logid", "", "logString", "Loh5/f0;", "kvlog", "Lcom/tencent/liteapp/gen/LiteAppMetricsInfo;", "getMetricsInfo", "generateUUID", "", "calcIsSample", "<init>", "()V", "Companion", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class LiteAppReporterDependencyImpl implements LiteAppReporterDependency {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String STATUS_MAIN_PROCESS_START = "LARS_MainProcessStart";
    public static final String TAG = "MicroMsg.LiteAppReporterDependencyImpl";

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/lite/utils/LiteAppReporterDependencyImpl$Companion;", "", "()V", "STATUS_MAIN_PROCESS_START", "", "TAG", "getLiteAppReporter", "Lcom/tencent/liteapp/gen/LiteAppReporter;", "appId", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LiteAppReporter getLiteAppReporter(String appId) {
            o.g(appId, "appId");
            w.initLib();
            LiteAppReporter liteAppReporterCreate = LiteAppReporter.create(appId, new LiteAppReporterDependencyImpl());
            o.f(liteAppReporterCreate, "create(...)");
            return liteAppReporterCreate;
        }
    }

    @Override // com.tencent.liteapp.gen.LiteAppReporterDependency
    public boolean calcIsSample() throws NumberFormatException {
        String strJ = d.g().j("clicfg_liteapp_reporter_sampling_rate", "0", true, true);
        o.d(strJ);
        double d16 = Double.parseDouble(strJ);
        if (d16 < 0.0d) {
            d16 = 0.0d;
        }
        if (d16 > 1.0d) {
            d16 = 1.0d;
        }
        return e.f262034d.j() < d16;
    }

    @Override // com.tencent.liteapp.gen.LiteAppReporterDependency
    public String generateUUID() {
        String string = UUID.randomUUID().toString();
        o.f(string, "toString(...)");
        return string;
    }

    @Override // com.tencent.liteapp.gen.LiteAppReporterDependency
    public LiteAppMetricsInfo getMetricsInfo() {
        return new LiteAppMetricsInfo(0L, 0L, 0L);
    }

    @Override // com.tencent.liteapp.gen.LiteAppReporterDependency
    public void kvlog(int i16, String str) {
        if (str == null || n0.K(str)) {
            m2.e(TAG, "kvlog: logString is null or empty", null);
        } else {
            g0.INSTANCE.kvStat(i16, str);
        }
    }
}
