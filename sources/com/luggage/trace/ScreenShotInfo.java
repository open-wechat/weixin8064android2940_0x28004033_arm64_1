package com.luggage.trace;

import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2 = {"Lcom/luggage/trace/ScreenShotInfo;", "", "data", "", "startTime", "", "(Ljava/lang/String;D)V", "getData", "()Ljava/lang/String;", "getStartTime", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "trace_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class ScreenShotInfo {
    private final String data;
    private final double startTime;

    public ScreenShotInfo(String data, double d16) {
        o.g(data, "data");
        this.data = data;
        this.startTime = d16;
    }

    public static /* synthetic */ ScreenShotInfo copy$default(ScreenShotInfo screenShotInfo, String str, double d16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = screenShotInfo.data;
        }
        if ((i16 & 2) != 0) {
            d16 = screenShotInfo.startTime;
        }
        return screenShotInfo.copy(str, d16);
    }

    /* renamed from: component1, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* renamed from: component2, reason: from getter */
    public final double getStartTime() {
        return this.startTime;
    }

    public final ScreenShotInfo copy(String data, double startTime) {
        o.g(data, "data");
        return new ScreenShotInfo(data, startTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenShotInfo)) {
            return false;
        }
        ScreenShotInfo screenShotInfo = (ScreenShotInfo) other;
        return o.b(this.data, screenShotInfo.data) && Double.compare(this.startTime, screenShotInfo.startTime) == 0;
    }

    public final String getData() {
        return this.data;
    }

    public final double getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + Double.hashCode(this.startTime);
    }

    public String toString() {
        return "ScreenShotInfo(data=" + this.data + ", startTime=" + this.startTime + ')';
    }
}
