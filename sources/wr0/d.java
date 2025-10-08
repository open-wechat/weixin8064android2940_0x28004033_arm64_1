package wr0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public int f416719a;

    /* renamed from: b, reason: collision with root package name */
    public final String f416720b;

    /* renamed from: c, reason: collision with root package name */
    public int f416721c;

    /* renamed from: d, reason: collision with root package name */
    public int f416722d;

    public d(String taskId, int i16, int i17) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        this.f416720b = taskId;
        this.f416721c = i16;
        this.f416722d = i17;
    }

    public final void a(int i16, int i17) {
        m2.j("MicroMsg.AIGC.AIMediaGeneratePollingTask", "update QueryState: currentInterval:" + this.f416721c + " nextInterval:" + i16 + " currentMaxCount: " + this.f416722d + ", nextQueryCount:" + i17, null);
        this.f416721c = i16;
        this.f416722d = i17;
        this.f416719a = 0;
    }

    public String toString() {
        return "QueryState(serverTasKId='" + this.f416720b + "', clientRetryCount=" + this.f416719a + " serverInterval=" + this.f416721c + ", serverQueryMaxCount=" + this.f416722d + ')';
    }
}
