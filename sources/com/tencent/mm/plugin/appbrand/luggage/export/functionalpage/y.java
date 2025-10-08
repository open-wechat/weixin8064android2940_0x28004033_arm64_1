package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

/* loaded from: classes5.dex */
public final class y extends a0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f80768a;

    public y(String str) {
        super(null);
        this.f80768a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && kotlin.jvm.internal.o.b(this.f80768a, ((y) obj).f80768a);
    }

    public int hashCode() {
        String str = this.f80768a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "InvokeCallbackContext(transitiveData=" + this.f80768a + ')';
    }
}
