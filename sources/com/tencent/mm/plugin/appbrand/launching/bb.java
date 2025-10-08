package com.tencent.mm.plugin.appbrand.launching;

import java.util.List;

/* loaded from: classes5.dex */
public final class bb {

    /* renamed from: b */
    public static final ab f79645b = new ab(null);

    /* renamed from: a */
    public final List f79646a;

    public bb(List authItemList) {
        kotlin.jvm.internal.o.g(authItemList, "authItemList");
        this.f79646a = authItemList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bb) && kotlin.jvm.internal.o.b(this.f79646a, ((bb) obj).f79646a);
    }

    public int hashCode() {
        return this.f79646a.hashCode();
    }

    public String toString() {
        return "PrefetchGetSettingAuthInfoResponse(authItemList=" + this.f79646a + ')';
    }
}
