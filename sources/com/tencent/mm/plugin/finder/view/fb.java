package com.tencent.mm.plugin.finder.view;

import android.graphics.Point;

/* loaded from: classes3.dex */
public final class fb {

    /* renamed from: a, reason: collision with root package name */
    public final Point f124190a;

    /* renamed from: b, reason: collision with root package name */
    public final gb f124191b;

    public fb(Point popupWindowPos, gb direction) {
        kotlin.jvm.internal.o.g(popupWindowPos, "popupWindowPos");
        kotlin.jvm.internal.o.g(direction, "direction");
        this.f124190a = popupWindowPos;
        this.f124191b = direction;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fb)) {
            return false;
        }
        fb fbVar = (fb) obj;
        return kotlin.jvm.internal.o.b(this.f124190a, fbVar.f124190a) && this.f124191b == fbVar.f124191b;
    }

    public int hashCode() {
        return (this.f124190a.hashCode() * 31) + this.f124191b.hashCode();
    }

    public String toString() {
        return "PopupMenuUIParams(popupWindowPos=" + this.f124190a + ", direction=" + this.f124191b + ')';
    }
}
