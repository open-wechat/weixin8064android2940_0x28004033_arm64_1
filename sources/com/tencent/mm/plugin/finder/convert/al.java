package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes3.dex */
public final class al {

    /* renamed from: a, reason: collision with root package name */
    public final int f97378a;

    /* renamed from: b, reason: collision with root package name */
    public final int f97379b;

    public al(int i16, int i17) {
        this.f97378a = i16;
        this.f97379b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof al)) {
            return false;
        }
        al alVar = (al) obj;
        return this.f97378a == alVar.f97378a && this.f97379b == alVar.f97379b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f97378a) * 31) + Integer.hashCode(this.f97379b);
    }

    public String toString() {
        return "MsgSceneData(scene=" + this.f97378a + ", requestScene=" + this.f97379b + ')';
    }
}
