package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class qi {

    /* renamed from: a, reason: collision with root package name */
    public oi f127515a;

    public qi(oi displayStatus) {
        kotlin.jvm.internal.o.g(displayStatus, "displayStatus");
        this.f127515a = displayStatus;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qi) && this.f127515a == ((qi) obj).f127515a;
    }

    public int hashCode() {
        return this.f127515a.hashCode();
    }

    public String toString() {
        return "FinderTabExtInfo(displayStatus=" + this.f127515a + ')';
    }
}
