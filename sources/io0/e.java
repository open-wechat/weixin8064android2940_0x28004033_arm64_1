package io0;

import do0.h;
import kotlin.jvm.internal.o;
import wq4.o34;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final h f271475a;

    /* renamed from: b, reason: collision with root package name */
    public final o34 f271476b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f271477c;

    public e(h uniqueHexKey, o34 o34Var, boolean z16) {
        o.g(uniqueHexKey, "uniqueHexKey");
        this.f271475a = uniqueHexKey;
        this.f271476b = o34Var;
        this.f271477c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f271475a, eVar.f271475a) && o.b(this.f271476b, eVar.f271476b) && this.f271477c == eVar.f271477c;
    }

    public int hashCode() {
        int iHashCode = this.f271475a.hashCode() * 31;
        o34 o34Var = this.f271476b;
        return ((iHashCode + (o34Var == null ? 0 : o34Var.hashCode())) * 31) + Boolean.hashCode(this.f271477c);
    }

    public String toString() {
        return "SubtitleResultData(uniqueHexKey=" + this.f271475a + ", subtitleData=" + this.f271476b + ", isGroupCompleted=" + this.f271477c + ')';
    }
}
