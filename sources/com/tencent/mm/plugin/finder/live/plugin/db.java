package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class db {

    /* renamed from: a, reason: collision with root package name */
    public final int f106352a;

    /* renamed from: b, reason: collision with root package name */
    public final int f106353b;

    /* renamed from: c, reason: collision with root package name */
    public final int f106354c;

    /* renamed from: d, reason: collision with root package name */
    public final int f106355d;

    public db(int i16, int i17, int i18, int i19) {
        this.f106352a = i16;
        this.f106353b = i17;
        this.f106354c = i18;
        this.f106355d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof db)) {
            return false;
        }
        db dbVar = (db) obj;
        return this.f106352a == dbVar.f106352a && this.f106353b == dbVar.f106353b && this.f106354c == dbVar.f106354c && this.f106355d == dbVar.f106355d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f106352a) * 31) + Integer.hashCode(this.f106353b)) * 31) + Integer.hashCode(this.f106354c)) * 31) + Integer.hashCode(this.f106355d);
    }

    public String toString() {
        return "AnchorLocationSize(posX=" + this.f106352a + ", posY=" + this.f106353b + ", width=" + this.f106354c + ", height=" + this.f106355d + ')';
    }
}
