package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes3.dex */
public final class kn {

    /* renamed from: a, reason: collision with root package name */
    public final String f191678a;

    /* renamed from: b, reason: collision with root package name */
    public final String f191679b;

    public kn(String topic, String content) {
        kotlin.jvm.internal.o.g(topic, "topic");
        kotlin.jvm.internal.o.g(content, "content");
        this.f191678a = topic;
        this.f191679b = content;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn)) {
            return false;
        }
        kn knVar = (kn) obj;
        return kotlin.jvm.internal.o.b(this.f191678a, knVar.f191678a) && kotlin.jvm.internal.o.b(this.f191679b, knVar.f191679b);
    }

    public int hashCode() {
        return (this.f191678a.hashCode() * 31) + this.f191679b.hashCode();
    }

    public String toString() {
        return "InfoItem(topic=" + this.f191678a + ", content=" + this.f191679b + ')';
    }
}
