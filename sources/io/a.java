package io;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public String f271255a;

    /* renamed from: b, reason: collision with root package name */
    public final List f271256b;

    public a() {
        ArrayList arrayList = new ArrayList();
        this.f271255a = "";
        this.f271256b = arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f271255a, aVar.f271255a) && o.b(this.f271256b, aVar.f271256b);
    }

    public int hashCode() {
        return (this.f271255a.hashCode() * 31) + this.f271256b.hashCode();
    }

    public String toString() {
        return "FullScreenMpLinkInfo(urlPrefix=" + this.f271255a + ", showTypeList=" + this.f271256b + ')';
    }
}
