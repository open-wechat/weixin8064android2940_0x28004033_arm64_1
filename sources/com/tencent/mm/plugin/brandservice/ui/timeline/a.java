package com.tencent.mm.plugin.brandservice.ui.timeline;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f88674a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f88675b;

    public a(String name, di5.a execute) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(execute, "execute");
        this.f88674a = name;
        this.f88675b = execute;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f88674a, aVar.f88674a) && kotlin.jvm.internal.o.b(this.f88675b, aVar.f88675b);
    }

    public int hashCode() {
        return (this.f88674a.hashCode() * 31) + this.f88675b.hashCode();
    }

    public String toString() {
        return "TestItem(name=" + this.f88674a + ", execute=" + this.f88675b + ')';
    }
}
