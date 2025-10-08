package com.tencent.liteapp.gen;

/* loaded from: classes11.dex */
public interface LiteAppReporterDependency {
    boolean calcIsSample();

    String generateUUID();

    LiteAppMetricsInfo getMetricsInfo();

    void kvlog(int i16, String str);
}
