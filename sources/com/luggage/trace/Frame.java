package com.luggage.trace;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r\u00a8\u0006$"}, d2 = {"Lcom/luggage/trace/Frame;", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "category", "startTime", "", "endTime", "thread", "(Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getEndTime", "()D", "setEndTime", "(D)V", "getName", "setName", "getStartTime", "setStartTime", "getThread", "setThread", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "trace_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class Frame {
    private String category;
    private double endTime;
    private String name;
    private double startTime;
    private String thread;

    public Frame(String name, String category, double d16, double d17, String thread) {
        o.g(name, "name");
        o.g(category, "category");
        o.g(thread, "thread");
        this.name = name;
        this.category = category;
        this.startTime = d16;
        this.endTime = d17;
        this.thread = thread;
    }

    public static /* synthetic */ Frame copy$default(Frame frame, String str, String str2, double d16, double d17, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = frame.name;
        }
        if ((i16 & 2) != 0) {
            str2 = frame.category;
        }
        String str4 = str2;
        if ((i16 & 4) != 0) {
            d16 = frame.startTime;
        }
        double d18 = d16;
        if ((i16 & 8) != 0) {
            d17 = frame.endTime;
        }
        double d19 = d17;
        if ((i16 & 16) != 0) {
            str3 = frame.thread;
        }
        return frame.copy(str, str4, d18, d19, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCategory() {
        return this.category;
    }

    /* renamed from: component3, reason: from getter */
    public final double getStartTime() {
        return this.startTime;
    }

    /* renamed from: component4, reason: from getter */
    public final double getEndTime() {
        return this.endTime;
    }

    /* renamed from: component5, reason: from getter */
    public final String getThread() {
        return this.thread;
    }

    public final Frame copy(String name, String category, double startTime, double endTime, String thread) {
        o.g(name, "name");
        o.g(category, "category");
        o.g(thread, "thread");
        return new Frame(name, category, startTime, endTime, thread);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Frame)) {
            return false;
        }
        Frame frame = (Frame) other;
        return o.b(this.name, frame.name) && o.b(this.category, frame.category) && Double.compare(this.startTime, frame.startTime) == 0 && Double.compare(this.endTime, frame.endTime) == 0 && o.b(this.thread, frame.thread);
    }

    public final String getCategory() {
        return this.category;
    }

    public final double getEndTime() {
        return this.endTime;
    }

    public final String getName() {
        return this.name;
    }

    public final double getStartTime() {
        return this.startTime;
    }

    public final String getThread() {
        return this.thread;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.category.hashCode()) * 31) + Double.hashCode(this.startTime)) * 31) + Double.hashCode(this.endTime)) * 31) + this.thread.hashCode();
    }

    public final void setCategory(String str) {
        o.g(str, "<set-?>");
        this.category = str;
    }

    public final void setEndTime(double d16) {
        this.endTime = d16;
    }

    public final void setName(String str) {
        o.g(str, "<set-?>");
        this.name = str;
    }

    public final void setStartTime(double d16) {
        this.startTime = d16;
    }

    public final void setThread(String str) {
        o.g(str, "<set-?>");
        this.thread = str;
    }

    public String toString() {
        return "Frame(name=" + this.name + ", category=" + this.category + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", thread=" + this.thread + ')';
    }
}
