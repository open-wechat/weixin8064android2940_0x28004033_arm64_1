package vk2;

import sf2.j5;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final j5 f383744a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f383745b;

    public e(j5 shopItem, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(shopItem, "shopItem");
        this.f383744a = shopItem;
        this.f383745b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f383744a, eVar.f383744a) && this.f383745b == eVar.f383745b;
    }

    public int hashCode() {
        return (this.f383744a.hashCode() * 31) + Boolean.hashCode(this.f383745b);
    }

    public String toString() {
        return "EditData(shopItem=" + this.f383744a + ", select=" + this.f383745b + ')';
    }
}
