package com.luggage.trace;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f\u00a8\u0006 "}, d2 = {"Lcom/luggage/trace/Event;", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "category", "startTime", "", "thread", "(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "setCategory", "(Ljava/lang/String;)V", "getName", "setName", "getStartTime", "()D", "setStartTime", "(D)V", "getThread", "setThread", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "trace_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class Event {
    private String category;
    private String name;
    private double startTime;
    private String thread;

    public Event(String name, String category, double d16, String thread) {
        o.g(name, "name");
        o.g(category, "category");
        o.g(thread, "thread");
        this.name = name;
        this.category = category;
        this.startTime = d16;
        this.thread = thread;
    }

    public static /* synthetic */ Event copy$default(Event event, String str, String str2, double d16, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = event.name;
        }
        if ((i16 & 2) != 0) {
            str2 = event.category;
        }
        String str4 = str2;
        if ((i16 & 4) != 0) {
            d16 = event.startTime;
        }
        double d17 = d16;
        if ((i16 & 8) != 0) {
            str3 = event.thread;
        }
        return event.copy(str, str4, d17, str3);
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
    public final String getThread() {
        return this.thread;
    }

    public final Event copy(String name, String category, double startTime, String thread) {
        o.g(name, "name");
        o.g(category, "category");
        o.g(thread, "thread");
        return new Event(name, category, startTime, thread);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return o.b(this.name, event.name) && o.b(this.category, event.category) && Double.compare(this.startTime, event.startTime) == 0 && o.b(this.thread, event.thread);
    }

    public final String getCategory() {
        return this.category;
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
        return (((((this.name.hashCode() * 31) + this.category.hashCode()) * 31) + Double.hashCode(this.startTime)) * 31) + this.thread.hashCode();
    }

    public final void setCategory(String str) {
        o.g(str, "<set-?>");
        this.category = str;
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
        return "Event(name=" + this.name + ", category=" + this.category + ", startTime=" + this.startTime + ", thread=" + this.thread + ')';
    }
}
