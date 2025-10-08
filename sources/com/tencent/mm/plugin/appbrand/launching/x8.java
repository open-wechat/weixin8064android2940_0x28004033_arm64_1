package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes5.dex */
public final class x8 extends y8 {

    /* renamed from: a, reason: collision with root package name */
    public final String f80513a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(String value) {
        super(null);
        kotlin.jvm.internal.o.g(value, "value");
        this.f80513a = value;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(x8.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.launching.LaunchTimeoutFallbackBackupWxaAttrUtils.KEY.USERNAME");
        return kotlin.jvm.internal.o.b(this.f80513a, ((x8) obj).f80513a);
    }

    public int hashCode() {
        return this.f80513a.hashCode();
    }

    public String toString() {
        return "USERNAME(value=" + this.f80513a + ')';
    }
}
