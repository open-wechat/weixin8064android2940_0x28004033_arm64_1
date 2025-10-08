package com.tencent.mm.plugin.finder.live.widget;

/* loaded from: classes.dex */
public final class nc {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f112603a;

    /* renamed from: b, reason: collision with root package name */
    public final String f112604b;

    /* renamed from: c, reason: collision with root package name */
    public final String f112605c;

    public nc(boolean z16, String desc, String descExtend) {
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(descExtend, "descExtend");
        this.f112603a = z16;
        this.f112604b = desc;
        this.f112605c = descExtend;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nc)) {
            return false;
        }
        nc ncVar = (nc) obj;
        return this.f112603a == ncVar.f112603a && kotlin.jvm.internal.o.b(this.f112604b, ncVar.f112604b) && kotlin.jvm.internal.o.b(this.f112605c, ncVar.f112605c);
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f112603a) * 31) + this.f112604b.hashCode()) * 31) + this.f112605c.hashCode();
    }

    public String toString() {
        return "EditResult(isNewWay=" + this.f112603a + ", desc=" + this.f112604b + ", descExtend=" + this.f112605c + ')';
    }
}
