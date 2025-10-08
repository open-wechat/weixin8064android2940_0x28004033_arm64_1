package com.tencent.mm.ui.chatting.component;

/* loaded from: classes5.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f188275a;

    /* renamed from: b, reason: collision with root package name */
    public final String f188276b;

    /* renamed from: c, reason: collision with root package name */
    public final int f188277c;

    /* renamed from: d, reason: collision with root package name */
    public final int f188278d;

    /* renamed from: e, reason: collision with root package name */
    public final long f188279e;

    /* renamed from: f, reason: collision with root package name */
    public long f188280f;

    public w(String sessionId, String chatName, int i16, int i17) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(chatName, "chatName");
        this.f188275a = sessionId;
        this.f188276b = chatName;
        this.f188277c = i16;
        this.f188278d = i17;
        this.f188279e = System.currentTimeMillis();
        this.f188280f = -1L;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.o.b(this.f188275a, wVar.f188275a) && kotlin.jvm.internal.o.b(this.f188276b, wVar.f188276b) && this.f188277c == wVar.f188277c && this.f188278d == wVar.f188278d;
    }

    public int hashCode() {
        return (((((this.f188275a.hashCode() * 31) + this.f188276b.hashCode()) * 31) + Integer.hashCode(this.f188277c)) * 31) + Integer.hashCode(this.f188278d);
    }

    public String toString() {
        return "ChattingStatInfo(sessionId='" + this.f188275a + "', chatName='" + this.f188276b + "', chatType=" + this.f188277c + ", chatRoomUserCountOnEnter=" + this.f188278d + ", enterTime=" + this.f188279e + ", exitTime=" + this.f188280f + ')';
    }
}
