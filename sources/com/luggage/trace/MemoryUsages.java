package com.luggage.trace;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018"}, d2 = {"Lcom/luggage/trace/MemoryUsages;", "", "jsHeapSizeUsed", "", "allUsed", "startTime", "", "(JJD)V", "getAllUsed", "()J", "getJsHeapSizeUsed", "getStartTime", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trace_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class MemoryUsages {
    private final long allUsed;
    private final long jsHeapSizeUsed;
    private final double startTime;

    public MemoryUsages(long j16, long j17, double d16) {
        this.jsHeapSizeUsed = j16;
        this.allUsed = j17;
        this.startTime = d16;
    }

    public static /* synthetic */ MemoryUsages copy$default(MemoryUsages memoryUsages, long j16, long j17, double d16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = memoryUsages.jsHeapSizeUsed;
        }
        long j18 = j16;
        if ((i16 & 2) != 0) {
            j17 = memoryUsages.allUsed;
        }
        long j19 = j17;
        if ((i16 & 4) != 0) {
            d16 = memoryUsages.startTime;
        }
        return memoryUsages.copy(j18, j19, d16);
    }

    /* renamed from: component1, reason: from getter */
    public final long getJsHeapSizeUsed() {
        return this.jsHeapSizeUsed;
    }

    /* renamed from: component2, reason: from getter */
    public final long getAllUsed() {
        return this.allUsed;
    }

    /* renamed from: component3, reason: from getter */
    public final double getStartTime() {
        return this.startTime;
    }

    public final MemoryUsages copy(long jsHeapSizeUsed, long allUsed, double startTime) {
        return new MemoryUsages(jsHeapSizeUsed, allUsed, startTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemoryUsages)) {
            return false;
        }
        MemoryUsages memoryUsages = (MemoryUsages) other;
        return this.jsHeapSizeUsed == memoryUsages.jsHeapSizeUsed && this.allUsed == memoryUsages.allUsed && Double.compare(this.startTime, memoryUsages.startTime) == 0;
    }

    public final long getAllUsed() {
        return this.allUsed;
    }

    public final long getJsHeapSizeUsed() {
        return this.jsHeapSizeUsed;
    }

    public final double getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((Long.hashCode(this.jsHeapSizeUsed) * 31) + Long.hashCode(this.allUsed)) * 31) + Double.hashCode(this.startTime);
    }

    public String toString() {
        return "MemoryUsages(jsHeapSizeUsed=" + this.jsHeapSizeUsed + ", allUsed=" + this.allUsed + ", startTime=" + this.startTime + ')';
    }
}
