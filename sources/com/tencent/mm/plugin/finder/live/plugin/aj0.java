package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class aj0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f105984a;

    public aj0(Object data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f105984a = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aj0) && kotlin.jvm.internal.o.b(this.f105984a, ((aj0) obj).f105984a);
    }

    public int hashCode() {
        return this.f105984a.hashCode();
    }

    public String toString() {
        return "WishBannerItem(data=" + this.f105984a + ')';
    }
}
