package com.tencent.mm.plugin.finder.feed.model;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s9 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f102466a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f102467b;

    /* renamed from: c, reason: collision with root package name */
    public final int f102468c;

    /* renamed from: d, reason: collision with root package name */
    public final d f102469d;

    /* renamed from: e, reason: collision with root package name */
    public final String f102470e;

    public s9(ArrayList dataList, com.tencent.mm.protobuf.g gVar, int i16, d dVar, String stack, int i17, kotlin.jvm.internal.i iVar) {
        if ((i17 & 16) != 0) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            stack = com.tencent.mm.sdk.platformtools.c4.b(true);
            kotlin.jvm.internal.o.f(stack, "toString(...)");
        }
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(stack, "stack");
        this.f102466a = dataList;
        this.f102467b = gVar;
        this.f102468c = i16;
        this.f102469d = dVar;
        this.f102470e = stack;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s9)) {
            return false;
        }
        s9 s9Var = (s9) obj;
        return kotlin.jvm.internal.o.b(this.f102466a, s9Var.f102466a) && kotlin.jvm.internal.o.b(this.f102467b, s9Var.f102467b) && this.f102468c == s9Var.f102468c && kotlin.jvm.internal.o.b(this.f102469d, s9Var.f102469d) && kotlin.jvm.internal.o.b(this.f102470e, s9Var.f102470e);
    }

    public int hashCode() {
        int iHashCode = this.f102466a.hashCode() * 31;
        com.tencent.mm.protobuf.g gVar = this.f102467b;
        int iHashCode2 = (((iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31) + Integer.hashCode(this.f102468c)) * 31;
        d dVar = this.f102469d;
        return ((iHashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 31) + this.f102470e.hashCode();
    }

    public String toString() {
        return "LoaderCache(dataList=" + this.f102466a + ", lastBuffer=" + this.f102467b + ", position=" + this.f102468c + ", customData=" + this.f102469d + ", stack=" + this.f102470e + ')';
    }
}
