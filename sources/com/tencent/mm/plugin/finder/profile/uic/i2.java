package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.protocal.protobuf.FinderObject;

/* loaded from: classes2.dex */
public final class i2 extends com.tencent.mm.plugin.finder.feed.model.d {

    /* renamed from: a, reason: collision with root package name */
    public final int f116904a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderObject f116905b;

    public i2(int i16, FinderObject feedObject) {
        kotlin.jvm.internal.o.g(feedObject, "feedObject");
        this.f116904a = i16;
        this.f116905b = feedObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return this.f116904a == i2Var.f116904a && kotlin.jvm.internal.o.b(this.f116905b, i2Var.f116905b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f116904a) * 31) + this.f116905b.hashCode();
    }

    public String toString() {
        return "FinderProfileAdFeed(pos=" + this.f116904a + ", feedObject=" + this.f116905b + ')';
    }
}
