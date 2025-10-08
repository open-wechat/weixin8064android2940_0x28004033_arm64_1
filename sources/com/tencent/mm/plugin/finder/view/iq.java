package com.tencent.mm.plugin.finder.view;

import java.util.List;

/* loaded from: classes2.dex */
public final class iq {

    /* renamed from: a, reason: collision with root package name */
    public final String f124408a;

    /* renamed from: b, reason: collision with root package name */
    public final String f124409b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f124410c;

    /* renamed from: d, reason: collision with root package name */
    public final List f124411d;

    public iq(String id6, String displayText, boolean z16, List list, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? false : z16;
        list = (i16 & 8) != 0 ? null : list;
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(displayText, "displayText");
        this.f124408a = id6;
        this.f124409b = displayText;
        this.f124410c = z16;
        this.f124411d = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iq)) {
            return false;
        }
        iq iqVar = (iq) obj;
        return kotlin.jvm.internal.o.b(this.f124408a, iqVar.f124408a) && kotlin.jvm.internal.o.b(this.f124409b, iqVar.f124409b) && this.f124410c == iqVar.f124410c && kotlin.jvm.internal.o.b(this.f124411d, iqVar.f124411d);
    }

    public int hashCode() {
        int iHashCode = ((((this.f124408a.hashCode() * 31) + this.f124409b.hashCode()) * 31) + Boolean.hashCode(this.f124410c)) * 31;
        List list = this.f124411d;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "OptionItem(id=" + this.f124408a + ", displayText=" + this.f124409b + ", isSelected=" + this.f124410c + ", payload=" + this.f124411d + ')';
    }
}
