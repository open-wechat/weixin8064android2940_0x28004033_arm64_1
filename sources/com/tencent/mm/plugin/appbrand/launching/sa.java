package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes5.dex */
public final class sa {

    /* renamed from: a, reason: collision with root package name */
    public final b71.j f80304a;

    /* renamed from: b, reason: collision with root package name */
    public final String f80305b;

    /* renamed from: c, reason: collision with root package name */
    public final int f80306c;

    /* renamed from: d, reason: collision with root package name */
    public final String f80307d;

    public sa(b71.j state, String pluginAppId, int i16, String str) {
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(pluginAppId, "pluginAppId");
        this.f80304a = state;
        this.f80305b = pluginAppId;
        this.f80306c = i16;
        this.f80307d = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa)) {
            return false;
        }
        sa saVar = (sa) obj;
        return this.f80304a == saVar.f80304a && kotlin.jvm.internal.o.b(this.f80305b, saVar.f80305b) && this.f80306c == saVar.f80306c && kotlin.jvm.internal.o.b(this.f80307d, saVar.f80307d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f80304a.hashCode() * 31) + this.f80305b.hashCode()) * 31) + Integer.hashCode(this.f80306c)) * 31;
        String str = this.f80307d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PendingPluginUpdateStatusChangeEvent(state=" + this.f80304a + ", pluginAppId=" + this.f80305b + ", pluginIntVersion=" + this.f80306c + ", pluginStringVersion=" + this.f80307d + ')';
    }
}
