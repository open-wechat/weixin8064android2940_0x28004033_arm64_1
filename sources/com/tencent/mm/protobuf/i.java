package com.tencent.mm.protobuf;

import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final j f181697a;

    /* renamed from: b, reason: collision with root package name */
    public Object f181698b;

    public i(j attr, Object obj, int i16, kotlin.jvm.internal.i iVar) {
        obj = (i16 & 2) != 0 ? null : obj;
        o.g(attr, "attr");
        this.f181697a = attr;
        this.f181698b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!o.b(this.f181697a.f181700b, iVar.f181697a.f181700b)) {
            return false;
        }
        if (o.b(this.f181698b, iVar.f181698b)) {
            return true;
        }
        Object obj2 = this.f181698b;
        if (!(obj2 instanceof List) || !(iVar.f181698b instanceof List)) {
            if (!(obj2 instanceof e) || !(iVar.f181698b instanceof e)) {
                return false;
            }
            o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.protobuf.BaseProto3Buf");
            Object obj3 = iVar.f181698b;
            o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.protobuf.BaseProto3Buf");
            return ((e) obj2).compareContent((e) obj3);
        }
        o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List list = (List) obj2;
        Object obj4 = iVar.f181698b;
        o.e(obj4, "null cannot be cast to non-null type kotlin.collections.List<*>");
        List list2 = (List) obj4;
        if (list.size() != list2.size()) {
            return false;
        }
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (!o.b(list.get(i16), list2.get(i16))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = this.f181697a.hashCode() * 31;
        Object obj = this.f181698b;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        Object obj = this.f181698b;
        j jVar = this.f181697a;
        if (obj != null) {
            return jVar + " => " + obj;
        }
        return jVar + " => " + jVar.f181704f + "(default)";
    }
}
