package com.tencent.mm.ui.conversation;

/* loaded from: classes10.dex */
public final class u7 {

    /* renamed from: a, reason: collision with root package name */
    public long f195237a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f195238b = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f195239c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f195240d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f195241e = 0;

    public String toString() {
        try {
            return String.format("total=%d, hit=%d [%.2f%%], reset,fill=%d, %d [%.2f%%], compare=%d [%.2f%%]", Long.valueOf(this.f195237a), Long.valueOf(this.f195238b), Float.valueOf((this.f195238b * 100.0f) / this.f195237a), Long.valueOf(this.f195239c), Long.valueOf(this.f195240d), Float.valueOf((this.f195239c * 100.0f) / this.f195240d), Long.valueOf(this.f195241e), Float.valueOf((this.f195241e * 100.0f) / this.f195237a));
        } catch (Throwable unused) {
            return "total=" + this.f195237a + "hit=" + this.f195238b + "clearWindow=" + this.f195239c + "fillWindow=" + this.f195240d + "compare=" + this.f195241e;
        }
    }
}
