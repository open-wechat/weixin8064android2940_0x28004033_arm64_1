package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes2.dex */
public final class r9 {

    /* renamed from: a, reason: collision with root package name */
    public final int f97044a;

    /* renamed from: b, reason: collision with root package name */
    public final int f97045b;

    /* renamed from: c, reason: collision with root package name */
    public final String f97046c;

    public r9(int i16, int i17, String topic) {
        kotlin.jvm.internal.o.g(topic, "topic");
        this.f97044a = i16;
        this.f97045b = i17;
        this.f97046c = topic;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9)) {
            return false;
        }
        r9 r9Var = (r9) obj;
        return this.f97044a == r9Var.f97044a && this.f97045b == r9Var.f97045b && kotlin.jvm.internal.o.b(this.f97046c, r9Var.f97046c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f97044a) * 31) + Integer.hashCode(this.f97045b)) * 31) + this.f97046c.hashCode();
    }

    public String toString() {
        return "TopicStringInfo(start=" + this.f97044a + ", count=" + this.f97045b + ", topic=" + this.f97046c + ')';
    }
}
