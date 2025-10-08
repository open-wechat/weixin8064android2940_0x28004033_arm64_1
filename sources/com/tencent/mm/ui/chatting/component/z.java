package com.tencent.mm.ui.chatting.component;

/* loaded from: classes14.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final q f188393a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f188394b;

    public z(q statInfo) {
        kotlin.jvm.internal.o.g(statInfo, "statInfo");
        this.f188393a = statInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && kotlin.jvm.internal.o.b(this.f188393a, ((z) obj).f188393a);
    }

    public int hashCode() {
        return this.f188393a.hashCode();
    }

    public String toString() {
        return "StatefulAppMsgWxaStatInfo(statInfo=" + this.f188393a + ')';
    }
}
