package com.tencent.mm.plugin.textstatus.ui;

import java.util.List;

/* loaded from: classes3.dex */
public final class l7 {

    /* renamed from: a, reason: collision with root package name */
    public final String f164133a;

    /* renamed from: b, reason: collision with root package name */
    public final List f164134b;

    public l7(String str, List list) {
        this.f164133a = str;
        this.f164134b = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l7)) {
            return false;
        }
        l7 l7Var = (l7) obj;
        return kotlin.jvm.internal.o.b(this.f164133a, l7Var.f164133a) && kotlin.jvm.internal.o.b(this.f164134b, l7Var.f164134b);
    }

    public int hashCode() {
        String str = this.f164133a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List list = this.f164134b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ThirdInfo(sourceId=" + this.f164133a + ", jumpInfos=" + this.f164134b + ')';
    }
}
