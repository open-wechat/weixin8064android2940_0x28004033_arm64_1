package com.tencent.mm.plugin.magicbrush;

import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class m5 {

    /* renamed from: a, reason: collision with root package name */
    public final String f139328a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f139329b;

    public m5(String instanceName, WeakReference context) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(context, "context");
        this.f139328a = instanceName;
        this.f139329b = context;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5)) {
            return false;
        }
        m5 m5Var = (m5) obj;
        return kotlin.jvm.internal.o.b(this.f139328a, m5Var.f139328a) && kotlin.jvm.internal.o.b(this.f139329b, m5Var.f139329b);
    }

    public int hashCode() {
        return (this.f139328a.hashCode() * 31) + this.f139329b.hashCode();
    }

    public String toString() {
        return "BizCallbackInfo(instanceName=" + this.f139328a + ", context=" + this.f139329b + ')';
    }
}
