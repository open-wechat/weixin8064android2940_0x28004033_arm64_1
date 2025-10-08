package com.tencent.mm.pluginsdk.ui.chat;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class v5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f180276a;

    /* renamed from: b, reason: collision with root package name */
    public final int f180277b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f180278c;

    public v5(int i16, int i17, int[] loc) {
        kotlin.jvm.internal.o.g(loc, "loc");
        this.f180276a = i16;
        this.f180277b = i17;
        this.f180278c = loc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v5)) {
            return false;
        }
        v5 v5Var = (v5) obj;
        return this.f180276a == v5Var.f180276a && this.f180277b == v5Var.f180277b && kotlin.jvm.internal.o.b(this.f180278c, v5Var.f180278c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f180276a) * 31) + Integer.hashCode(this.f180277b)) * 31) + Arrays.hashCode(this.f180278c);
    }

    public String toString() {
        return "AnimViewParam(width=" + this.f180276a + ", height=" + this.f180277b + ", loc=" + Arrays.toString(this.f180278c) + ')';
    }
}
