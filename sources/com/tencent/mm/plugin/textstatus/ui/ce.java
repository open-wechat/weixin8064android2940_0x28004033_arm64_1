package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes5.dex */
public final class ce {

    /* renamed from: a, reason: collision with root package name */
    public int f163860a;

    /* renamed from: b, reason: collision with root package name */
    public int f163861b;

    public ce(int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        i17 = (i18 & 2) != 0 ? 0 : i17;
        this.f163860a = i16;
        this.f163861b = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ce)) {
            return false;
        }
        ce ceVar = (ce) obj;
        return this.f163860a == ceVar.f163860a && this.f163861b == ceVar.f163861b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f163860a) * 31) + Integer.hashCode(this.f163861b);
    }

    public String toString() {
        return "RedInfo(showType=" + this.f163860a + ", count=" + this.f163861b + ')';
    }
}
