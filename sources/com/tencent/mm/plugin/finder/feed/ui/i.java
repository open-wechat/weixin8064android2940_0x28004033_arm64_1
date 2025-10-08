package com.tencent.mm.plugin.finder.feed.ui;

import wq4.o41;

/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final int f104381a;

    /* renamed from: b, reason: collision with root package name */
    public final o41 f104382b;

    public i(int i16, o41 request) {
        kotlin.jvm.internal.o.g(request, "request");
        this.f104381a = i16;
        this.f104382b = request;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f104381a == iVar.f104381a && kotlin.jvm.internal.o.b(this.f104382b, iVar.f104382b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f104381a) * 31) + this.f104382b.hashCode();
    }

    public String toString() {
        return "RelatedRequest(scene=" + this.f104381a + ", request=" + this.f104382b + ')';
    }
}
