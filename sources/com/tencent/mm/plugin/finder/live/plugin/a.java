package com.tencent.mm.plugin.finder.live.plugin;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f105896a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f105897b;

    public a(boolean z16, ArrayList data, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        data = (i16 & 2) != 0 ? new ArrayList() : data;
        kotlin.jvm.internal.o.g(data, "data");
        this.f105896a = z16;
        this.f105897b = data;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f105896a == aVar.f105896a && kotlin.jvm.internal.o.b(this.f105897b, aVar.f105897b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f105896a) * 31) + this.f105897b.hashCode();
    }

    public String toString() {
        return "AudioStateData(isReady=" + this.f105896a + ", data=" + this.f105897b + ')';
    }
}
