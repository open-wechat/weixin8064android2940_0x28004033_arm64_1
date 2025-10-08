package com.tencent.mm.plugin.finder.live.viewmodel;

/* loaded from: classes.dex */
public final class e6 {

    /* renamed from: a, reason: collision with root package name */
    public final int f110625a;

    public e6(int i16) {
        this.f110625a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e6) && this.f110625a == ((e6) obj).f110625a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f110625a);
    }

    public String toString() {
        return "OptionInfo(key=" + this.f110625a + ')';
    }
}
