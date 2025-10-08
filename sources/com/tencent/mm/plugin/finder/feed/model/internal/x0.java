package com.tencent.mm.plugin.finder.feed.model.internal;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f102198a;

    /* renamed from: b, reason: collision with root package name */
    public int f102199b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f102200c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f102201d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f102202e;

    public x0(int i16, int i17, LinkedList changeIndex, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(changeIndex, "changeIndex");
        this.f102198a = i16;
        this.f102199b = i17;
        this.f102200c = changeIndex;
        this.f102201d = z16;
        this.f102202e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f102198a == x0Var.f102198a && this.f102199b == x0Var.f102199b && kotlin.jvm.internal.o.b(this.f102200c, x0Var.f102200c) && this.f102201d == x0Var.f102201d && this.f102202e == x0Var.f102202e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f102198a) * 31) + Integer.hashCode(this.f102199b)) * 31) + this.f102200c.hashCode()) * 31) + Boolean.hashCode(this.f102201d)) * 31) + Boolean.hashCode(this.f102202e);
    }

    public String toString() {
        return "MergeResult(insertIndex=" + this.f102198a + ", insertCount=" + this.f102199b + ", changeIndex=" + this.f102200c + ", isRemoveBeforeInsert=" + this.f102201d + ", dataReplace=" + this.f102202e + ')';
    }

    public /* synthetic */ x0(int i16, int i17, LinkedList linkedList, boolean z16, boolean z17, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, i17, linkedList, (i18 & 8) != 0 ? false : z16, (i18 & 16) != 0 ? false : z17);
    }
}
